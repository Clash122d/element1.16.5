// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Field;

public class ReflectionUtils
{
    protected ReflectionUtils() {
        throw new UnsupportedOperationException();
    }
    
    public static final Field getField(final String fieldName, final Class<?> clazz, final boolean ignoreCase) throws SecurityException, NoSuchFieldException {
        if (ignoreCase) {
            Field[] declaredFields;
            for (int length = (declaredFields = clazz.getDeclaredFields()).length, i = 0; i < length; ++i) {
                final Field f = declaredFields[i];
                if (f.getName().equalsIgnoreCase(fieldName)) {
                    return f;
                }
            }
            throw new NoSuchFieldException(fieldName);
        }
        return clazz.getDeclaredField(fieldName);
    }
    
    public static final <T> T safelyInstantiate(final Class<T> clazz) throws InstantiationException, IllegalAccessException, InvocationTargetException {
        return safelyInstantiate(clazz, null);
    }
    
    public static final <T> T safelyInstantiate(final Class<T> clazz, final Object instantiator) throws InstantiationException, IllegalAccessException, InvocationTargetException {
        boolean needsInstance = false;
        Constructor<T> ctor;
        try {
            ctor = clazz.getDeclaredConstructor((Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            try {
                if (instantiator == null) {
                    throw new NoSuchMethodException();
                }
                ctor = clazz.getDeclaredConstructor(instantiator.getClass());
                needsInstance = true;
            }
            catch (final NoSuchMethodException e2) {
                throw new InstantiationException("Couldn't instantiate " + clazz + "!");
            }
        }
        try {
            ctor.setAccessible(true);
            if (!needsInstance) {
                return ctor.newInstance(new Object[0]);
            }
            return ctor.newInstance(instantiator);
        }
        finally {
            ctor.setAccessible(false);
        }
    }
}
