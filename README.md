# SBWF (Fabric + GeckoLib)

An original weapons mod for Fabric, built on GeckoLib.

## Branches
- `main`: reference scaffold for Minecraft 1.21.1
- `mc/1.20.1`: Minecraft 1.20.1, Java 17 (this branch)

## Status
- Scaffold only. Build not yet verified; check the version numbers in `gradle.properties` first.
- Includes one placeholder item: `assault_rifle`.

## Build
1. Install the JDK for this branch (Java 17 for 1.20.1).
2. Generate the Gradle wrapper once: `gradle wrapper`
3. Run: `./gradlew build` (or `gradlew.bat build` on Windows)

## Assets still needed
- `src/main/resources/assets/sbwf/geckolib/models/item/assault_rifle.geo.json`
- `src/main/resources/assets/sbwf/geckolib/animations/item/assault_rifle.animation.json`
- `src/main/resources/assets/sbwf/textures/item/assault_rifle.png`
- Item model JSON pointing to the GeckoLib renderer
