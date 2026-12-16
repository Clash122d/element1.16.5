// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.util;

import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;

public final class ClassUtils
{
    private ClassUtils() {
    }
    
    public static String classNameToInternalClassName(final String className) {
        return className.replace('.', '/');
    }
    
    public static String classNameToResource(final String className) {
        return classNameToInternalClassName(className) + ".class";
    }
    
    public static <T> Class<T> getExistingClass(final ClassLoader classLoader, final String className) {
        try {
            return (Class<T>)Class.forName(className, true, classLoader);
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    public static <T> T newInstance(final Class<T> clazz) {
        try {
            return clazz.newInstance();
        }
        catch (final InstantiationException | IllegalAccessException e) {
            throw new ObjenesisException(e);
        }
    }
}
