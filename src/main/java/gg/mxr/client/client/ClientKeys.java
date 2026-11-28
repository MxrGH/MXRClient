package gg.mxr.client.client;

import com.mojang.blaze3d.platform.InputConstants;
import gg.mxr.client.MXRClient;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@EventBusSubscriber(modid = MXRClient.MOD_ID, value = net.neoforged.api.distmarker.Dist.CLIENT)
public final class ClientKeys {
    public static final KeyMapping.Category CATEGORY =
            new KeyMapping.Category(Identifier.fromNamespaceAndPath(MXRClient.MOD_ID, "main"));
    public static final KeyMapping OPEN_CLICK_GUI =
            new KeyMapping("key.mxrclient.open_click_gui", InputConstants.KEY_RSHIFT, CATEGORY);

    private ClientKeys() {}
    @SubscribeEvent public static void register(RegisterKeyMappingsEvent event) {
        event.registerCategory(CATEGORY);
        event.register(OPEN_CLICK_GUI);
    }
}
