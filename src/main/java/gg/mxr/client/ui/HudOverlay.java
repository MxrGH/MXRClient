package gg.mxr.client.ui;

import gg.mxr.client.MXRClient;
import gg.mxr.client.module.ModuleRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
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
        if (mc.player == null || mc.options.hideGui) return;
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
            "Chunk: " + player.chunkPosition().x + ", " + player.chunkPosition().z, x, y);
        y = drawIfEnabled(graphics, mc, "light_level_hud",
            "Light: " + player.level().getMaxLocalRawBrightness(player.blockPosition()), x, y);
    }

    private static int drawIfEnabled(GuiGraphicsExtractor graphics, Minecraft mc,
                                     String id, String text, int x, int y) {
        if (ModuleRegistry.find(id).filter(module -> module.isEnabled()).isEmpty()) return y;
        graphics.text(mc.font, text, x, y, TEXT, true);
        return y + 11;
    }
}
