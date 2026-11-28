package gg.mxr.client.module;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import gg.mxr.client.MXRClient;
import net.minecraft.client.Minecraft;

/** Reversible toggle for a native Minecraft client option. */
public final class VanillaOptionModule extends ClientModule {
    private final String optionField;
    private final Object requestedValue;
    private Object previousValue;
    private boolean captured;

    public VanillaOptionModule(String id,String name,String description,ModuleCategory category,
                               String optionField,Object requestedValue) {
        super(id,name,description,category);
        this.optionField=optionField;
        this.requestedValue=requestedValue;
    }

    @Override protected void onEnable() {
        apply(true);
    }
    @Override protected void onDisable() {
        apply(false);
    }

    private void apply(boolean enable) {
        try {
            Object options=Minecraft.getInstance().options;
            Field field=options.getClass().getField(optionField);
            Object option=field.get(options);
            Method getter=option.getClass().getMethod("get");
            if(enable && !captured){previousValue=getter.invoke(option);captured=true;}
            Object value=enable?coerce(requestedValue,getter.invoke(option).getClass()):previousValue;
            for(Method method:option.getClass().getMethods()){
                if(method.getName().equals("set")&&method.getParameterCount()==1){
                    method.invoke(option,value);
                    return;
                }
            }
        }catch(ReflectiveOperationException|IllegalArgumentException exception){
            MXRClient.LOGGER.debug("Option {} is unavailable in this Minecraft version.",optionField);
        }
    }

    @SuppressWarnings({"rawtypes","unchecked"})
    private static Object coerce(Object requested,Class<?> currentType) {
        if(currentType.isEnum() && requested instanceof String name)
            return Enum.valueOf((Class<? extends Enum>)currentType,name);
        if(requested instanceof Number number){
            if(currentType==Integer.class)return number.intValue();
            if(currentType==Float.class)return number.floatValue();
            if(currentType==Double.class)return number.doubleValue();
            if(currentType==Long.class)return number.longValue();
        }
        return requested;
    }
}
