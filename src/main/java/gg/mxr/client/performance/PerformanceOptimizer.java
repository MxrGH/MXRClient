package gg.mxr.client.performance;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import gg.mxr.client.MXRClient;
import net.minecraft.client.Minecraft;

/** Applies low-overhead vanilla option changes once when a profile is selected. */
public final class PerformanceOptimizer {
    private PerformanceOptimizer() {}
    public static void apply(PerformanceProfile profile) {
        try {
            Object options = Minecraft.class.getField("options").get(Minecraft.getInstance());
            set(options, "renderDistance", profile.renderDistance());
            set(options, "simulationDistance", profile.simulationDistance());
            set(options, "entityDistanceScaling", profile.entityDistance());
            set(options, "biomeBlendRadius", profile.biomeBlend());
            set(options, "entityShadows", false);
            set(options, "mipmapLevels", 0);
            set(options, "enableVsync", false);
            setEnum(options, "particles", profile.particleMode());
            setEnum(options, "cloudStatus", "OFF");
            MXRClient.LOGGER.info("Applied MXR {} performance profile.", profile.label());
        } catch (ReflectiveOperationException exception) {
            MXRClient.LOGGER.warn("Could not access Minecraft video options.", exception);
        }
    }
    private static void set(Object options, String name, Object value) {
        try {
            Object option = options.getClass().getField(name).get(options);
            for (Method method : option.getClass().getMethods()) {
                if (method.getName().equals("set") && method.getParameterCount() == 1) {
                    method.invoke(option, value);
                    return;
                }
            }
        } catch (ReflectiveOperationException | IllegalArgumentException exception) {
            MXRClient.LOGGER.debug("Skipping unavailable option {}", name);
        }
    }
    private static void setEnum(Object options, String name, String constant) {
        try {
            Field field = options.getClass().getField(name);
            Object option = field.get(options);
            Object current = option.getClass().getMethod("get").invoke(option);
            if (!(current instanceof Enum<?> enumValue)) return;
            @SuppressWarnings({"rawtypes", "unchecked"})
            Object value = Enum.valueOf((Class) enumValue.getDeclaringClass(), constant);
            set(options, name, value);
        } catch (ReflectiveOperationException | IllegalArgumentException exception) {
            MXRClient.LOGGER.debug("Skipping unavailable option {}", name);
        }
    }
}
