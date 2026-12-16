// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class ReflectionUtil
{
    public static Object invokeStatic(final Class<?> clazz, final String method) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        final Method m = clazz.getDeclaredMethod(method, (Class<?>[])new Class[0]);
        return m.invoke(null, new Object[0]);
    }
    
    public static Object invoke(final Object o, final String method) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        final Method m = o.getClass().getDeclaredMethod(method, (Class<?>[])new Class[0]);
        return m.invoke(o, new Object[0]);
    }
    
    public static <T> T getStatic(final Class<?> clazz, final String f, final Class<T> type) throws NoSuchFieldException, IllegalAccessException {
        final Field field = clazz.getDeclaredField(f);
        field.setAccessible(true);
        return type.cast(field.get(null));
    }
    
    public static void setStatic(final Class<?> clazz, final String f, final Object value) throws NoSuchFieldException, IllegalAccessException {
        final Field field = clazz.getDeclaredField(f);
        field.setAccessible(true);
        field.set(null, value);
    }
    
    public static <T> T getSuper(final Object o, final String f, final Class<T> type) throws NoSuchFieldException, IllegalAccessException {
        final Field field = o.getClass().getSuperclass().getDeclaredField(f);
        field.setAccessible(true);
        return type.cast(field.get(o));
    }
    
    public static <T> T get(final Object instance, final Class<?> clazz, final String f, final Class<T> type) throws NoSuchFieldException, IllegalAccessException {
        final Field field = clazz.getDeclaredField(f);
        field.setAccessible(true);
        return type.cast(field.get(instance));
    }
    
    public static <T> T get(final Object o, final String f, final Class<T> type) throws NoSuchFieldException, IllegalAccessException {
        final Field field = o.getClass().getDeclaredField(f);
        field.setAccessible(true);
        return type.cast(field.get(o));
    }
    
    public static <T> T getPublic(final Object o, final String f, final Class<T> type) throws NoSuchFieldException, IllegalAccessException {
        final Field field = o.getClass().getField(f);
        field.setAccessible(true);
        return type.cast(field.get(o));
    }
    
    public static void set(final Object o, final String f, final Object value) throws NoSuchFieldException, IllegalAccessException {
        final Field field = o.getClass().getDeclaredField(f);
        field.setAccessible(true);
        field.set(o, value);
    }
}
