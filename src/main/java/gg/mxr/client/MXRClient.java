package gg.mxr.client;

import gg.mxr.client.module.ModuleCatalog;
import gg.mxr.client.performance.PerformanceSettings;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MXRClient.MOD_ID)
public final class MXRClient {
    public static final String MOD_ID = "mxrclient";
    public static final String DISPLAY_NAME = "MXR Client";
    public static final Logger LOGGER = LoggerFactory.getLogger(DISPLAY_NAME);

    public MXRClient() {
        LOGGER.info("{} is initializing.", DISPLAY_NAME);
        ModuleCatalog.registerAll();
        LOGGER.info("Registered {} MXR modules.", ModuleCatalog.size());
        PerformanceSettings.load();
    }
}
