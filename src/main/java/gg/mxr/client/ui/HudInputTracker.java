package gg.mxr.client.ui;

import java.util.ArrayDeque;
import java.util.Deque;
import gg.mxr.client.MXRClient;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;

/** Tracks only local physical mouse presses for the optional CPS HUD. */
@EventBusSubscriber(modid = MXRClient.MOD_ID, value = Dist.CLIENT)
public final class HudInputTracker {
    private static final Deque<Long> LEFT_CLICKS = new ArrayDeque<>();
    private HudInputTracker() {}

    @SubscribeEvent
    public static void onMouseButton(InputEvent.MouseButton.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.gui.screen() != null
                || event.getButton() != 0
                || event.getAction() != 1) return;
        long now = System.currentTimeMillis();
        synchronized (LEFT_CLICKS) {
            LEFT_CLICKS.addLast(now);
            trim(now);
        }
    }

    public static int clicksPerSecond() {
        long now = System.currentTimeMillis();
        synchronized (LEFT_CLICKS) {
            trim(now);
            return LEFT_CLICKS.size();
        }
    }

    private static void trim(long now) {
        while (!LEFT_CLICKS.isEmpty() && now - LEFT_CLICKS.peekFirst() > 1000L) {
            LEFT_CLICKS.removeFirst();
        }
    }
}
