package gg.mxr.client.client;

import gg.mxr.client.MXRClient;
import gg.mxr.client.performance.PerformanceSettings;
import gg.mxr.client.ui.ClickGuiScreen;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = MXRClient.MOD_ID, value = Dist.CLIENT)
public final class ClientTickHandler {
    private static boolean settingsLoaded;
    private ClientTickHandler() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (!settingsLoaded) {
            PerformanceSettings.load();
            settingsLoaded = true;
        }
        Minecraft minecraft = Minecraft.getInstance();
        while (ClientKeys.OPEN_CLICK_GUI.consumeClick()) {
            if (minecraft.player != null && minecraft.gui.screen() == null) {
                minecraft.gui.setScreen(new ClickGuiScreen());
            }
        }
    }
}
