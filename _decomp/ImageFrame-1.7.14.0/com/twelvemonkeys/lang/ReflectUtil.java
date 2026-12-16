// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.lang;

public final class ReflectUtil
{
    private ReflectUtil() {
    }
    
    public static Class unwrapType(final Class obj) {
        if (obj == Boolean.class) {
            return Boolean.TYPE;
        }
        if (obj == Byte.class) {
            return Byte.TYPE;
        }
        if (obj == Character.class) {
            return Character.TYPE;
        }
        if (obj == Double.class) {
            return Double.TYPE;
        }
        if (obj == Float.class) {
            return Float.TYPE;
        }
        if (obj == Integer.class) {
            return Integer.TYPE;
        }
        if (obj == Long.class) {
            return Long.TYPE;
        }
        if (obj == Short.class) {
            return Short.TYPE;
        }
        throw new IllegalArgumentException("Not a primitive wrapper: " + obj);
    }
    
    public static Class wrapType(final Class obj) {
        if (obj == Boolean.TYPE) {
            return Boolean.class;
        }
        if (obj == Byte.TYPE) {
            return Byte.class;
        }
        if (obj == Character.TYPE) {
            return Character.class;
        }
        if (obj == Double.TYPE) {
            return Double.class;
        }
        if (obj == Float.TYPE) {
            return Float.class;
        }
        if (obj == Integer.TYPE) {
            return Integer.class;
        }
        if (obj == Long.TYPE) {
            return Long.class;
        }
        if (obj == Short.TYPE) {
            return Short.class;
        }
        throw new IllegalArgumentException("Not a primitive type: " + obj);
    }
    
    public static boolean isPrimitiveWrapper(final Class clazz) {
        return clazz == Boolean.class || clazz == Byte.class || clazz == Character.class || clazz == Double.class || clazz == Float.class || clazz == Integer.class || clazz == Long.class || clazz == Short.class;
    }
}
