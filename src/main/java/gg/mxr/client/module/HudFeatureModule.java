package gg.mxr.client.module;

/** A HUD feature or local coordinate utility with shared lightweight rendering. */
public final class HudFeatureModule extends ClientModule {
    public HudFeatureModule(String id, String name, String description) {
        this(id, name, description, ModuleCategory.HUD);
    }

    public HudFeatureModule(String id, String name, String description, ModuleCategory category) {
        super(id, name, description, category);
    }

    @Override protected void onEnable() {
        switch (id()) {
            case "waypoints" -> LocalCoordinateStore.capture("waypoint", "waypoints.txt", "Waypoint");
            case "coordinate_notes" -> LocalCoordinateStore.capture("coordinate note", "coordinate-notes.txt", "Coordinate note");
            case "map_markers" -> LocalCoordinateStore.capture("map marker", "map-markers.txt", "Map marker");
            case "exploration_log" -> LocalCoordinateStore.capture("exploration log", "exploration-log.txt", "Visited location");
            case "waypoint_share" -> LocalCoordinateStore.exportWaypoints();
            default -> { }
        }
    }
}
