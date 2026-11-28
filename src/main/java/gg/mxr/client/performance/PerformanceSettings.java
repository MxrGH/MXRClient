package gg.mxr.client.performance;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import gg.mxr.client.MXRClient;
import net.neoforged.fml.loading.FMLPaths;

public final class PerformanceSettings {
    private static final Path FILE = FMLPaths.CONFIGDIR.get().resolve("mxrclient/performance.properties");
    private static PerformanceProfile active = PerformanceProfile.BALANCED;
    private static boolean autoApply;
    private PerformanceSettings() {}

    public static void load() {
        if (Files.exists(FILE)) {
            Properties p = new Properties();
            try (InputStream in = Files.newInputStream(FILE)) {
                p.load(in);
                active = PerformanceProfile.valueOf(p.getProperty("profile", "BALANCED"));
                autoApply = Boolean.parseBoolean(p.getProperty("autoApply", "false"));
            } catch (IOException | IllegalArgumentException e) {
                MXRClient.LOGGER.warn("Unable to load MXR performance settings.", e);
            }
        }
        if (autoApply) PerformanceOptimizer.apply(active);
    }
    public static void select(PerformanceProfile profile) {
        active = profile;
        save();
        PerformanceOptimizer.apply(profile);
    }
    public static void setAutoApply(boolean enabled) { autoApply = enabled; save(); }
    public static PerformanceProfile active() { return active; }
    public static boolean autoApply() { return autoApply; }

    private static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Properties p = new Properties();
            p.setProperty("profile", active.name());
            p.setProperty("autoApply", Boolean.toString(autoApply));
            try (OutputStream out = Files.newOutputStream(FILE)) { p.store(out, "MXR Client performance settings"); }
        } catch (IOException e) {
            MXRClient.LOGGER.warn("Unable to save MXR performance settings.", e);
        }
    }
}
