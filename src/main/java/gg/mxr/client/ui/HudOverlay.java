package gg.mxr.client.ui;

import gg.mxr.client.MXRClient;
import gg.mxr.client.module.ModuleRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.lang.reflect.Method;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

/** Lightweight, client-only HUD renderer. Each line is independently toggleable. */
@EventBusSubscriber(modid = MXRClient.MOD_ID, value = Dist.CLIENT)
public final class HudOverlay {
    private static final int TEXT = 0xFFF0F0F5;
    private static final int MUTED = 0xFFB5B7C2;
    private HudOverlay() {}

    @SubscribeEvent
    public static void render(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        GuiGraphicsExtractor graphics = event.getGuiGraphics();
        int x = 8;
        int y = 8;
        y = drawIfEnabled(graphics, mc, "fps_hud", "FPS: " + mc.getFps(), x, y);
        Player player = mc.player;
        if (player == null) return;
        y = drawIfEnabled(graphics, mc, "coordinates_hud",
            String.format("XYZ: %.1f / %.1f / %.1f", player.getX(), player.getY(), player.getZ()), x, y);
        y = drawIfEnabled(graphics, mc, "direction_hud",
            "Facing: " + player.getDirection().getName(), x, y);
        y = drawIfEnabled(graphics, mc, "speed_hud",
            String.format("Speed: %.2f blocks/tick", player.getDeltaMovement().horizontalDistance()), x, y);
        Runtime runtime = Runtime.getRuntime();
        long usedMb = (runtime.totalMemory() - runtime.freeMemory()) / (1024L * 1024L);
        long maxMb = runtime.maxMemory() / (1024L * 1024L);
        y = drawIfEnabled(graphics, mc, "memory_monitor",
            "Memory: " + usedMb + " / " + maxMb + " MB", x, y);
        y = drawIfEnabled(graphics, mc, "chunk_coordinates",
            "Chunk: " + player.chunkPosition().x() + ", " + player.chunkPosition().z(), x, y);
        y = drawIfEnabled(graphics, mc, "light_level_hud",
            "Light: " + player.level().getMaxLocalRawBrightness(player.blockPosition()), x, y);
        y = drawIfEnabled(graphics, mc, "clock_hud",
            "Local time: " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")), x, y);
        y = drawIfEnabled(graphics, mc, "keystrokes_hud",
            "Keys: " + key("W", mc.options.keyUp.isDown()) + key("A", mc.options.keyLeft.isDown())
                + key("S", mc.options.keyDown.isDown()) + key("D", mc.options.keyRight.isDown())
                + key("SPACE", mc.options.keyJump.isDown()), x, y);
        y = drawIfEnabled(graphics, mc, "cps_counter",
            "CPS: " + HudInputTracker.clicksPerSecond(), x, y);
        y = drawIfEnabled(graphics, mc, "biome_hud",
            "Biome: " + player.level().getBiome(player.blockPosition()).unwrapKey()
                .map(Object::toString).orElse("unknown"), x, y);
        y = drawIfEnabled(graphics, mc, "potion_hud",
            "Effects: " + player.getActiveEffects().size(), x, y);
        y = drawIfEnabled(graphics, mc, "status_effects",
            "Active effects: " + player.getActiveEffects().size(), x, y);
        ItemStack held = player.getMainHandItem();
        int heldRemaining = held.isEmpty() || !held.isDamageableItem() ? -1
            : held.getMaxDamage() - held.getDamageValue();
        y = drawIfEnabled(graphics, mc, "durability_hud",
            heldRemaining < 0 ? "Held item: —" : "Held durability: " + heldRemaining, x, y);
        y = drawIfEnabled(graphics, mc, "durability_alert",
            heldRemaining >= 0 && heldRemaining <= 10 ? "WARNING: held item durability low" : "", x, y);
        y = drawIfEnabled(graphics, mc, "low_health_alert",
            player.getHealth() <= 6.0f ? "WARNING: low health" : "", x, y);
        y = drawIfEnabled(graphics, mc, "armor_hud",
            "Armor pieces: " + armorCount(player), x, y);
        y = drawIfEnabled(graphics, mc, "armor_alert",
            armorNeedsRepair(player) ? "WARNING: armor durability low" : "", x, y);
        y = drawIfEnabled(graphics, mc, "target_hud",
            "Target: " + (mc.hitResult == null ? "none" : mc.hitResult.getType().name()), x, y);
        y = drawIfEnabled(graphics, mc, "render_distance_hud",
            "Render distance: " + optionValue(mc, "renderDistance", "—"), x, y);
        y = drawIfEnabled(graphics, mc, "memory_hud",
            "JVM: " + usedMb + " / " + maxMb + " MB", x, y);
        y = drawIfEnabled(graphics, mc, "server_info_hud",
            "Server: " + (mc.getCurrentServer() == null ? "Singleplayer" : mc.getCurrentServer().ip), x, y);
        y = drawIfEnabled(graphics, mc, "world_info_hud",
            "Dimension: " + player.level().dimension().toString(), x, y);
        y = drawIfEnabled(graphics, mc, "player_list_hud",
            "Players online: " + (mc.getConnection() == null ? 1 : mc.getConnection().getOnlinePlayers().size()), x, y);
        y = drawIfEnabled(graphics, mc, "custom_text", "MXR Client", x, y);
        y = drawIfEnabled(graphics, mc, "session_stats",
            "Session: " + mc.level.getGameTime() / 20 + "s", x, y);
        y = drawIfEnabled(graphics, mc, "exploration_log",
            "Exploration point: " + player.blockPosition().toShortString(), x, y);
        y = drawIfEnabled(graphics, mc, "coordinate_notes",
            "Coordinate note location: " + player.blockPosition().toShortString(), x, y);
        y = drawIfEnabled(graphics, mc, "map_markers",
            "Map marker location: " + player.blockPosition().toShortString(), x, y);
        y = drawIfEnabled(graphics, mc, "waypoint_share",
            "Waypoint export location: " + player.blockPosition().toShortString(), x, y);
        y = drawIfEnabled(graphics, mc, "inventory_preview",
            "Inventory: " + player.getInventory().getNonEquipmentItems().size() + " slots/items", x, y);
    }

    private static int armorCount(Player player) {
        int count = 0;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (!player.getItemBySlot(slot).isEmpty()) count++;
        }
        return count;
    }

    private static boolean armorNeedsRepair(Player player) {
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = player.getItemBySlot(slot);
            if (stack.isDamageableItem() && stack.getMaxDamage() - stack.getDamageValue() <= 10) return true;
        }
        return false;
    }

    private static String key(String name, boolean down) { return down ? "[" + name + "] " : ""; }

    private static String optionValue(Minecraft mc, String fieldName, String fallback) {
        try {
            Object option = mc.options.getClass().getField(fieldName).get(mc.options);
            Method getter = option.getClass().getMethod("get");
            return String.valueOf(getter.invoke(option));
        } catch (ReflectiveOperationException | RuntimeException ignored) {
            return fallback;
        }
    }

    private static int drawIfEnabled(GuiGraphicsExtractor graphics, Minecraft mc,
                                     String id, String text, int x, int y) {
        if (text == null || text.isEmpty() || ModuleRegistry.find(id).filter(module -> module.isEnabled()).isEmpty()) return y;
        graphics.text(mc.font, text, x, y, TEXT, true);
        return y + 11;
    }
}
