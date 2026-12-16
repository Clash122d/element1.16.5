// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import lombok.NonNull;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import java.lang.invoke.MethodHandles;

public class ReflectionUtil
{
    private static MethodHandles.Lookup METHODHANDLE_LOOKUPER;
    private static Field MODIFIERS_FIELD;
    private static Object THE_UNSAFE;
    private static MethodHandle PUT_OBJECT;
    private static MethodHandle STATIC_FIELD_OFFSET;
    
    public static Class getClass(final String name) {
        try {
            return Class.forName(name);
        }
        catch (final Throwable ignored) {
            throw new RuntimeException("failed to load a class", ignored);
        }
    }
    
    public static Method getMethod(final Class<?> clazz, final String method, final Class<?>... parameterTypes) {
        try {
            final Method m = clazz.getDeclaredMethod(method, parameterTypes);
            m.setAccessible(true);
            return m;
        }
        catch (final Throwable ignored) {
            return null;
        }
    }
    
    public static Field getField(final Class<?> clazz, final String field) {
        try {
            final Field f = clazz.getDeclaredField(field);
            f.setAccessible(true);
            return f;
        }
        catch (final Throwable ignored) {
            return null;
        }
    }
    
    public static Object getFieldValue(final Class<?> clazz, final Object target, final String field) {
        try {
            final Field f = clazz.getDeclaredField(field);
            f.setAccessible(true);
            return f.get(target);
        }
        catch (final Throwable ignored) {
            return null;
        }
    }
    
    public static Object getFieldValue(@NonNull final Field field, final Object target) {
        if (field == null) {
            throw new NullPointerException("field is marked non-null but is null");
        }
        try {
            return field.get(target);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public static boolean setFieldValue(@NonNull final Field field, final Object target, final Object value) {
        if (field == null) {
            throw new NullPointerException("field is marked non-null but is null");
        }
        try {
            field.set(target, value);
            return true;
        }
        catch (final Throwable e) {
            return false;
        }
    }
    
    public static boolean setFieldValue(final String fieldName, final Object target, final Object value) {
        try {
            final Field field = getField(target.getClass(), fieldName);
            if (field != null) {
                field.setAccessible(true);
                field.set(target, value);
                return true;
            }
        }
        catch (final Throwable t) {}
        return false;
    }
    
    public static boolean setFinalFieldValue(final String fieldName, final Object target, final Object value) {
        try {
            final Field field = getField(target.getClass(), fieldName);
            if (field != null) {
                field.setAccessible(true);
                final Field modifiersField = Field.class.getDeclaredField("modifiers");
                modifiersField.setAccessible(true);
                modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
                field.set(target, value);
                return true;
            }
        }
        catch (final Throwable t) {}
        return false;
    }
    
    public static boolean setFinalFieldValue(@NonNull final Field field, final Object target, final Object value) {
        if (field == null) {
            throw new NullPointerException("field is marked non-null but is null");
        }
        try {
            field.setAccessible(true);
            if (Integer.parseInt(System.getProperty("java.version").split("\\.")[0]) < 12) {
                final Field modifiersField = Field.class.getDeclaredField("modifiers");
                modifiersField.setAccessible(true);
                modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            }
            field.set(target, value);
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    public static MethodHandle createStaticFinalSetter(final Class<?> className, final String fieldName) {
        final Field field = getField(className, fieldName);
        if (field == null) {
            return null;
        }
        if (ReflectionUtil.MODIFIERS_FIELD == null) {
            if (ReflectionUtil.THE_UNSAFE == null) {
                try {
                    ReflectionUtil.THE_UNSAFE = getField(Class.forName("sun.misc.Unsafe"), "theUnsafe").get(null);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                    return null;
                }
                ReflectionUtil.STATIC_FIELD_OFFSET = getMethodHandle(ReflectionUtil.THE_UNSAFE.getClass(), "staticFieldOffset", Field.class).bindTo(ReflectionUtil.THE_UNSAFE);
                ReflectionUtil.PUT_OBJECT = getMethodHandle(ReflectionUtil.THE_UNSAFE.getClass(), "putObject", Object.class, Long.TYPE, Object.class).bindTo(ReflectionUtil.THE_UNSAFE);
            }
            try {
                final long offset = ReflectionUtil.STATIC_FIELD_OFFSET.invoke(field);
                return MethodHandles.insertArguments(ReflectionUtil.PUT_OBJECT, 0, className, offset);
            }
            catch (final Throwable t) {
                t.printStackTrace();
                return null;
            }
        }
        try {
            ReflectionUtil.MODIFIERS_FIELD.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            return ReflectionUtil.METHODHANDLE_LOOKUPER.unreflectSetter(field);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static MethodHandle getMethodHandle(final Class<?> className, final String method, final Class<?>... parameters) {
        if (className != null) {
            try {
                return ReflectionUtil.METHODHANDLE_LOOKUPER.unreflect(getMethod(className, method, parameters));
            }
            catch (final Exception ex) {}
        }
        return null;
    }
    
    public static boolean isTypeOf(Class<?> clazz, final Class<?> superClass) {
        if (!clazz.equals(superClass)) {
            clazz = clazz.getSuperclass();
            return !clazz.equals(Object.class) && isTypeOf(clazz, superClass);
        }
        return true;
    }
    
    static {
        ReflectionUtil.METHODHANDLE_LOOKUPER = MethodHandles.lookup();
        ReflectionUtil.MODIFIERS_FIELD = getField(Field.class, "modifiers");
    }
}
