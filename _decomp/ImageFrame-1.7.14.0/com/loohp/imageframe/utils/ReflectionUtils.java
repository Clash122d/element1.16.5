// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import java.lang.reflect.Method;
import java.lang.reflect.Field;

public class ReflectionUtils
{
    public static Field findDeclaredField(final Class<?> clazz, final Class<?> fieldType, final String... names) throws NoSuchFieldException {
        NoSuchFieldException exception = null;
        for (final String name : names) {
            try {
                final Field field = clazz.getDeclaredField(name);
                if (field.getType().equals(fieldType)) {
                    return field;
                }
            }
            catch (final NoSuchFieldException e) {
                exception = e;
            }
        }
        if (exception == null) {
            throw new NoSuchFieldException();
        }
        throw exception;
    }
    
    public static Method findDeclaredMethod(final Class<?> clazz, final Class<?>[] parameters, final String... names) throws NoSuchMethodException {
        NoSuchMethodException exception = null;
        final int length = names.length;
        int i = 0;
        while (i < length) {
            final String name = names[i];
            try {
                return clazz.getDeclaredMethod(name, parameters);
            }
            catch (final NoSuchMethodException e) {
                exception = e;
                ++i;
                continue;
            }
            break;
        }
        if (exception == null) {
            throw new NoSuchMethodException();
        }
        throw exception;
    }
}
