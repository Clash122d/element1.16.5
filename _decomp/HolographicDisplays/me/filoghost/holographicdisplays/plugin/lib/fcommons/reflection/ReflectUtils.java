// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection;

import org.jetbrains.annotations.Nullable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class ReflectUtils
{
    public static boolean isClassLoaded(final String className) {
        try {
            Class.forName(className);
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    public static <T> Class<T> boxPrimitiveClass(final Class<T> clazz) {
        if (clazz.isPrimitive()) {
            if (clazz == Double.TYPE) {
                return (Class<T>)Double.class;
            }
            if (clazz == Float.TYPE) {
                return (Class<T>)Float.class;
            }
            if (clazz == Long.TYPE) {
                return (Class<T>)Long.class;
            }
            if (clazz == Integer.TYPE) {
                return (Class<T>)Integer.class;
            }
            if (clazz == Short.TYPE) {
                return (Class<T>)Short.class;
            }
            if (clazz == Byte.TYPE) {
                return (Class<T>)Byte.class;
            }
            if (clazz == Character.TYPE) {
                return (Class<T>)Character.class;
            }
            if (clazz == Boolean.TYPE) {
                return (Class<T>)Boolean.class;
            }
            if (clazz == Void.TYPE) {
                return (Class<T>)Void.class;
            }
        }
        return clazz;
    }
    
    @Nullable
    public static Class<?> getClassFromType(final Type type) {
        if (type instanceof Class) {
            return (Class)type;
        }
        if (type instanceof ParameterizedType) {
            final ParameterizedType parameterizedType = (ParameterizedType)type;
            if (parameterizedType.getRawType() instanceof Class) {
                return (Class)parameterizedType.getRawType();
            }
        }
        return null;
    }
}
