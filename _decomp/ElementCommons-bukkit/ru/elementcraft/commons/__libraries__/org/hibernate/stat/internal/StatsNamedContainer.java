// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import java.util.function.Function;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.BoundedConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class StatsNamedContainer<V>
{
    private final ConcurrentMap<String, Object> map;
    private static final Object NULL_TOKEN;
    
    public StatsNamedContainer(final int capacity, final int concurrencyLevel) {
        this.map = new BoundedConcurrentHashMap<String, Object>(capacity, concurrencyLevel, BoundedConcurrentHashMap.Eviction.LRU);
    }
    
    public StatsNamedContainer() {
        this.map = new ConcurrentHashMap<String, Object>();
    }
    
    public void clear() {
        this.map.clear();
    }
    
    public String[] keysAsArray() {
        return this.map.keySet().toArray(new String[0]);
    }
    
    public V getOrCompute(final String key, final Function<String, V> function) {
        final Object v1 = this.map.get(key);
        if (v1 != null) {
            if (v1 == StatsNamedContainer.NULL_TOKEN) {
                return null;
            }
            return (V)v1;
        }
        else {
            final V v2 = function.apply(key);
            if (v2 == null) {
                this.map.put(key, StatsNamedContainer.NULL_TOKEN);
                return null;
            }
            final Object v3 = this.map.putIfAbsent(key, v2);
            if (v3 == null) {
                return v2;
            }
            return (V)v3;
        }
    }
    
    public V get(final String key) {
        final Object o = this.map.get(key);
        if (o == StatsNamedContainer.NULL_TOKEN) {
            return null;
        }
        return (V)o;
    }
    
    static {
        NULL_TOKEN = new Object();
    }
}
