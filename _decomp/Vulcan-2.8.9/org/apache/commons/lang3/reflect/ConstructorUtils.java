// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.reflect;

import java.lang.reflect.Modifier;
import java.lang.reflect.Executable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import org.apache.commons.lang3.Validate;
import java.lang.reflect.Constructor;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.ArrayUtils;

public class ConstructorUtils
{
    public static <T> T invokeConstructor(final Class<T> clazz, Object... nullToEmpty) {
        nullToEmpty = ArrayUtils.nullToEmpty(nullToEmpty);
        return invokeConstructor(clazz, nullToEmpty, ClassUtils.toClass(nullToEmpty));
    }
    
    public static <T> T invokeConstructor(final Class<T> clazz, Object[] initargs, final Class<?>[] array) {
        initargs = ArrayUtils.nullToEmpty(initargs);
        final Constructor<T> matchingAccessibleConstructor = getMatchingAccessibleConstructor(clazz, ArrayUtils.nullToEmpty(array));
        if (matchingAccessibleConstructor == null) {
            throw new NoSuchMethodException("No such accessible constructor on object: " + clazz.getName());
        }
        if (matchingAccessibleConstructor.isVarArgs()) {
            initargs = MethodUtils.getVarArgs(initargs, matchingAccessibleConstructor.getParameterTypes());
        }
        return (T)matchingAccessibleConstructor.newInstance(initargs);
    }
    
    public static <T> T invokeExactConstructor(final Class<T> clazz, Object... nullToEmpty) {
        nullToEmpty = ArrayUtils.nullToEmpty(nullToEmpty);
        return invokeExactConstructor(clazz, nullToEmpty, ClassUtils.toClass(nullToEmpty));
    }
    
    public static <T> T invokeExactConstructor(final Class<T> clazz, Object[] nullToEmpty, final Class<?>[] array) {
        nullToEmpty = ArrayUtils.nullToEmpty(nullToEmpty);
        final Constructor<T> accessibleConstructor = getAccessibleConstructor(clazz, ArrayUtils.nullToEmpty(array));
        if (accessibleConstructor == null) {
            throw new NoSuchMethodException("No such accessible constructor on object: " + clazz.getName());
        }
        return accessibleConstructor.newInstance(nullToEmpty);
    }
    
    public static <T> Constructor<T> getAccessibleConstructor(final Class<T> clazz, final Class<?>... parameterTypes) {
        Validate.notNull(clazz, "cls", new Object[0]);
        try {
            return getAccessibleConstructor(clazz.getConstructor(parameterTypes));
        }
        catch (final NoSuchMethodException ex) {
            return null;
        }
    }
    
    public static <T> Constructor<T> getAccessibleConstructor(final Constructor<T> constructor) {
        Validate.notNull(constructor, "ctor", new Object[0]);
        return (MemberUtils.isAccessible(constructor) && isAccessible(constructor.getDeclaringClass())) ? constructor : null;
    }
    
    public static <T> Constructor<T> getMatchingAccessibleConstructor(final Class<T> clazz, final Class<?>... parameterTypes) {
        Validate.notNull(clazz, "cls", new Object[0]);
        try {
            final Constructor constructor = clazz.getConstructor((Class[])parameterTypes);
            MemberUtils.setAccessibleWorkaround(constructor);
            return constructor;
        }
        catch (final NoSuchMethodException ex) {
            Executable executable = null;
            for (final Constructor constructor2 : clazz.getConstructors()) {
                if (MemberUtils.isMatchingConstructor(constructor2, parameterTypes)) {
                    final Constructor<Object> accessibleConstructor = getAccessibleConstructor(constructor2);
                    if (accessibleConstructor != null) {
                        MemberUtils.setAccessibleWorkaround(accessibleConstructor);
                        if (executable == null || MemberUtils.compareConstructorFit(accessibleConstructor, (Constructor<?>)executable, parameterTypes) < 0) {
                            executable = accessibleConstructor;
                        }
                    }
                }
            }
            return (Constructor<T>)executable;
        }
    }
    
    private static boolean isAccessible(final Class<?> clazz) {
        for (Class<?> enclosingClass = clazz; enclosingClass != null; enclosingClass = enclosingClass.getEnclosingClass()) {
            if (!Modifier.isPublic(enclosingClass.getModifiers())) {
                return false;
            }
        }
        return true;
    }
}
