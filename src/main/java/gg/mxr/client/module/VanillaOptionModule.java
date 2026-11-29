package gg.mxr.client.module;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import gg.mxr.client.MXRClient;
import net.minecraft.client.Minecraft;

/**
 * Reversible wrapper around a vanilla client option.
 * Modern Minecraft exposes most options through public accessor methods rather
 * than public fields, so resolve the accessor first and only use public fields
 * for the few legacy primitive preferences.
 */
public final class VanillaOptionModule extends ClientModule {
    private final String optionField;
    private final Object requestedValue;
    private Object option;
    private Object previousValue;
    private Method setter;
    private Field primitiveField;
    private Object options;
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
            if (primitiveField != null) {
                previousValue = primitiveField.get(options);
                primitiveField.set(options, coerce(requestedValue, primitiveField.getType()));
            } else {
                Method getter = option.getClass().getMethod("get");
                Object current = getter.invoke(option);
                previousValue = current;
                Object value = coerce(requestedValue, setter.getParameterTypes()[0]);
                setter.invoke(option, value);
            }
            captured = true;
        } catch (ReflectiveOperationException | IllegalArgumentException exception) {
            clearResolved();
            throw new IllegalStateException("Could not enable '" + id()
                + "': option '" + optionField + "' is not exposed by this Minecraft version.", exception);
        }
    }

    @Override protected void onDisable() {
        if (!captured) return;
        try {
            if (primitiveField != null) primitiveField.set(options, previousValue);
            else setter.invoke(option, previousValue);
            captured = false;
            previousValue = null;
            clearResolved();
        } catch (ReflectiveOperationException | IllegalArgumentException exception) {
            throw new IllegalStateException("Could not restore option '" + optionField
                + "' while disabling '" + id() + "'.", exception);
        }
    }

    private void resolveOption() throws ReflectiveOperationException {
        options = Minecraft.getInstance().options;

        // In current Minecraft, OptionInstance values are exposed as methods
        // such as gamma(), renderDistance(), and cloudStatus().
        try {
            Method accessor = options.getClass().getMethod(optionField);
            if (accessor.getParameterCount() == 0) {
                option = accessor.invoke(options);
                if (option != null) {
                    Method getter = option.getClass().getMethod("get");
                    Class<?> valueType = getter.getReturnType();
                    for (Method candidate : option.getClass().getMethods()) {
                        if (candidate.getName().equals("set") && candidate.getParameterCount() == 1
                            && compatible(candidate.getParameterTypes()[0], valueType)) {
                            setter = candidate;
                            break;
                        }
                    }
                    if (setter != null) return;
                }
            }
        } catch (NoSuchMethodException ignored) {
            // Try a public primitive preference below.
        }

        Field field = options.getClass().getField(optionField);
        if (field.getType().isPrimitive() || field.getType() == Boolean.class
            || field.getType() == Integer.class || field.getType() == Double.class
            || field.getType() == Float.class || field.getType() == Long.class) {
            primitiveField = field;
            return;
        }
        throw new NoSuchMethodException("No public OptionInstance accessor or primitive field: " + optionField);
    }

    private void clearResolved() {
        option = null;
        setter = null;
        primitiveField = null;
        options = null;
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
