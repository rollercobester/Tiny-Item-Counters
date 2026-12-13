# Tiny Item Counters

Scales down item stack count numbers in the hotbar and inventory.

This branch is the **1.21** line. One jar per loader runs on every 1.21 minor. Where the game changed how item decorations are drawn, a separate mixin is compiled against that version and a conditional mixin plugin applies only the one that matches the running game:

| Running version | Mixin |
| --- | --- |
| 1.21 – 1.21.1 | `GuiGraphicsMixin121` |
| 1.21.2 – 1.21.5 | `GuiGraphicsMixin1212` |
| 1.21.6 and later 1.21.x | `GuiGraphicsMixin1216` |

Minecraft 26.x is the `26` branch.

| Loader | Project |
| --- | --- |
| Fabric and Quilt | `tiny-item-counters-fabric` |
| Forge | `tiny-item-counters-forge` |
| NeoForge | `tiny-item-counters-neoforge` |

## Features

- Smaller, cleaner item count text (e.g., "64", "16") in hotbar and inventory slots
- Optional smaller durability bars
- Supports all GUI scales (2, 3, 4, 5, etc.) with appropriate scaling
- Config screen: Mod Menu on Fabric, the mods screen on Forge and NeoForge

## Installation

Fabric:

1. Install [Fabric Loader](https://fabricmc.net/use/) and [Fabric API](https://modrinth.com/mod/fabric-api) for Minecraft 1.21 through 1.21.11
2. Place `tiny-item-counters-fabric`'s jar in your `.minecraft/mods` folder

Quilt:

1. Install [Quilt Loader](https://quiltmc.org/en/install/) 0.30.2 or newer and [Fabric API](https://modrinth.com/mod/fabric-api) for Minecraft 1.21 through 1.21.11
2. Place `tiny-item-counters-fabric`'s jar in your `.minecraft/mods` folder. Quilt runs the Fabric jar; there is no separate Quilt jar.

Forge:

1. Install [Forge](https://files.minecraftforge.net/) for Minecraft 1.21 through 1.21.11
2. Place `tiny-item-counters-forge`'s jar in your `.minecraft/mods` folder

NeoForge:

1. Install [NeoForge](https://neoforged.net/) for Minecraft 1.21 through 1.21.11
2. Place `tiny-item-counters-neoforge`'s jar in your `.minecraft/mods` folder

## Building

```bash
./gradlew build
```

Fabric's jar is `tiny-item-counters-fabric/build/libs/tiny-item-counters-v1.0.2-fabric+mc[1.21-1.21.11].jar`. Forge's jar is `tiny-item-counters-forge/build/libs/tiny-item-counters-v1.0.2-forge+mc[1.21-1.21.11].jar`. NeoForge's jar is `tiny-item-counters-neoforge/build/libs/tiny-item-counters-v1.0.2-neoforge+mc[1.21-1.21.11].jar`. Shared code is compiled against 1.21. The projects under each loader's `compat/` compile each mixin against the Minecraft version that introduced that drawing code, then the jars are merged. Forge never published a 1.21.2 build, so that mixin is compiled against Forge for 1.21.3. NeoForge only published betas for 1.21.2, so its 1.21.2 mixin is also compiled against 1.21.3, and its 1.21.6 mixin against the last 1.21.6 beta. Forge and NeoForge mod IDs can't contain hyphens, so on those loaders the mod ID is `tiny_item_counters`. Fabric keeps `tiny-item-counters`.

## Testing

`./launch.sh` builds the merged jar and launches that Minecraft version with the loader and the dependencies that version needs (Fabric API and Mod Menu, or the Forge or NeoForge build for that minor). `quilt` launches the Fabric jar on Quilt Loader with the same Fabric API and Mod Menu builds, with everything installed in the instance's `mods` folder. Each version keeps its own game directory, so worlds and options stay put between launches.

```bash
./launch.sh fabric 1.21.4
./launch.sh forge 1.21.6
./launch.sh neoforge 1.21.1
./launch.sh quilt 1.21.1
./launch.sh --list
./launch.sh fabric 1.21.4 --no-build
```

`--no-build` skips the jar rebuild and launches the jar already in `build/libs`. Forge has no 1.21.2 build; `./launch.sh forge 1.21.2` points at 1.21.3, which is the version that mixin is compiled against. The first launch of a version downloads the game, assets, and loader, and the game itself runs on Java 21. Logs and worlds are under `launch/<loader>/runs/<version>`. NeoForge for 1.21.2, 1.21.6, 1.21.7, and 1.21.9 only exists as betas, so those launches use the newest beta. Dependency versions live in `launch/versions.properties`.

## License

CC0-1.0
