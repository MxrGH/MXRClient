package gg.mxr.client.module;

import java.util.List;

/** Central catalog of client-side features. Server-authoritative actions are never spoofed. */
public final class ModuleCatalog {
    private ModuleCatalog() {}
    private record Entry(String id, String name, String description, ModuleCategory category) {}
    private static final List<Entry> ENTRIES = List.of(
        e("toggle_sprint","Toggle Sprint","Keeps sprint enabled while movement conditions allow.",ModuleCategory.MOVEMENT),
        e("toggle_sneak","Toggle Sneak","Toggles the vanilla sneak key state.",ModuleCategory.MOVEMENT),
        e("auto_jump","Auto Jump","Uses the vanilla auto-jump option.",ModuleCategory.MOVEMENT),
        e("safe_walk","Safe Walk","Client-side edge sneak assistance.",ModuleCategory.MOVEMENT),
        e("zoom","Zoom","Temporarily lowers the field of view.",ModuleCategory.RENDER),
        e("fullbright","Fullbright","Raises client gamma for darker areas.",ModuleCategory.VISUALS),
        e("no_clouds","No Clouds","Disables clouds using the vanilla video option.",ModuleCategory.PERFORMANCE),
        e("no_entity_shadows","No Entity Shadows","Disables entity shadows.",ModuleCategory.PERFORMANCE),
        e("minimal_particles","Minimal Particles","Reduces particle rendering.",ModuleCategory.PERFORMANCE),
        e("low_mipmaps","Low Mipmaps","Reduces texture mipmap work.",ModuleCategory.PERFORMANCE),
        e("fast_graphics","Fast Graphics","Selects fast graphics where available.",ModuleCategory.PERFORMANCE),
        e("low_biome_blend","Low Biome Blend","Reduces biome color blending.",ModuleCategory.PERFORMANCE),
        e("reduced_entity_distance","Reduced Entity Distance","Reduces entity render distance.",ModuleCategory.PERFORMANCE),
        e("fps_limit","FPS Limit","Uses a configurable frame-rate cap.",ModuleCategory.PERFORMANCE),
        e("memory_monitor","Memory Monitor","Displays JVM memory usage in the HUD.",ModuleCategory.HUD),
        e("fps_hud","FPS HUD","Displays current frames per second.",ModuleCategory.HUD),
        e("coordinates_hud","Coordinates HUD","Displays your current coordinates.",ModuleCategory.HUD),
        e("biome_hud","Biome HUD","Displays the current biome name.",ModuleCategory.HUD),
        e("clock_hud","Clock HUD","Displays local game session time.",ModuleCategory.HUD),
        e("direction_hud","Direction HUD","Displays the direction you are facing.",ModuleCategory.HUD),
        e("speed_hud","Speed HUD","Displays horizontal movement speed.",ModuleCategory.HUD),
        e("keystrokes_hud","Keystrokes HUD","Displays movement key states.",ModuleCategory.HUD),
        e("cps_counter","CPS Counter","Counts local mouse clicks per second.",ModuleCategory.HUD),
        e("armor_hud","Armor HUD","Displays equipped armor durability.",ModuleCategory.HUD),
        e("durability_hud","Durability HUD","Displays held-item durability.",ModuleCategory.HUD),
        e("potion_hud","Potion HUD","Displays active status effects.",ModuleCategory.HUD),
        e("target_hud","Target HUD","Displays information about the current crosshair target.",ModuleCategory.HUD),
        e("custom_crosshair","Custom Crosshair","Enables crosshair customization settings.",ModuleCategory.VISUALS),
        e("block_overlay","Block Overlay","Customizes the block selection outline.",ModuleCategory.VISUALS),
        e("time_changer","Time Changer","Changes local visual time only.",ModuleCategory.VISUALS),
        e("weather_changer","Weather Changer","Changes local weather visuals only.",ModuleCategory.VISUALS),
        e("no_fog","No Fog","Reduces or disables supported client fog effects.",ModuleCategory.VISUALS),
        e("particle_customizer","Particle Customizer","Controls visual particle density.",ModuleCategory.VISUALS),
        e("entity_culling","Entity Culling","Placeholder for visibility-based entity culling integration.",ModuleCategory.PERFORMANCE),
        e("animation_settings","Animation Settings","Controls supported first-person animation options.",ModuleCategory.RENDER),
        e("fov_changer","FOV Changer","Provides a custom field-of-view setting.",ModuleCategory.RENDER),
        e("screenshot_manager","Screenshot Manager","Opens the Minecraft screenshot folder.",ModuleCategory.UTILITY),
        e("auto_reconnect","Auto Reconnect","Reconnect helper for previously joined servers.",ModuleCategory.UTILITY),
        e("chat_customizer","Chat Customizer","Client-side chat appearance preferences.",ModuleCategory.UTILITY),
        e("module_profiles","Module Profiles","Stores named module configurations.",ModuleCategory.UTILITY),
        e("waypoints","Waypoints","Stores personal coordinate markers.",ModuleCategory.WORLD),
        e("coordinate_notes","Coordinate Notes","Saves notes linked to coordinates.",ModuleCategory.WORLD),
        e("seed_info","Seed Information","Shows seed information only when the client has access to it.",ModuleCategory.WORLD),
        e("slime_chunk_viewer","Slime Chunk Viewer","Displays slime-chunk information when the world seed is known.",ModuleCategory.WORLD),
        e("structure_locator","Structure Locator","Uses vanilla locate results; no hidden server data is exposed.",ModuleCategory.WORLD),
        e("biome_locator","Biome Locator","Uses vanilla biome search results where available.",ModuleCategory.WORLD),
        e("inventory_preview","Inventory Preview","Quick inventory overview.",ModuleCategory.PLAYER),
        e("auto_eat","Auto Eat","Uses food only when enabled and safe to do so.",ModuleCategory.PLAYER),
        e("auto_tool","Auto Tool","Selects a suitable hotbar tool for the targeted block.",ModuleCategory.PLAYER),
        e("item_counter","Item Counter","Displays selected inventory item counts.",ModuleCategory.PLAYER),
        e("totem_counter","Totem Counter","Displays carried totem count.",ModuleCategory.PLAYER),
        e("status_effects","Status Effects","Displays active potion effects.",ModuleCategory.PLAYER),
        e("auto_gg","Auto GG","Optional post-game chat message helper.",ModuleCategory.UTILITY),
        e("chat_translator","Chat Translator","Translation integration hook; requires a configured provider.",ModuleCategory.UTILITY),
        e("friend_manager","Friend Manager","Local friend list and annotations.",ModuleCategory.UTILITY),
        e("enemy_manager","Enemy Manager","Local player annotations; does not affect other players.",ModuleCategory.UTILITY),
        e("server_manager","Server Manager","Organizes saved server entries.",ModuleCategory.UTILITY),
        e("config_export","Config Export","Exports client settings to a file.",ModuleCategory.UTILITY),
        e("config_import","Config Import","Imports client settings from a file.",ModuleCategory.UTILITY),
        e("hud_editor","HUD Editor","Opens the HUD layout editor.",ModuleCategory.HUD),
        e("hud_presets","HUD Presets","Switches between saved HUD layouts.",ModuleCategory.HUD),
        e("custom_text","Custom Text","Adds custom text to the HUD.",ModuleCategory.HUD),
        e("ping_hud","Ping HUD","Displays server latency when available.",ModuleCategory.HUD),
        e("memory_hud","Memory HUD","Displays used and allocated JVM memory.",ModuleCategory.HUD),
        e("render_distance_hud","Render Distance HUD","Displays current render distance.",ModuleCategory.HUD),
        e("chunk_coordinates","Chunk Coordinates","Displays current chunk coordinates.",ModuleCategory.HUD),
        e("light_level_hud","Light Level HUD","Displays block light and sky light.",ModuleCategory.HUD),
        e("durability_alert","Durability Alert","Warns when equipped gear is nearly broken.",ModuleCategory.HUD),
        e("low_health_alert","Low Health Alert","Displays a configurable low-health warning.",ModuleCategory.HUD),
        e("armor_alert","Armor Alert","Warns when armor durability is low.",ModuleCategory.HUD),
        e("zoom_sensitivity","Zoom Sensitivity","Configures zoom sensitivity.",ModuleCategory.RENDER),
        e("smooth_camera","Smooth Camera","Uses the vanilla cinematic camera option.",ModuleCategory.RENDER),
        e("view_bobbing","View Bobbing","Controls vanilla view bobbing.",ModuleCategory.RENDER),
        e("entity_shadows","Entity Shadows","Controls vanilla entity shadows.",ModuleCategory.RENDER),
        e("cloud_control","Cloud Control","Controls vanilla cloud rendering.",ModuleCategory.RENDER),
        e("particle_control","Particle Control","Controls vanilla particle rendering.",ModuleCategory.RENDER),
        e("dynamic_fov","Dynamic FOV","Controls vanilla movement FOV effects.",ModuleCategory.RENDER),
        e("fullscreen_toggle","Fullscreen Toggle","Quick fullscreen toggle.",ModuleCategory.UTILITY),
        e("screenshot_capture","Screenshot Capture","Captures a Minecraft screenshot.",ModuleCategory.UTILITY),
        e("debug_overlay","Debug Overlay","Toggles the vanilla debug overlay.",ModuleCategory.UTILITY),
        e("performance_profiles","Performance Profiles","Applies MXR performance presets.",ModuleCategory.PERFORMANCE),
        e("chunk_loading_control","Chunk Loading Control","Provides conservative client chunk-loading preferences.",ModuleCategory.PERFORMANCE),
        e("entity_distance_control","Entity Distance Control","Controls vanilla entity distance scaling.",ModuleCategory.PERFORMANCE),
        e("simulation_distance_control","Simulation Distance Control","Controls vanilla simulation distance.",ModuleCategory.PERFORMANCE),
        e("render_distance_control","Render Distance Control","Controls vanilla render distance.",ModuleCategory.PERFORMANCE),
        e("vsync_control","VSync Control","Controls vanilla vertical synchronization.",ModuleCategory.PERFORMANCE),
        e("cloud_performance","Cloud Performance","Disables expensive cloud rendering.",ModuleCategory.PERFORMANCE),
        e("texture_performance","Texture Performance","Reduces texture mipmap workload.",ModuleCategory.PERFORMANCE),
        e("biome_blend_control","Biome Blend Control","Reduces biome blending workload.",ModuleCategory.PERFORMANCE),
        e("particle_performance","Particle Performance","Reduces particle workload.",ModuleCategory.PERFORMANCE),
        e("background_fps","Background FPS","Reduces the frame cap while unfocused.",ModuleCategory.PERFORMANCE),
        e("pause_on_lost_focus","Pause on Lost Focus","Uses the vanilla pause-on-lost-focus behavior.",ModuleCategory.PERFORMANCE),
        e("combat_stats","Combat Stats","Displays local combat statistics.",ModuleCategory.COMBAT),
        e("hit_sound","Hit Sound","Optional local hit confirmation sound.",ModuleCategory.COMBAT),
        e("combo_counter","Combo Counter","Counts consecutive local hits.",ModuleCategory.COMBAT),
        e("attack_indicator","Attack Indicator","Displays the vanilla attack cooldown indicator.",ModuleCategory.COMBAT),
        e("reach_display","Reach Display","Displays measured crosshair distance for local inspection.",ModuleCategory.COMBAT),
        e("totem_status","Totem Status","Displays totem status in the HUD.",ModuleCategory.COMBAT),
        e("projectile_info","Projectile Info","Displays basic projectile information.",ModuleCategory.COMBAT),
        e("crosshair_info","Crosshair Info","Displays crosshair target information.",ModuleCategory.COMBAT),
        e("player_list_hud","Player List HUD","Displays the vanilla player list on demand.",ModuleCategory.HUD),
        e("server_info_hud","Server Info HUD","Displays current server address and status.",ModuleCategory.HUD),
        e("world_info_hud","World Info HUD","Displays dimension and world information.",ModuleCategory.HUD),
        e("session_stats","Session Stats","Tracks session playtime and local statistics.",ModuleCategory.UTILITY),
        e("quick_settings","Quick Settings","Opens frequently used client settings.",ModuleCategory.UTILITY),
        e("notification_center","Notification Center","Displays MXR client notifications.",ModuleCategory.UTILITY),
        e("update_checker","Update Checker","Checks GitHub release metadata when requested.",ModuleCategory.UTILITY),
        e("experimental_settings","Experimental Settings","Shows experimental client preferences.",ModuleCategory.UTILITY),
        e("replay_camera","Replay Camera","Local camera utility; does not move or hide the server-side player.",ModuleCategory.VISUALS),
        e("phantom_view","Phantom View","Detaches the local camera while the player remains server-authoritative.",ModuleCategory.VISUALS),
        e("waypoint_share","Waypoint Share","Exports waypoint files for sharing.",ModuleCategory.WORLD),
        e("map_markers","Map Markers","Stores local map annotations.",ModuleCategory.WORLD),
        e("exploration_log","Exploration Log","Records visited coordinates locally.",ModuleCategory.WORLD)
    );
    private static Entry e(String id,String name,String description,ModuleCategory category) {
        return new Entry(id,name,description,category);
    }
    public static void registerAll() {
        for (Entry entry : ENTRIES) {
            VanillaOptionModule option = switch (entry.id()) {
                case "fullbright" -> new VanillaOptionModule(entry.id(),entry.name(),entry.description(),entry.category(),"gamma",16.0);
                case "no_clouds", "cloud_performance" -> new VanillaOptionModule(entry.id(),entry.name(),entry.description(),entry.category(),"cloudStatus","OFF");
                case "no_entity_shadows", "entity_shadows" -> new VanillaOptionModule(entry.id(),entry.name(),entry.description(),entry.category(),"entityShadows",false);
                case "minimal_particles", "particle_control", "particle_performance" -> new VanillaOptionModule(entry.id(),entry.name(),entry.description(),entry.category(),"particles","MINIMAL");
                case "low_mipmaps", "texture_performance" -> new VanillaOptionModule(entry.id(),entry.name(),entry.description(),entry.category(),"mipmapLevels",0);
                case "auto_jump" -> new VanillaOptionModule(entry.id(),entry.name(),entry.description(),entry.category(),"autoJump",true);
                case "smooth_camera" -> new VanillaOptionModule(entry.id(),entry.name(),entry.description(),entry.category(),"smoothCamera",true);
                case "view_bobbing" -> new VanillaOptionModule(entry.id(),entry.name(),entry.description(),entry.category(),"bobView",false);
                case "dynamic_fov" -> new VanillaOptionModule(entry.id(),entry.name(),entry.description(),entry.category(),"effectsScale",0.0);
                default -> null;
            };
            ModuleRegistry.register(option != null ? option :
                new ClientModule(entry.id(),entry.name(),entry.description(),entry.category()) {});
        }
    }
    public static int size() { return ENTRIES.size(); }
}
