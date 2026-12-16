// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection;

import java.lang.reflect.Method;

public interface ReflectMethod<T> extends ReflectElement
{
    default <T> ReflectMethod<T> lookup(final ClassToken<T> expectedReturnClassToken, final Class<?> declaringClass, final String name, final Class<?>... parameterTypes) {
        return lookup(expectedReturnClassToken.asClass(), declaringClass, name, parameterTypes);
    }
    
    default <T> ReflectMethod<T> lookup(final Class<T> expectedReturnClass, final Class<?> declaringClass, final String name, final Class<?>... parameterTypes) {
        Method method;
        try {
            method = declaringClass.getDeclaredMethod(name, parameterTypes);
            method.setAccessible(true);
        }
        catch (final Throwable t) {
            return new InvalidReflectMethod<T>(declaringClass, name, t);
        }
        return new ValidReflectMethod<T>(expectedReturnClass, method);
    }
    
    T invoke(final Object p0, final Object... p1) throws ReflectiveOperationException;
    
    T invokeStatic(final Object... p0) throws ReflectiveOperationException;
}
