// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import javax.annotation.Nonnull;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Modifier;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

public class ReflectionUtils
{
    private static Unsafe UNSAFE;
    
    public static <T> T as(final Class<T> t, final Object o) {
        return t.isInstance(o) ? t.cast(o) : null;
    }
    
    public static void setAccessibleNonFinal(final Field field) {
        field.setAccessible(true);
        if (Modifier.isFinal(field.getModifiers())) {
            try {
                final Field lookupField = MethodHandles.Lookup.class.getDeclaredField("IMPL_LOOKUP");
                lookupField.setAccessible(true);
                ((MethodHandles.Lookup)lookupField.get(null)).findSetter(Field.class, "modifiers", Integer.TYPE).invokeExact(field, field.getModifiers() & 0xFFFFFFEF);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void setFailsafeFieldValue(final Field field, final Object target, final Object value) throws IllegalAccessException {
        setAccessibleNonFinal(field);
        field.set(target, value);
    }
    
    public static Object getHandle(final Object wrapper) {
        final Method getHandle = makeMethod(wrapper.getClass(), "getHandle", (Class<?>[])new Class[0]);
        return callMethod(getHandle, wrapper, new Object[0]);
    }
    
    public static Method makeMethod(final Class<?> clazz, final String methodName, final Class<?>... parameters) {
        try {
            return clazz.getDeclaredMethod(methodName, parameters);
        }
        catch (final NoSuchMethodException ex) {
            return null;
        }
        catch (final Exception ex2) {
            throw new RuntimeException(ex2);
        }
    }
    
    public static <T> T callMethod(final Method method, final Object instance, final Object... parameters) {
        if (method == null) {
            throw new RuntimeException("No such method");
        }
        method.setAccessible(true);
        try {
            return (T)method.invoke(instance, parameters);
        }
        catch (final InvocationTargetException ex) {
            throw new RuntimeException(ex.getCause());
        }
        catch (final Exception ex2) {
            throw new RuntimeException(ex2);
        }
    }
    
    public static <T extends AccessibleObject> T setAccessible(final T ao) {
        ao.setAccessible(true);
        return ao;
    }
    
    public static <T> T getField(@Nonnull final Field field, final Object instance) {
        field.setAccessible(true);
        try {
            return (T)field.get(instance);
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static Class<?> getClass(final String name) {
        try {
            return Class.forName(name);
        }
        catch (final ClassNotFoundException ex) {
            return null;
        }
    }
    
    public static <T> Class<? extends T> getClass(final String name, final Class<T> superClass) {
        try {
            return Class.forName(name).asSubclass(superClass);
        }
        catch (final ClassCastException | ClassNotFoundException ex) {
            return null;
        }
    }
    
    public static void unsafeSet(final Field field, final Object base, final Object value) {
        ReflectionUtils.UNSAFE.putObject(base, ReflectionUtils.UNSAFE.objectFieldOffset(field), value);
    }
    
    public static Unsafe getUnsafe() {
        return ReflectionUtils.UNSAFE;
    }
    
    static {
        try {
            final Field unsafeField = Unsafe.class.getDeclaredField("theUnsafe");
            unsafeField.setAccessible(true);
            ReflectionUtils.UNSAFE = (Unsafe)unsafeField.get(null);
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
}
