package gg.mxr.client.module;

import java.util.Objects;

/** Base metadata and failure-safe lifecycle for an MXR module. */
public abstract class ClientModule {
    private final String id;
    private final String name;
    private final String description;
    private final ModuleCategory category;
    private int keyCode;
    private boolean enabled;

    protected ClientModule(String id, String name, String description, ModuleCategory category) {
        this.id = requireText(id, "id");
        this.name = requireText(name, "name");
        this.description = Objects.requireNonNull(description, "description");
        this.category = Objects.requireNonNull(category, "category");
    }

    /**
     * Changes state only after the lifecycle callback succeeds. A broken option
     * therefore cannot leave the GUI showing a module as enabled when it failed.
     */
    public final synchronized void setEnabled(boolean requested) {
        if (enabled == requested) return;
        if (requested) {
            onEnable();
            enabled = true;
        } else {
            onDisable();
            enabled = false;
        }
    }

    public final void toggle() { setEnabled(!isEnabled()); }
    protected void onEnable() {}
    protected void onDisable() {}
    public final String id() { return id; }
    public final String name() { return name; }
    public final String description() { return description; }
    public final ModuleCategory category() { return category; }
    public final int keyCode() { return keyCode; }
    public final void setKeyCode(int keyCode) { this.keyCode = Math.max(0, keyCode); }
    public final synchronized boolean isEnabled() { return enabled; }

    private static String requireText(String value, String field) {
        Objects.requireNonNull(value, field);
        if (value.isBlank()) throw new IllegalArgumentException(field + " cannot be blank");
        return value;
    }
}
