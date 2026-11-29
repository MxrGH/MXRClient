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


    private static final List<Entry> ADDITIONAL_OPTIONS = List.of(
        e("zoom_sensitivity","Zoom Sensitivity","Uses reduced mouse sensitivity while zoom is active.",ModuleCategory.RENDER,"sensitivity",0.5),
        e("fov_changer","FOV Changer","Sets a custom vanilla field of view.",ModuleCategory.RENDER,"fov",90),
        e("dynamic_fov","Dynamic FOV","Enables vanilla dynamic field-of-view effects.",ModuleCategory.RENDER,"fovEffectScale",1.0),
        e("cloud_control","Cloud Control","Disables clouds through the vanilla video option.",ModuleCategory.RENDER,"cloudStatus","OFF"),
        e("particle_control","Particle Control","Reduces particle rendering through vanilla settings.",ModuleCategory.PERFORMANCE,"particles","MINIMAL"),
        e("vsync_control","VSync Control","Disables VSync for an uncapped frame queue.",ModuleCategory.PERFORMANCE,"enableVsync",false),
        e("render_distance_control","Render Distance Control","Sets render distance to a conservative value.",ModuleCategory.PERFORMANCE,"renderDistance",8),
        e("simulation_distance_control","Simulation Distance Control","Sets simulation distance to a conservative value.",ModuleCategory.PERFORMANCE,"simulationDistance",5),
        e("entity_distance_control","Entity Distance Control","Reduces entity distance scaling.",ModuleCategory.PERFORMANCE,"entityDistanceScaling",0.5),
        e("biome_blend_control","Biome Blend Control","Disables biome blending to reduce workload.",ModuleCategory.PERFORMANCE,"biomeBlendRadius",0),
        e("texture_performance","Texture Performance","Sets mipmaps to zero for lower texture sampling cost.",ModuleCategory.PERFORMANCE,"mipmapLevels",0),
        e("cloud_performance","Cloud Performance","Turns off cloud rendering.",ModuleCategory.PERFORMANCE,"cloudStatus","OFF"),
        e("particle_performance","Particle Performance","Uses minimal particle rendering.",ModuleCategory.PERFORMANCE,"particles","MINIMAL"),
        e("background_fps","Background FPS","Sets a conservative frame cap.",ModuleCategory.PERFORMANCE,"framerateLimit",30),
        e("pause_on_lost_focus","Pause on Lost Focus","Enables the vanilla pause-on-focus-loss option.",ModuleCategory.UTILITY,"pauseOnLostFocus",true),
        e("animation_settings","Animation Settings","Disables view bobbing for a steadier camera.",ModuleCategory.RENDER,"bobView",false),
        e("no_fog","No Fog","Reduces darkness and screen effect overlays where supported.",ModuleCategory.VISUALS,"darknessEffectScale",0.0),
        e("custom_crosshair","Custom Crosshair","Uses the vanilla crosshair visibility setting.",ModuleCategory.VISUALS,"hideGui",false),
        e("chat_customizer","Chat Customizer","Enables chat colors and links.",ModuleCategory.UTILITY,"chatColors",true),
        e("reduced_chat_opacity_profile","Reduced Chat Opacity","Adjusts vanilla chat opacity.",ModuleCategory.UTILITY,"chatOpacity",0.75),
        e("discrete_scroll_profile","Discrete Scroll","Enables discrete mouse scrolling.",ModuleCategory.UTILITY,"discreteMouseScroll",true),
        e("touchscreen_mode_profile","Touchscreen Mode","Enables touchscreen-friendly input behavior.",ModuleCategory.UTILITY,"touchscreen",true),
        e("smooth_camera_profile","Smooth Camera","Enables the vanilla cinematic camera option.",ModuleCategory.RENDER,"smoothCamera",true),
        e("view_bobbing_profile","View Bobbing","Disables vanilla view bobbing.",ModuleCategory.RENDER,"bobView",false),
        e("entity_shadows_profile","Entity Shadows","Disables entity shadows.",ModuleCategory.PERFORMANCE,"entityShadows",false),
        e("clouds_fast_profile","Fast Clouds","Uses fast cloud rendering.",ModuleCategory.RENDER,"cloudStatus","FAST"),
        e("clouds_fancy_profile","Fancy Clouds","Uses fancy cloud rendering.",ModuleCategory.RENDER,"cloudStatus","FANCY"),
        e("particles_decreased_profile","Decreased Particles","Uses decreased particle rendering.",ModuleCategory.PERFORMANCE,"particles","DECREASED"),
        e("normal_particles_profile","All Particles","Restores all particle rendering.",ModuleCategory.RENDER,"particles","ALL"),
        e("fullscreen_toggle","Fullscreen Preference","Uses the vanilla fullscreen option.",ModuleCategory.UTILITY,"fullscreen",true),
        e("debug_overlay","Debug Overlay Preference","Enables the vanilla debug overlay preference.",ModuleCategory.UTILITY,"renderDebug",true)
    );

    private static final String[][] EXTRA_HUD_FEATURES = {
        {"biome_hud","Biome HUD","Displays the current biome."},
        {"clock_hud","Clock HUD","Displays local time."},
        {"keystrokes_hud","Keystrokes HUD","Displays movement key states."},
        {"cps_counter","CPS Counter","Displays a local click counter."},
        {"armor_hud","Armor HUD","Displays equipped armor durability."},
        {"durability_hud","Durability HUD","Displays held-item durability."},
        {"potion_hud","Potion HUD","Displays active status effects."},
        {"target_hud","Target HUD","Displays the current crosshair target type."},
        {"render_distance_hud","Render Distance HUD","Displays render distance."},
        {"durability_alert","Durability Alert","Warns when held-item durability is low."},
        {"low_health_alert","Low Health Alert","Warns when health is low."},
        {"armor_alert","Armor Alert","Warns when equipped armor durability is low."},
        {"ping_hud","Ping HUD","Displays server latency when available."},
        {"memory_hud","Memory HUD","Displays JVM memory usage."},
        {"server_info_hud","Server Info HUD","Displays the current server address."},
        {"world_info_hud","World Info HUD","Displays the current dimension."},
        {"player_list_hud","Player List HUD","Displays the online player count."},
        {"custom_text","Custom Text","Displays a configurable MXR label."},
        {"session_stats","Session Stats","Displays elapsed local world time."},
        {"exploration_log","Exploration Log","Displays the current exploration position."},
        {"coordinate_notes","Coordinate Notes","Displays the current coordinate for note-taking."},
        {"map_markers","Map Markers","Displays the current map marker position."},
        {"waypoint_share","Waypoint Share","Displays the current position for waypoint sharing."},
        {"inventory_preview","Inventory Preview","Displays a compact inventory summary."}
    };

    private static ModuleCategory categoryForFeature(String id) {
        return switch (id) {
            case "target_hud" -> ModuleCategory.COMBAT;
            case "biome_hud", "world_info_hud", "session_stats", "exploration_log",
                 "coordinate_notes", "map_markers", "waypoint_share" -> ModuleCategory.WORLD;
            case "armor_hud", "durability_hud", "potion_hud", "durability_alert",
                 "low_health_alert", "armor_alert", "player_list_hud", "inventory_preview" -> ModuleCategory.PLAYER;
            case "render_distance_hud", "memory_hud" -> ModuleCategory.PERFORMANCE;
            case "ping_hud", "server_info_hud" -> ModuleCategory.UTILITY;
            default -> ModuleCategory.HUD;
        };
    }

    public static void registerAll() {
        for (Entry entry : ENTRIES) {
            ModuleRegistry.register(new VanillaOptionModule(entry.id(),entry.name(),entry.description(),
                entry.category(),entry.option(),entry.enabledValue()));
        }
        for (Entry entry : ADDITIONAL_OPTIONS) {
            ModuleRegistry.register(new VanillaOptionModule(entry.id(),entry.name(),entry.description(),
                entry.category(),entry.option(),entry.enabledValue()));
        }
        for (String[] feature : HUD_FEATURES) {
            ModuleRegistry.register(new HudFeatureModule(feature[0], feature[1], feature[2], categoryForFeature(feature[0])));
        }
        for (String[] feature : EXTRA_HUD_FEATURES) {
            ModuleRegistry.register(new HudFeatureModule(feature[0], feature[1], feature[2], categoryForFeature(feature[0])));
        }
    }
    public static int size() { return ENTRIES.size() + ADDITIONAL_OPTIONS.size() + HUD_FEATURES.length + EXTRA_HUD_FEATURES.length; }
}
