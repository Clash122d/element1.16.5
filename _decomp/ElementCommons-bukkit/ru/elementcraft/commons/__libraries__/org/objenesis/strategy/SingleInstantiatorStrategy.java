// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.strategy;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;
import java.lang.reflect.Constructor;

public class SingleInstantiatorStrategy implements InstantiatorStrategy
{
    private final Constructor<?> constructor;
    
    public <T extends ObjectInstantiator<?>> SingleInstantiatorStrategy(final Class<T> instantiator) {
        try {
            this.constructor = instantiator.getConstructor(Class.class);
        }
        catch (final NoSuchMethodException e) {
            throw new ObjenesisException(e);
        }
    }
    
    @Override
    public <T> ObjectInstantiator<T> newInstantiatorOf(final Class<T> type) {
        try {
            return (ObjectInstantiator<T>)this.constructor.newInstance(type);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new ObjenesisException(e);
        }
    }
}
