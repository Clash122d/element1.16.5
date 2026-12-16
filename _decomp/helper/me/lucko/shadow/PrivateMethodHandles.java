// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.lang.reflect.InvocationTargetException;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;

final class PrivateMethodHandles
{
    private static final Constructor<MethodHandles.Lookup> LOOKUP_CONSTRUCTOR;
    
    public static MethodHandles.Lookup forClass(final Class<?> targetClass) {
        try {
            return PrivateMethodHandles.LOOKUP_CONSTRUCTOR.newInstance(targetClass, 15);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        try {
            (LOOKUP_CONSTRUCTOR = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE)).setAccessible(true);
        }
        catch (final NoSuchMethodException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
