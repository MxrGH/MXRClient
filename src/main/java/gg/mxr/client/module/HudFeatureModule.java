package gg.mxr.client.module;

/** A HUD feature whose rendering is handled by the shared overlay renderer. */
public final class HudFeatureModule extends ClientModule {
    public HudFeatureModule(String id, String name, String description) {
        super(id, name, description, ModuleCategory.HUD);
    }
}
