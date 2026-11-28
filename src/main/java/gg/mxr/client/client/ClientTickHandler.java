package gg.mxr.client.client;

import gg.mxr.client.MXRClient;
import gg.mxr.client.ui.ClickGuiScreen;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = MXRClient.MOD_ID, value = net.neoforged.api.distmarker.Dist.CLIENT)
public final class ClientTickHandler {
    private ClientTickHandler() {}
    @SubscribeEvent public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        while (ClientKeys.OPEN_CLICK_GUI.consumeClick()) {
            if (minecraft.player != null && minecraft.gui.screen() == null) {
                minecraft.gui.setScreen(new ClickGuiScreen());
            }
        }
    }
}
