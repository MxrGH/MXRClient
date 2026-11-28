# MXR Client roadmap

## Foundation
- [x] NeoForge 26.3 project baseline
- [x] Java 25 toolchain
- [x] Module metadata and registry foundation
- [x] Shared rounded-corner design tokens
- [ ] Confirmed ClickGUI design from concept images
- [ ] Key mapping and settings persistence
- [ ] HUD editor foundation

## Planned module groups
- Combat information and configurable crosshair tools
- Movement toggles and camera utilities
- Visual customization and overlays
- World information, waypoints and structure discovery
- Player inventory and status information
- Utility and performance controls

## Design rule
Every MXR-owned screen, panel, card, popup, dropdown, tooltip and control must use the shared rounded visual language. Final radii, colors, spacing, iconography and animation curves will be matched to the concept references rather than guessed.

## Server authority
The client must not claim to grant operator permissions, teleport players, or hide a player from a server. Those actions require server-side authorization. Client-only camera and rendering features must be labeled accurately.
