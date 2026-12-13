# Tiny Item Counters

Scales down item stack count numbers in the hotbar and inventory.

This branch is the **26** line. One jar per loader runs on every 26 minor. Item counts use one mixin from 26.1 onward. Where a later minor changed the config screen, a conditional mixin plugin applies an extra mixin:

| Running version | What changes |
| --- | --- |
| 26.1 – 26.3 | Item mixin, and the config screen draws its own title |
| 26.4 and later 26.x | Same item mixin. `ConfigScreenTitleMixin264` draws the title, because `Screen.extractRenderState` no longer takes the mouse position |

Closing the config screen is done with reflection, so 26.1 (`Minecraft.setScreen`), 26.2 (`Minecraft.gui`), and 26.4 (`setScreenAndShow`) all work from the class compiled against 26.1.

Minecraft 1.21.x is the `1.21` branch.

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

1. Install [Fabric Loader](https://fabricmc.net/use/) and [Fabric API](https://modrinth.com/mod/fabric-api) for Minecraft 26.1 or newer
2. Place `tiny-item-counters-fabric`'s jar in your `.minecraft/mods` folder

Quilt:

1. Install [Quilt Loader](https://quiltmc.org/en/install/) 0.30.2 or newer and [Fabric API](https://modrinth.com/mod/fabric-api) for Minecraft 26.1 or newer
2. Place `tiny-item-counters-fabric`'s jar in your `.minecraft/mods` folder. Quilt runs the Fabric jar; there is no separate Quilt jar.

Forge:

1. Install [Forge](https://files.minecraftforge.net/) for Minecraft 26.1 or newer
2. Place `tiny-item-counters-forge`'s jar in your `.minecraft/mods` folder

NeoForge:

1. Install [NeoForge](https://neoforged.net/) for Minecraft 26.1 or newer
2. Place `tiny-item-counters-neoforge`'s jar in your `.minecraft/mods` folder

## Building

```bash
./gradlew build
```

Fabric's jar is `tiny-item-counters-fabric/build/libs/tiny-item-counters-v1.0.2-fabric+mc[26.1-26.4].jar`. Forge's jar is `tiny-item-counters-forge/build/libs/tiny-item-counters-v1.0.2-forge+mc[26.1-26.4].jar`. NeoForge's jar is `tiny-item-counters-neoforge/build/libs/tiny-item-counters-v1.0.2-neoforge+mc[26.1-26.4].jar`. Shared code is compiled against 26.1. Each loader's `compat/26.4` compiles the 26.4 screen mixin, and also recompiles the item mixin against 26.4 so a broken method signature fails the build. NeoForge has only beta builds for 26.1 and 26.4, so the NeoForge project compiles against the newest beta of each. Forge and NeoForge mod IDs can't contain hyphens, so on those loaders the mod ID is `tiny_item_counters`. Fabric keeps `tiny-item-counters`.

## Testing

`./launch.sh` builds the merged jar and launches that Minecraft version with the loader and the dependencies that version needs (Fabric API and Mod Menu, or the Forge or NeoForge build for that minor). `quilt` launches the Fabric jar on Quilt Loader with the same Fabric API and Mod Menu builds, with everything installed in the instance's `mods` folder. Each version keeps its own game directory, so worlds and options stay put between launches.

```bash
./launch.sh fabric 26.1
./launch.sh forge 26.4
./launch.sh neoforge 26.2
./launch.sh quilt 26.2
./launch.sh --list
./launch.sh fabric 26.1 --no-build
```

`--no-build` skips the jar rebuild and launches the jar already in `build/libs`. The first launch of a version downloads the game, assets, and loader, and the game itself runs on Java 25. Logs and worlds are under `launch/<loader>/runs/<version>`. Dependency versions live in `launch/versions.properties`. Mod Menu has no stable 26.4 build yet, so that launch uses `22.0.0-rc.1`. NeoForge for 26.1, 26.1.1, and 26.4 only exists as betas, so those launches use the newest beta.

## License

CC0-1.0
