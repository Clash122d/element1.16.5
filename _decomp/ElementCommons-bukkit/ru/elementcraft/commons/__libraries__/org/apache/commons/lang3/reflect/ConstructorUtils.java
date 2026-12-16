// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.reflect;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ClassUtils;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ArrayUtils;
import java.lang.reflect.Member;
import java.util.Objects;
import java.lang.reflect.Constructor;

public class ConstructorUtils
{
    public static <T> Constructor<T> getAccessibleConstructor(final Class<T> cls, final Class<?>... parameterTypes) {
        Objects.requireNonNull(cls, "cls");
        try {
            return getAccessibleConstructor(cls.getConstructor(parameterTypes));
        }
        catch (final NoSuchMethodException e) {
            return null;
        }
    }
    
    public static <T> Constructor<T> getAccessibleConstructor(final Constructor<T> ctor) {
        Objects.requireNonNull(ctor, "ctor");
        return (MemberUtils.isAccessible(ctor) && isAccessible(ctor.getDeclaringClass())) ? ctor : null;
    }
    
    public static <T> Constructor<T> getMatchingAccessibleConstructor(final Class<T> cls, final Class<?>... parameterTypes) {
        Objects.requireNonNull(cls, "cls");
        try {
            return MemberUtils.setAccessibleWorkaround(cls.getConstructor(parameterTypes));
        }
        catch (final NoSuchMethodException ex) {
            Constructor<T> result = null;
            final Constructor<?>[] constructors;
            final Constructor<?>[] ctors = constructors = cls.getConstructors();
            for (Constructor<?> ctor : constructors) {
                if (MemberUtils.isMatchingConstructor(ctor, parameterTypes)) {
                    ctor = getAccessibleConstructor(ctor);
                    if (ctor != null) {
                        MemberUtils.setAccessibleWorkaround(ctor);
                        if (result == null || MemberUtils.compareConstructorFit(ctor, result, parameterTypes) < 0) {
                            final Constructor<T> constructor = result = (Constructor<T>)ctor;
                        }
                    }
                }
            }
            return result;
        }
    }
    
    public static <T> T invokeConstructor(final Class<T> cls, Object... args) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        args = ArrayUtils.nullToEmpty(args);
        return invokeConstructor(cls, args, ClassUtils.toClass(args));
    }
    
    public static <T> T invokeConstructor(final Class<T> cls, Object[] args, Class<?>[] parameterTypes) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        args = ArrayUtils.nullToEmpty(args);
        parameterTypes = ArrayUtils.nullToEmpty(parameterTypes);
        final Constructor<T> ctor = getMatchingAccessibleConstructor(cls, parameterTypes);
        if (ctor == null) {
            throw new NoSuchMethodException("No such accessible constructor on object: " + cls.getName());
        }
        if (ctor.isVarArgs()) {
            final Class<?>[] methodParameterTypes = ctor.getParameterTypes();
            args = MethodUtils.getVarArgs(args, methodParameterTypes);
        }
        return ctor.newInstance(args);
    }
    
    public static <T> T invokeExactConstructor(final Class<T> cls, Object... args) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        args = ArrayUtils.nullToEmpty(args);
        return invokeExactConstructor(cls, args, ClassUtils.toClass(args));
    }
    
    public static <T> T invokeExactConstructor(final Class<T> cls, Object[] args, Class<?>[] parameterTypes) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        args = ArrayUtils.nullToEmpty(args);
        parameterTypes = ArrayUtils.nullToEmpty(parameterTypes);
        final Constructor<T> ctor = getAccessibleConstructor(cls, parameterTypes);
        if (ctor == null) {
            throw new NoSuchMethodException("No such accessible constructor on object: " + cls.getName());
        }
        return ctor.newInstance(args);
    }
    
    private static boolean isAccessible(final Class<?> type) {
        for (Class<?> cls = type; cls != null; cls = cls.getEnclosingClass()) {
            if (!ClassUtils.isPublic(cls)) {
                return false;
            }
        }
        return true;
    }
    
    @Deprecated
    public ConstructorUtils() {
    }
}
