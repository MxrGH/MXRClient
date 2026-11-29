package gg.mxr.client.module;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import gg.mxr.client.MXRClient;
import net.minecraft.client.Minecraft;

/**
 * Reversible wrapper around one public vanilla Option field.
 * The original value is captured once and restored on disable.
 */
public final class VanillaOptionModule extends ClientModule {
    private final String optionField;
    private final Object requestedValue;
    private Object option;
    private Object previousValue;
    private Method setter;
    private boolean captured;

    public VanillaOptionModule(String id, String name, String description, ModuleCategory category,
                               String optionField, Object requestedValue) {
        super(id, name, description, category);
        this.optionField = optionField;
        this.requestedValue = requestedValue;
    }

    @Override protected void onEnable() {
        try {
            resolveOption();
            Method getter = option.getClass().getMethod("get");
            Object current = getter.invoke(option);
            if (!captured) {
                previousValue = current;
                captured = true;
            }
            Object value = coerce(requestedValue, setter.getParameterTypes()[0]);
            setter.invoke(option, value);
        } catch (ReflectiveOperationException | IllegalArgumentException exception) {
            captured = false;
            previousValue = null;
            option = null;
            setter = null;
            throw new IllegalStateException("Could not enable module '" + id()
                + "': vanilla option '" + optionField + "' is unavailable or incompatible.", exception);
        }
    }

    @Override protected void onDisable() {
        if (!captured) return;
        try {
            setter.invoke(option, previousValue);
            captured = false;
            previousValue = null;
            option = null;
            setter = null;
        } catch (ReflectiveOperationException | IllegalArgumentException exception) {
            // Keep the captured state so a later disable attempt can retry restoration.
            throw new IllegalStateException("Could not restore vanilla option '" + optionField
                + "' while disabling '" + id() + "'.", exception);
        }
    }

    private void resolveOption() throws ReflectiveOperationException {
        Object options = Minecraft.getInstance().options;
        Field field = options.getClass().getField(optionField);
        option = field.get(options);
        Method getter = option.getClass().getMethod("get");
        Class<?> valueType = getter.getReturnType();
        setter = null;
        for (Method candidate : option.getClass().getMethods()) {
            if (candidate.getName().equals("set") && candidate.getParameterCount() == 1
                && compatible(candidate.getParameterTypes()[0], valueType)) {
                setter = candidate;
                break;
            }
        }
        if (setter == null) throw new NoSuchMethodException("No compatible set method for " + optionField);
    }

    private static boolean compatible(Class<?> parameter, Class<?> value) {
        if (parameter.isAssignableFrom(value)) return true;
        return (parameter == boolean.class && value == Boolean.class)
            || (parameter == int.class && value == Integer.class)
            || (parameter == float.class && value == Float.class)
            || (parameter == double.class && value == Double.class)
            || (parameter == long.class && value == Long.class);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static Object coerce(Object requested, Class<?> targetType) {
        if (targetType.isEnum() && requested instanceof String name)
            return Enum.valueOf((Class<? extends Enum>) targetType, name);
        if (requested instanceof Number number) {
            if (targetType == int.class || targetType == Integer.class) return number.intValue();
            if (targetType == float.class || targetType == Float.class) return number.floatValue();
            if (targetType == double.class || targetType == Double.class) return number.doubleValue();
            if (targetType == long.class || targetType == Long.class) return number.longValue();
        }
        return requested;
    }
}
