#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT"

catalog="$ROOT/launch/versions.properties"

usage() {
	cat <<EOF
Usage: ./launch.sh <fabric|quilt|forge|neoforge> <version> [--no-build]
       ./launch.sh --list

Builds the merged jar, then launches that Minecraft version with the loader
and the dependencies that version needs. Each version keeps its own game
directory under launch/<loader>/runs/.

Examples:
  ./launch.sh fabric 1.21.4
  ./launch.sh forge 1.21.6
  ./launch.sh neoforge 1.21.1
  ./launch.sh quilt 1.21.1
  ./launch.sh fabric 1.21.11 --no-build
EOF
}

list_versions() {
	local loader
	loader=$(awk -F= '$1=="loader" { print $2 }' "$catalog")
	quilt_loader=$(awk -F= '$1=="quilt_loader" { print $2 }' "$catalog")
	printf 'Fabric loader: %s\n' "$loader"
	printf 'Quilt loader:  %s (runs the Fabric jar with the same Fabric API and Mod Menu)\n\n' "$quilt_loader"
	printf '%-10s %-22s %-16s %-12s %s\n' VERSION FABRIC_API MODMENU FORGE NEOFORGE
	awk -F= '
		$1 == "" || $1 ~ /^#/ || $1 == "loader" || $1 == "quilt_loader" { next }
		{
			n = split($2, bits, "|")
			forge = (n >= 3 && bits[3] != "-" ? bits[3] : "(none)")
			neoforge = (n >= 4 && bits[4] != "-" ? bits[4] : "(none)")
			printf "%-10s %-22s %-16s %-12s %s\n", $1, bits[1], bits[2], forge, neoforge
		}
	' "$catalog"
}

gradle_path() {
	if command -v cygpath >/dev/null 2>&1; then
		cygpath -w "$1"
	else
		printf '%s\n' "$1"
	fi
}

mod_jar() {
	local project="$1"
	local mod_version mc_range loader
	mod_version=$(awk -F= '$1=="mod_version" { print $2; exit }' "$ROOT/gradle.properties")
	mc_range=$(awk -F= '$1=="mc_range" { print $2; exit }' "$ROOT/gradle.properties")
	if [[ "$project" == tiny-item-counters-forge ]]; then
		loader=forge
	elif [[ "$project" == tiny-item-counters-neoforge ]]; then
		loader=neoforge
	else
		loader=fabric
	fi
	printf '%s\n' "$ROOT/$project/build/libs/tiny-item-counters-v${mod_version}-${loader}+mc[${mc_range}].jar"
}

loader=""
version=""
no_build=0

for arg in "$@"; do
	case "$arg" in
		--list|-list|list)
			list_versions
			exit 0
			;;
		--help|-h|help)
			usage
			exit 0
			;;
		--no-build)
			no_build=1
			;;
		fabric|quilt|forge|neoforge)
			if [[ -n "$loader" ]]; then
				echo "Pass one loader: fabric, quilt, forge, or neoforge." >&2
				usage >&2
				exit 1
			fi
			loader="$arg"
			;;
		*)
			if [[ -n "$version" ]]; then
				echo "Unexpected argument: $arg" >&2
				usage >&2
				exit 1
			fi
			version="$arg"
			;;
	esac
done

if [[ -z "$loader" || -z "$version" ]]; then
	usage >&2
	exit 1
fi

entry=$(awk -F= -v v="$version" '$1==v { print substr($0, index($0, "=")+1) }' "$catalog")
if [[ -z "$entry" ]]; then
	echo "No launch data for Minecraft $version." >&2
	echo >&2
	list_versions >&2
	exit 1
fi

IFS='|' read -r _api _menu forge_ver neoforge_ver <<<"$entry"
if [[ "$loader" == forge && "$forge_ver" == "-" ]]; then
	echo "Forge never published $version." >&2
	echo "The mixin for that range is compiled against Forge 1.21.3. Test it with:" >&2
	echo "  ./launch.sh forge 1.21.3" >&2
	exit 1
fi

if [[ "$loader" == neoforge && ( -z "${neoforge_ver:-}" || "$neoforge_ver" == "-" ) ]]; then
	echo "NeoForge never published $version." >&2
	exit 1
fi

if [[ "$loader" == fabric ]]; then
	project=tiny-item-counters-fabric
	task=runGame
	launch_dir="$ROOT/launch/fabric"
elif [[ "$loader" == quilt ]]; then
	# Quilt Loader runs the Fabric jar.
	project=tiny-item-counters-fabric
	task=runGame
	launch_dir="$ROOT/launch/quilt"
elif [[ "$loader" == neoforge ]]; then
	project=tiny-item-counters-neoforge
	task=runClient
	launch_dir="$ROOT/launch/neoforge"
else
	project=tiny-item-counters-forge
	task=runClient
	launch_dir="$ROOT/launch/forge"
fi

if [[ "$no_build" -eq 0 ]]; then
	./gradlew ":${project}:mergeVersionMixins"
fi

jar=$(mod_jar "$project")
if [[ -z "$jar" || ! -f "$jar" ]]; then
	echo "No jar in $project/build/libs. Run without --no-build." >&2
	exit 1
fi

echo "Launching $loader $version with $(basename "$jar")"
run_args=(-p "$(gradle_path "$launch_dir")" "$task" "-Pmc=$version" "-PmodJar=$(gradle_path "$jar")")

# Forge's launcher downloads the game assets itself and stops at the first file
# that fails, for example when Mojang's server closes the connection (HTTP/2
# GOAWAY). Files it already fetched stay cached, so a retry picks up where it
# stopped. Only that failure is retried; a crash in the game is not.
max_attempts=5
log=$(mktemp)
trap 'rm -f "$log"' EXIT
for ((attempt = 1; ; attempt++)); do
	set +e
	./gradlew "${run_args[@]}" 2>&1 | tee "$log"
	status=${PIPESTATUS[0]}
	set -e
	if [[ $status -eq 0 ]] || ! grep -q 'launcher\.DownloadAssets' "$log" || ((attempt >= max_attempts)); then
		exit "$status"
	fi
	echo >&2
	echo "Asset download failed (attempt $attempt of $max_attempts). Retrying; downloaded assets are kept." >&2
	echo >&2
done
