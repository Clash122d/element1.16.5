// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Modifier;
import java.lang.reflect.Member;

final class Reflection
{
    public static void ensureStatic(final Member member) {
        if (!Modifier.isStatic(member.getModifiers())) {
            throw new IllegalArgumentException();
        }
    }
    
    public static <T> T getInstance(final Class<T> returnType, final Class<? extends T> implementationType) {
        try {
            final Method getInstanceMethod = implementationType.getDeclaredMethod("getInstance", (Class<?>[])new Class[0]);
            ensureStatic(getInstanceMethod);
            if (getInstanceMethod.getParameterCount() != 0) {
                throw new IllegalArgumentException();
            }
            if (!returnType.isAssignableFrom(getInstanceMethod.getReturnType())) {
                throw new IllegalArgumentException();
            }
            ensureAccessible(getInstanceMethod);
            return (T)getInstanceMethod.invoke(null, new Object[0]);
        }
        catch (final Exception ex) {
            if (implementationType.isEnum()) {
                final T[] enumConstants = (T[])implementationType.getEnumConstants();
                if (enumConstants.length == 1) {
                    return enumConstants[0];
                }
            }
            try {
                final Field instanceField = implementationType.getDeclaredField("instance");
                ensureStatic(instanceField);
                if (!returnType.isAssignableFrom(instanceField.getType())) {
                    throw new IllegalArgumentException();
                }
                ensureAccessible(instanceField);
                return (T)instanceField.get(null);
            }
            catch (final Exception ex2) {
                try {
                    final Field instanceField = implementationType.getDeclaredField("INSTANCE");
                    ensureStatic(instanceField);
                    if (!returnType.isAssignableFrom(instanceField.getType())) {
                        throw new IllegalArgumentException();
                    }
                    ensureAccessible(instanceField);
                    return (T)instanceField.get(null);
                }
                catch (final Exception ex3) {
                    try {
                        final Constructor<? extends T> constructor = implementationType.getDeclaredConstructor((Class<?>[])new Class[0]);
                        ensureAccessible(constructor);
                        return (T)constructor.newInstance(new Object[0]);
                    }
                    catch (final Exception ex4) {
                        throw new RuntimeException("Unable to obtain an instance of " + implementationType.getName());
                    }
                }
            }
        }
    }
    
    public static void ensureAccessible(final AccessibleObject accessibleObject) {
        if (!accessibleObject.isAccessible()) {
            accessibleObject.setAccessible(true);
        }
    }
    
    public static void ensureModifiable(final Field field) {
        if (Modifier.isFinal(field.getModifiers())) {
            try {
                final Field modifierField = Field.class.getDeclaredField("modifiers");
                modifierField.setAccessible(true);
                modifierField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            }
            catch (final IllegalAccessException | NoSuchFieldException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    public static Field findField(Class<?> searchClass, final String fieldName) {
        Field field = null;
        do {
            try {
                field = searchClass.getDeclaredField(fieldName);
            }
            catch (final NoSuchFieldException ignored) {
                searchClass = searchClass.getSuperclass();
            }
        } while (field == null && searchClass != Object.class);
        return field;
    }
    
    private Reflection() {
    }
}
