// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis;

import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.objenesis.strategy.InstantiatorStrategy;

public class ObjenesisBase implements Objenesis
{
    protected final InstantiatorStrategy strategy;
    protected ConcurrentHashMap<String, ObjectInstantiator<?>> cache;
    
    public ObjenesisBase(final InstantiatorStrategy strategy) {
        this(strategy, true);
    }
    
    public ObjenesisBase(final InstantiatorStrategy strategy, final boolean useCache) {
        if (strategy == null) {
            throw new IllegalArgumentException("A strategy can't be null");
        }
        this.strategy = strategy;
        this.cache = (useCache ? new ConcurrentHashMap<String, ObjectInstantiator<?>>() : null);
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + " using " + this.strategy.getClass().getName() + ((this.cache == null) ? " without" : " with") + " caching";
    }
    
    @Override
    public <T> T newInstance(final Class<T> clazz) {
        return this.getInstantiatorOf(clazz).newInstance();
    }
    
    @Override
    public <T> ObjectInstantiator<T> getInstantiatorOf(final Class<T> clazz) {
        if (clazz.isPrimitive()) {
            throw new IllegalArgumentException("Primitive types can't be instantiated in Java");
        }
        if (this.cache == null) {
            return this.strategy.newInstantiatorOf(clazz);
        }
        ObjectInstantiator<?> instantiator = this.cache.get(clazz.getName());
        if (instantiator == null) {
            final ObjectInstantiator<?> newInstantiator = this.strategy.newInstantiatorOf((Class<?>)clazz);
            instantiator = this.cache.putIfAbsent(clazz.getName(), newInstantiator);
            if (instantiator == null) {
                instantiator = newInstantiator;
            }
        }
        return (ObjectInstantiator<T>)instantiator;
    }
}
