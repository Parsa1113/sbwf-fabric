# SBWF

**SBWF** is an original firearms mod for Minecraft Fabric. Weapons are animated with [GeckoLib](https://github.com/bernie-g/geckolib), so reloads, idle movements and other actions play as smooth, data-driven animations.

> This project is an original work. It does not include code or assets from any other mod.

## Branches
- `main`: reference scaffold for Minecraft 1.21.1
- `mc/1.20.1`: Minecraft 1.20.1, Java 17
- `mc/1.20.4`: Minecraft 1.20.4, Java 17

## Requirements
- Minecraft 1.20.4 (this branch)
- Fabric Loader 0.15 or newer
- Fabric API
- GeckoLib (version matching the Minecraft version)
- Java 17 for building this branch

## Status
Early development. The build has not been verified yet. The current build contains one placeholder item, `assault_rifle`, which has an idle animation.

## Build
1. Install JDK 17.
2. Generate the Gradle wrapper once: `gradle wrapper`
3. Run `./gradlew build` (or `gradlew.bat build` on Windows).
4. The jar is written to `build/libs/`.

## Assets still needed
- `src/main/resources/assets/sbwf/geckolib/models/item/assault_rifle.geo.json`
- `src/main/resources/assets/sbwf/geckolib/animations/item/assault_rifle.animation.json`
- `src/main/resources/assets/sbwf/textures/item/assault_rifle.png`
- Item model JSON pointing to the GeckoLib renderer

## License
All rights reserved, pending a chosen license.
