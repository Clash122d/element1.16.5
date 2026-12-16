// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.basic;

import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

public abstract class DelegatingToExoticInstantiator<T> implements ObjectInstantiator<T>
{
    private final ObjectInstantiator<T> wrapped;
    
    protected DelegatingToExoticInstantiator(final String className, final Class<T> type) {
        final Class<ObjectInstantiator<T>> clazz = this.instantiatorClass(className);
        final Constructor<ObjectInstantiator<T>> constructor = this.instantiatorConstructor(className, clazz);
        this.wrapped = this.instantiator(className, type, constructor);
    }
    
    private ObjectInstantiator<T> instantiator(final String className, final Class<T> type, final Constructor<ObjectInstantiator<T>> constructor) {
        try {
            return constructor.newInstance(type);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException("Failed to call constructor of " + className, e);
        }
    }
    
    private Class<ObjectInstantiator<T>> instantiatorClass(final String className) {
        try {
            final Class<ObjectInstantiator<T>> clazz = (Class<ObjectInstantiator<T>>)Class.forName(className);
            return clazz;
        }
        catch (final ClassNotFoundException e) {
            throw new ObjenesisException(this.getClass().getSimpleName() + " now requires objenesis-exotic to be in the classpath", e);
        }
    }
    
    private Constructor<ObjectInstantiator<T>> instantiatorConstructor(final String className, final Class<ObjectInstantiator<T>> clazz) {
        try {
            return clazz.getConstructor(Class.class);
        }
        catch (final NoSuchMethodException e) {
            throw new ObjenesisException("Try to find constructor taking a Class<T> in parameter on " + className + " but can't find it", e);
        }
    }
    
    @Override
    public T newInstance() {
        return this.wrapped.newInstance();
    }
}
