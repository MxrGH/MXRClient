package gg.mxr.client.module;

import java.util.List;

/**
 * First MXRClient milestone: 51 implemented, reversible client-option modules.
 * The remaining 62 catalog ideas are intentionally deferred to a later milestone.
 * All changes are local client settings; this catalog does not spoof server authority.
 */
public final class ModuleCatalog {
    private ModuleCatalog() {}
    private record Entry(String id, String name, String description, ModuleCategory category,
                         String option, Object enabledValue) {}
    private static Entry e(String id,String name,String description,ModuleCategory category,
                           String option,Object value) {
        return new Entry(id,name,description,category,option,value);
    }

    private static final List<Entry> ENTRIES = List.of(
        e("fullbright","Fullbright","Raises client gamma while enabled.",ModuleCategory.VISUALS,"gamma",16.0),
        e("no_clouds","No Clouds","Turns off vanilla cloud rendering.",ModuleCategory.PERFORMANCE,"cloudStatus","OFF"),
        e("no_entity_shadows","No Entity Shadows","Disables vanilla entity shadows.",ModuleCategory.PERFORMANCE,"entityShadows",false),
        e("minimal_particles","Minimal Particles","Reduces particle rendering to minimal.",ModuleCategory.PERFORMANCE,"particles","MINIMAL"),
        e("low_mipmaps","Low Mipmaps","Sets texture mipmaps to zero.",ModuleCategory.PERFORMANCE,"mipmapLevels",0),
        e("auto_jump","Auto Jump","Enables vanilla auto-jump.",ModuleCategory.MOVEMENT,"autoJump",true),
        e("smooth_camera","Smooth Camera","Enables the vanilla cinematic camera option.",ModuleCategory.RENDER,"smoothCamera",true),
        e("no_view_bobbing","No View Bobbing","Disables vanilla view bobbing.",ModuleCategory.RENDER,"bobView",false),
        e("no_vsync","No VSync","Disables vertical synchronization.",ModuleCategory.PERFORMANCE,"enableVsync",false),
        e("fast_graphics","Fast Graphics","Selects fast graphics when supported.",ModuleCategory.PERFORMANCE,"graphicsMode","FAST"),
        e("low_fov_effects","Low FOV Effects","Reduces movement-based FOV changes.",ModuleCategory.RENDER,"fovEffectScale",0.0),
        e("low_screen_effects","Low Screen Effects","Reduces screen distortion effects.",ModuleCategory.RENDER,"screenEffectScale",0.0),
        e("low_darkness_effects","Low Darkness Effects","Reduces darkness overlay strength.",ModuleCategory.VISUALS,"darknessEffectScale",0.0),
        e("disable_menu_blur","No Menu Blur","Disables menu background blur.",ModuleCategory.PERFORMANCE,"menuBackgroundBlurriness",0),
        e("pause_on_focus_loss","Pause on Focus Loss","Enables pause when the game loses focus.",ModuleCategory.UTILITY,"pauseOnLostFocus",true),
        e("toggle_sprint","Toggle Sprint Setting","Enables vanilla toggle-sprint preference.",ModuleCategory.MOVEMENT,"toggleSprint",true),
        e("toggle_sneak","Toggle Sneak Setting","Enables vanilla toggle-sneak preference.",ModuleCategory.MOVEMENT,"toggleCrouch",true),
        e("reduced_entity_distance","Reduced Entity Distance","Reduces entity render distance scaling.",ModuleCategory.PERFORMANCE,"entityDistanceScaling",0.5),
        e("low_biome_blend","Low Biome Blend","Reduces biome color blending.",ModuleCategory.PERFORMANCE,"biomeBlendRadius",0),
        e("low_render_distance","Low Render Distance","Sets render distance to 8 chunks.",ModuleCategory.PERFORMANCE,"renderDistance",8),
        e("low_simulation_distance","Low Simulation Distance","Sets simulation distance to 5 chunks.",ModuleCategory.PERFORMANCE,"simulationDistance",5),
        e("fps_cap_120","120 FPS Cap","Sets the vanilla frame-rate cap to 120.",ModuleCategory.PERFORMANCE,"framerateLimit",120),
        e("hide_gui","Hide GUI Setting","Enables the vanilla HUD-hidden option.",ModuleCategory.VISUALS,"hideGui",true),
        e("chat_colors","Chat Colors","Enables colored chat formatting.",ModuleCategory.UTILITY,"chatColors",true),
        e("chat_links","Chat Links","Enables clickable chat links.",ModuleCategory.UTILITY,"chatLinks",true),
        e("chat_link_prompt","Chat Link Confirmation","Requires confirmation before opening chat links.",ModuleCategory.UTILITY,"chatLinksPrompt",true),
        e("reduced_chat_opacity","Reduced Chat Opacity","Sets chat opacity to a readable reduced value.",ModuleCategory.UTILITY,"chatOpacity",0.75),
        e("compact_chat","Compact Chat","Reduces chat line spacing.",ModuleCategory.UTILITY,"chatLineSpacing",0.0),
        e("chat_scale","Larger Chat","Sets chat scale to a comfortable larger value.",ModuleCategory.UTILITY,"chatScale",1.0),
        e("text_background","Text Background","Enables a readable text background opacity.",ModuleCategory.VISUALS,"textBackgroundOpacity",0.5),
        e("discrete_scroll","Discrete Scroll","Enables discrete mouse scrolling.",ModuleCategory.UTILITY,"discreteMouseScroll",true),
        e("touchscreen_mode","Touchscreen Mode","Enables touchscreen-friendly controls.",ModuleCategory.UTILITY,"touchscreen",true),
        e("operator_items_tab","Operator Items Tab","Shows the operator items tab when permitted.",ModuleCategory.PLAYER,"operatorItemsTab",true),
        e("autosave_indicator","Autosave Indicator","Shows the vanilla autosave indicator.",ModuleCategory.VISUALS,"showAutosaveIndicator",true),
        e("reduced_glint_speed","Reduced Glint Speed","Slows the enchantment glint animation.",ModuleCategory.VISUALS,"glintSpeed",0.25),
        e("reduced_glint_strength","Reduced Glint Strength","Reduces enchantment glint intensity.",ModuleCategory.VISUALS,"glintStrength",0.25),
        e("lower_menu_blur","Minimal Menu Blur","Uses a minimal menu blur radius.",ModuleCategory.PERFORMANCE,"menuBackgroundBlurriness",1),
        e("fov_90","90 Degree FOV","Sets the vanilla field of view to 90 degrees.",ModuleCategory.RENDER,"fov",90),
        e("fov_100","100 Degree FOV","Sets the vanilla field of view to 100 degrees.",ModuleCategory.RENDER,"fov",100),
        e("fov_110","110 Degree FOV","Sets the vanilla field of view to 110 degrees.",ModuleCategory.RENDER,"fov",110),
        e("particles_decreased","Decreased Particles","Uses the decreased particle setting.",ModuleCategory.PERFORMANCE,"particles","DECREASED"),
        e("clouds_fancy","Fancy Clouds","Enables fancy vanilla clouds.",ModuleCategory.RENDER,"cloudStatus","FANCY"),
        e("clouds_fast","Fast Clouds","Uses fast vanilla clouds.",ModuleCategory.RENDER,"cloudStatus","FAST"),
        e("max_fps_60","60 FPS Cap","Sets the vanilla frame-rate cap to 60.",ModuleCategory.PERFORMANCE,"framerateLimit",60),
        e("max_fps_144","144 FPS Cap","Sets the vanilla frame-rate cap to 144.",ModuleCategory.PERFORMANCE,"framerateLimit",144),
        e("max_fps_240","240 FPS Cap","Sets the vanilla frame-rate cap to 240.",ModuleCategory.PERFORMANCE,"framerateLimit",240),
        e("view_bobbing","View Bobbing","Restores vanilla view bobbing.",ModuleCategory.RENDER,"bobView",true),
        e("entity_shadows","Entity Shadows","Restores vanilla entity shadows.",ModuleCategory.RENDER,"entityShadows",true),
        e("vsync","VSync","Enables vertical synchronization.",ModuleCategory.PERFORMANCE,"enableVsync",true),
        e("normal_particles","Normal Particles","Restores normal particle rendering.",ModuleCategory.RENDER,"particles","ALL"),
        e("auto_jump_off","Auto Jump Off","Disables vanilla auto-jump.",ModuleCategory.MOVEMENT,"autoJump",false)
    );

    private static final String[][] HUD_FEATURES = {
        {"fps_hud", "FPS HUD", "Displays the current client frame rate."},
        {"coordinates_hud", "Coordinates HUD", "Displays local player coordinates."},
        {"direction_hud", "Direction HUD", "Displays the direction the local player faces."},
        {"speed_hud", "Speed HUD", "Displays local horizontal movement speed."},
        {"memory_monitor", "Memory Monitor", "Displays JVM memory usage."},
        {"chunk_coordinates", "Chunk Coordinates", "Displays the current chunk coordinates."},
        {"light_level_hud", "Light Level HUD", "Displays the local block light level."}
    };

    public static void registerAll() {
        for (Entry entry : ENTRIES) {
            ModuleRegistry.register(new VanillaOptionModule(entry.id(),entry.name(),entry.description(),
                entry.category(),entry.option(),entry.enabledValue()));
        }
        for (String[] feature : HUD_FEATURES) {
            ModuleRegistry.register(new HudFeatureModule(feature[0], feature[1], feature[2]));
        }
    }
    public static int size() { return ENTRIES.size() + HUD_FEATURES.length; }
}
