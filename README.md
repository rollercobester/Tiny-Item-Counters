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
| Fabric | `tiny-item-counters-fabric` |
| Forge | `tiny-item-counters-forge` |

## Features

- Smaller, cleaner item count text (e.g., "64", "16") in hotbar and inventory slots
- Optional smaller durability bars
- Supports all GUI scales (2, 3, 4, 5, etc.) with appropriate scaling
- Config screen: Mod Menu on Fabric, the Forge mods screen on Forge

## Installation

Fabric:

1. Install [Fabric Loader](https://fabricmc.net/use/) and [Fabric API](https://modrinth.com/mod/fabric-api) for Minecraft 1.21 through 1.21.11
2. Place `tiny-item-counters-fabric`'s jar in your `.minecraft/mods` folder

Forge:

1. Install [Forge](https://files.minecraftforge.net/) for Minecraft 1.21 through 1.21.11
2. Place `tiny-item-counters-forge`'s jar in your `.minecraft/mods` folder

## Building

```bash
./gradlew build
```

Fabric's jar is `tiny-item-counters-fabric/build/libs/`. Forge's jar is `tiny-item-counters-forge/build/libs/`. Shared code is compiled against 1.21. The projects under each loader's `compat/` compile each mixin against the Minecraft version that introduced that drawing code, then the jars are merged. Forge never published a 1.21.2 build, so that mixin is compiled against Forge for 1.21.3.

## License

CC0-1.0
