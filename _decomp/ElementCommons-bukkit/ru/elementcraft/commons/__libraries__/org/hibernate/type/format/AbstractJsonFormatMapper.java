// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.format;

import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public abstract class AbstractJsonFormatMapper implements FormatMapper
{
    @Override
    public final <T> T fromString(final CharSequence charSequence, final JavaType<T> javaType, final WrapperOptions wrapperOptions) {
        final Type type = javaType.getJavaType();
        if (type == String.class || type == Object.class) {
            return (T)charSequence.toString();
        }
        return this.fromString(charSequence, type);
    }
    
    @Override
    public final <T> String toString(final T value, final JavaType<T> javaType, final WrapperOptions wrapperOptions) {
        final Type type = javaType.getJavaType();
        if (type == String.class || type == Object.class) {
            return (String)value;
        }
        return this.toString(value, type);
    }
    
    protected abstract <T> T fromString(final CharSequence p0, final Type p1);
    
    protected abstract <T> String toString(final T p0, final Type p1);
}
