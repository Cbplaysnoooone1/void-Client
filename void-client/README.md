# Void Client

A clean, legit Fabric client mod for Minecraft Java 1.21.11.

## Features
Open the module menu with **Right Shift** and switch each one on or off (saved to `config/voidclient.properties`).

- FPS counter
- Coordinates
- Armor durability
- Keystrokes (WASD, mouse buttons, space)
- Zoom (hold **C**)
- Toggle sprint (auto-sprints while you hold forward)

Keys can be rebound in Options > Controls > Void Client.

## Build

You need JDK 21 and an internet connection.

1. Check `gradle.properties` against https://fabricmc.net/develop (pick 1.21.11) and update
   `yarn_mappings`, `loader_version`, `loom_version` and `fabric_api_version` if they differ.
2. Generate the Gradle wrapper once (needs Gradle installed), or open the folder in IntelliJ IDEA,
   which sets it up for you:

       gradle wrapper

3. Build:

       ./gradlew build        (Windows: gradlew.bat build)

4. Your mod is `build/libs/void-client-1.0.0.jar` (not the `-sources` one).
5. Put it in your `.minecraft/mods` folder together with Fabric Loader and Fabric API for 1.21.11.

## Easier alternative
If the build fails on versions, generate a fresh template at https://fabricmc.net/develop
(Minecraft 1.21.11, Yarn mappings), then copy this project's `src/` folder over the template's `src/`
and set `"id"`/entrypoint in `fabric.mod.json` the same as here.

## Fair play
Void Client is purely cosmetic/utility. Check a server's rules before using zoom or auto-sprint there.
