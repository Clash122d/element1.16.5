// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

import java.util.HashMap;
import java.util.Map;

public class InstanceCache<T>
{
    private final Map<Class<? extends T>, T> instances;
    
    public InstanceCache() {
        this.instances = new HashMap<Class<? extends T>, T>();
    }
    
    public void cacheInstance(final T instance) {
        this.instances.put((Class<? extends T>)instance.getClass(), instance);
    }
    
    public <U extends T> U getInstance(final Class<U> clazz) {
        return this.getInstance(clazz, null);
    }
    
    public <U extends T> U getInstance(final Class<U> clazz, final Object instantiator) {
        U u = null;
        try {
            u = (U)this.instances.get(clazz);
        }
        catch (final Exception ex) {}
        if (u == null) {
            try {
                u = ReflectionUtils.safelyInstantiate(clazz, instantiator);
            }
            catch (final Exception ex2) {}
        }
        return u;
    }
}
