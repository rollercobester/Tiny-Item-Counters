# Tiny Item Counters

A Fabric mod that scales down item stack count numbers in the hotbar and inventory.

This branch is the **26** line. One jar runs on every 26 minor. Item counts use one mixin from 26.1 onward. Where a later minor changed the config screen, a conditional mixin plugin applies an extra mixin:

| Running version | What changes |
| --- | --- |
| 26.1 – 26.3 | Item mixin, and the config screen draws its own title |
| 26.4 and later 26.x | Same item mixin. `ConfigScreenTitleMixin264` draws the title, because `Screen.extractRenderState` no longer takes the mouse position |

Closing the config screen is done with reflection, so 26.1 (`Minecraft.setScreen`), 26.2 (`Minecraft.gui`), and 26.4 (`setScreenAndShow`) all work from the class compiled against 26.1.

Minecraft 1.21.x is the `1.21` branch.

## Features

- Smaller, cleaner item count text (e.g., "64", "16") in hotbar and inventory slots
- Optional smaller durability bars
- Supports all GUI scales (2, 3, 4, 5, etc.) with appropriate scaling
- Mod Menu config screen

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) and [Fabric API](https://modrinth.com/mod/fabric-api) for Minecraft 26.1 or newer
2. Place the mod JAR in your `.minecraft/mods` folder

## Building

```bash
./gradlew build
```

The mod JAR will be in `build/libs/`. Shared code is compiled against 26.1. `compat/26.4` compiles the 26.4 screen mixin, and also recompiles the item mixin against 26.4 so a broken method signature fails the build.

## License

CC0-1.0
