// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.utils;

import java.lang.reflect.Modifier;
import net.skinsrestorer.shadow.javax.annotation.Nullable;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;

public final class InjectorUtils
{
    private InjectorUtils() {
    }
    
    public static void checkNotNull(final Object o) {
        checkNotNull(o, "Object may not be null");
    }
    
    public static void checkNotNull(final Object o, final String errorMessage) {
        if (o == null) {
            throw new InjectorException(errorMessage);
        }
    }
    
    @SafeVarargs
    public static <T> void checkNoNullValues(final T... arr) {
        checkNotNull(arr);
        for (final Object o : arr) {
            checkNotNull(o);
        }
    }
    
    public static boolean containsNullValue(final Object... arr) {
        for (final Object o : arr) {
            if (o == null) {
                return true;
            }
        }
        return false;
    }
    
    public static void checkArgument(final boolean expression, final String errorMessage) {
        if (!expression) {
            throw new InjectorException(errorMessage);
        }
    }
    
    public static void rethrowException(final Exception e) throws InjectorException {
        throw (e instanceof InjectorException) ? e : new InjectorException("An error occurred (see cause)", e);
    }
    
    @Nullable
    public static <T> T firstNotNull(final T obj1, final T obj2) {
        return (obj1 == null) ? obj2 : obj1;
    }
    
    public static boolean canInstantiate(final Class<?> clazz) {
        return !clazz.isEnum() && !clazz.isInterface() && !clazz.isArray() && !Modifier.isAbstract(clazz.getModifiers());
    }
}
