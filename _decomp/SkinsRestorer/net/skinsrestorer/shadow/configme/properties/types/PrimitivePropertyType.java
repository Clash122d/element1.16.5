// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties.types;

import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.function.Function;

public class PrimitivePropertyType<T> implements PropertyType<T>
{
    public static final PropertyType<Long> LONG;
    public static final PropertyType<Integer> INTEGER;
    public static final PropertyType<Double> DOUBLE;
    public static final PropertyType<Float> FLOAT;
    public static final PropertyType<Short> SHORT;
    public static final PropertyType<Byte> BYTE;
    public static final PropertyType<Boolean> BOOLEAN;
    public static final PropertyType<String> STRING;
    public static final PropertyType<String> LOWERCASE_STRING;
    private final Function<Object, T> convertFunction;
    private final Function<T, Object> exportValueFunction;
    
    public PrimitivePropertyType(@NotNull final Function<Object, T> convertFunction) {
        this((Function<Object, Object>)convertFunction, t -> t);
    }
    
    public PrimitivePropertyType(@NotNull final Function<Object, T> convertFunction, @NotNull final Function<T, Object> exportValueFunction) {
        this.convertFunction = convertFunction;
        this.exportValueFunction = exportValueFunction;
    }
    
    @Nullable
    @Override
    public T convert(@Nullable final Object object, @NotNull final ConvertErrorRecorder errorRecorder) {
        return this.convertFunction.apply(object);
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final T value) {
        return this.exportValueFunction.apply(value);
    }
    
    @NotNull
    private static <T> PrimitivePropertyType<T> fromNumber(@NotNull final Function<Number, T> function) {
        return new PrimitivePropertyType<T>(object -> (object instanceof Number) ? function.apply(object) : null);
    }
    
    static {
        LONG = fromNumber(Number::longValue);
        INTEGER = fromNumber(Number::intValue);
        DOUBLE = fromNumber(Number::doubleValue);
        FLOAT = fromNumber(Number::floatValue);
        SHORT = fromNumber(Number::shortValue);
        BYTE = fromNumber(Number::byteValue);
        BOOLEAN = new PrimitivePropertyType<Boolean>(object -> (object instanceof Boolean) ? object : null);
        STRING = new PrimitivePropertyType<String>(object -> (object == null) ? null : object.toString());
        LOWERCASE_STRING = new PrimitivePropertyType<String>(object -> (object == null) ? null : object.toString().toLowerCase());
    }
}
