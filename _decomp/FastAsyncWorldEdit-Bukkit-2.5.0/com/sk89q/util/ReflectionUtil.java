// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.util;

import java.lang.reflect.Field;

public final class ReflectionUtil
{
    private ReflectionUtil() {
    }
    
    public static <T> T getField(final Object from, final String name) {
        if (from instanceof Class) {
            return getField((Class<?>)from, null, name);
        }
        return getField(from.getClass(), from, name);
    }
    
    public static <T> T getField(Class<?> checkClass, final Object from, final String name) {
        while (true) {
            try {
                final Field field = checkClass.getDeclaredField(name);
                field.setAccessible(true);
                return (T)field.get(from);
            }
            catch (final NoSuchFieldException | IllegalAccessException ex) {
                if (checkClass.getSuperclass() == Object.class || (checkClass = checkClass.getSuperclass()) == null) {
                    return null;
                }
                continue;
            }
            break;
        }
    }
}
