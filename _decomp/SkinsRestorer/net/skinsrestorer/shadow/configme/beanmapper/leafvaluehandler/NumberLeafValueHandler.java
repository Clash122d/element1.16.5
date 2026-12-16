// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.Collections;
import java.util.HashMap;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.function.Function;
import java.util.Map;

public class NumberLeafValueHandler extends AbstractLeafValueHandler
{
    private static final Map<Class<?>, Function<Number, Number>> NUMBER_CLASSES_TO_CONVERSION;
    
    @Nullable
    public Object convert(@Nullable final Class<?> clazz, @Nullable final Object value) {
        if (value instanceof Number) {
            final Function<Number, Number> numberFunction = NumberLeafValueHandler.NUMBER_CLASSES_TO_CONVERSION.get(clazz);
            return (numberFunction == null) ? null : numberFunction.apply((Number)value);
        }
        return null;
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final Object value) {
        final Class<?> clazz = (value == null) ? null : value.getClass();
        if (NumberLeafValueHandler.NUMBER_CLASSES_TO_CONVERSION.containsKey(clazz)) {
            return value;
        }
        return null;
    }
    
    @NotNull
    private static Map<Class<?>, Function<Number, Number>> createMapOfTypeToTransformFunction() {
        final Map<Class<?>, Function<Number, Number>> map = new HashMap<Class<?>, Function<Number, Number>>();
        map.put(Byte.TYPE, (Function<Number, Number>)Number::byteValue);
        map.put(Byte.class, (Function<Number, Number>)Number::byteValue);
        map.put(Short.TYPE, (Function<Number, Number>)Number::shortValue);
        map.put(Short.class, (Function<Number, Number>)Number::shortValue);
        map.put(Integer.TYPE, (Function<Number, Number>)Number::intValue);
        map.put(Integer.class, (Function<Number, Number>)Number::intValue);
        map.put(Long.TYPE, (Function<Number, Number>)Number::longValue);
        map.put(Long.class, (Function<Number, Number>)Number::longValue);
        map.put(Float.TYPE, (Function<Number, Number>)Number::floatValue);
        map.put(Float.class, (Function<Number, Number>)Number::floatValue);
        map.put(Double.TYPE, (Function<Number, Number>)Number::doubleValue);
        map.put(Double.class, (Function<Number, Number>)Number::doubleValue);
        return Collections.unmodifiableMap((Map<? extends Class<?>, ? extends Function<Number, Number>>)map);
    }
    
    static {
        NUMBER_CLASSES_TO_CONVERSION = createMapOfTypeToTransformFunction();
    }
}
