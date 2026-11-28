# MXR Client

A client-side Minecraft utility and visual client for **Minecraft Java 26.3** and **NeoForge 26.3.0.117**.

> Early development. Features are being added incrementally; the repository does not yet represent a finished client.

## Requirements
- Minecraft Java Edition 26.3
- NeoForge 26.3.0.117
- Java 25

## Build
Run the Gradle build with Java 25:

```bash
./gradlew build
```

The mod JAR is produced in `build/libs/`.

## Project principles
- Rounded, consistent interfaces throughout.
- Configurable modules and persistent settings.
- Client-side visual behavior is clearly distinguished from server-authoritative actions.
- No feature claims to grant permissions or bypass server authority.

## Status
The initial project foundation is being set up. UI styling will be matched to the supplied concept images when those references are available.
