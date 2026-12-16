// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter;

@FunctionalInterface
public interface TypeConverter<T>
{
    T convert(final Object p0);
    
    default T convert(final Object value, final T defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        try {
            return this.convert(value);
        }
        catch (final Exception e) {
            return defaultValue;
        }
    }
}
