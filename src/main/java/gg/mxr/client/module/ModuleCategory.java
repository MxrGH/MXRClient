package gg.mxr.client.module;
public enum ModuleCategory {
    COMBAT("Combat"), MOVEMENT("Movement"), VISUALS("Visuals"), RENDER("Render"),
    WORLD("World"), PLAYER("Players"), UTILITY("Utility"), PERFORMANCE("Performance"), HUD("HUD");
    private final String displayName;
    ModuleCategory(String displayName) { this.displayName = displayName; }
    public String displayName() { return displayName; }
}
