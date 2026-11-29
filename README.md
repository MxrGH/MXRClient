# MXR Client

A client-side Minecraft utility and visual client for **Minecraft Java 26.3** and **NeoForge 26.3.0.117**. Requires **Java 25**.

> **Development status:** pre-release. The project is actively being built and still needs in-game compatibility testing.

## Features

- Rounded Click GUI with animated module toggles.
- Module categories for visual, render, performance, movement, utility, player and HUD tools.
- Reversible wrappers for supported vanilla client options.
- HUD overlays for FPS, coordinates, direction, speed, memory, biome, keystrokes, CPS, durability, armor, effects and world information.
- Performance profiles that lower rendering and simulation workload.
- Local coordinate notes, exploration logs, map markers and waypoint export.

## Installation

1. Install Minecraft Java 26.3 with NeoForge 26.3.0.117.
2. Configure the launcher to use Java 25.
3. Download the JAR from the [latest GitHub Release](https://github.com/MxrGH/MXRClient/releases/latest).
4. Place the JAR in the instance's `mods` folder.
5. Launch the NeoForge profile.

## Build

Use Java 25 and run:

```bash
./gradlew build
```

The mod JAR is generated in `build/libs/`.

## Project principles

- Rounded, consistent interfaces.
- Client-side behavior stays client-side; no claims of server permission or authority bypass.
- Vanilla settings changed by modules are restored when those modules are disabled, where the option is supported.
- Local coordinate data is stored on the client.

## Compatibility and testing

| Component | Version |
|---|---|
| Minecraft Java | 26.3 |
| NeoForge | 26.3.0.117 |
| Java | 25 |

A successful CI build verifies compilation and packaging, not every in-game interaction. Some vanilla options may differ across mappings or game builds; unsupported module options should report an error rather than silently appearing enabled. Please treat releases as development builds until they have been tested in-game.
