// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.sun;

import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.lang.reflect.Constructor;

class SunReflectionFactoryHelper
{
    public static <T> Constructor<T> newConstructorForSerialization(final Class<T> type, final Constructor<?> constructor) {
        final Class<?> reflectionFactoryClass = getReflectionFactoryClass();
        final Object reflectionFactory = createReflectionFactory(reflectionFactoryClass);
        final Method newConstructorForSerializationMethod = getNewConstructorForSerializationMethod(reflectionFactoryClass);
        try {
            return (Constructor)newConstructorForSerializationMethod.invoke(reflectionFactory, type, constructor);
        }
        catch (final IllegalArgumentException | IllegalAccessException | InvocationTargetException e) {
            throw new ObjenesisException(e);
        }
    }
    
    private static Class<?> getReflectionFactoryClass() {
        try {
            return Class.forName("sun.reflect.ReflectionFactory");
        }
        catch (final ClassNotFoundException e) {
            throw new ObjenesisException(e);
        }
    }
    
    private static Object createReflectionFactory(final Class<?> reflectionFactoryClass) {
        try {
            final Method method = reflectionFactoryClass.getDeclaredMethod("getReflectionFactory", (Class<?>[])new Class[0]);
            return method.invoke(null, new Object[0]);
        }
        catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException | IllegalArgumentException e) {
            throw new ObjenesisException(e);
        }
    }
    
    private static Method getNewConstructorForSerializationMethod(final Class<?> reflectionFactoryClass) {
        try {
            return reflectionFactoryClass.getDeclaredMethod("newConstructorForSerialization", Class.class, Constructor.class);
        }
        catch (final NoSuchMethodException e) {
            throw new ObjenesisException(e);
        }
    }
}
