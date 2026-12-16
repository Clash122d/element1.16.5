// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.UnknownBasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class JavaTypeHelper
{
    protected static <T extends JavaType<?>> HibernateException unknownUnwrap(final Class<?> sourceType, final Class<?> targetType, final T jtd) {
        throw new HibernateException("Could not convert '" + sourceType.getName() + "' to '" + targetType.getName() + "' using '" + jtd.getClass().getName() + "' to unwrap");
    }
    
    protected static <T extends JavaType<?>> HibernateException unknownWrap(final Class<?> valueType, final Class<?> sourceType, final T jtd) {
        throw new HibernateException("Could not convert '" + valueType.getName() + "' to '" + sourceType.getName() + "' using '" + jtd.getClass().getName() + "' to wrap");
    }
    
    public static boolean isTemporal(final JavaType<?> javaType) {
        return javaType != null && javaType.isTemporalType();
    }
    
    public static boolean isUnknown(final JavaType<?> javaType) {
        return javaType == null || javaType.getClass() == UnknownBasicJavaType.class;
    }
}
