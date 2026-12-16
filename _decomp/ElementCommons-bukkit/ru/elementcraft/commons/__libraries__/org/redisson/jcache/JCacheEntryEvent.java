// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache;

import ru.elementcraft.commons.__libraries__.javax.cache.event.EventType;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEvent;

public class JCacheEntryEvent<K, V> extends CacheEntryEvent<K, V>
{
    private static final long serialVersionUID = -4601376694286796662L;
    private final Object key;
    private final Object value;
    private final Object oldValue;
    
    public JCacheEntryEvent(final Cache<K, V> source, final EventType eventType, final Object key, final Object value) {
        super(source, eventType);
        this.key = key;
        this.value = value;
        this.oldValue = null;
    }
    
    public JCacheEntryEvent(final Cache<K, V> source, final EventType eventType, final Object key, final Object value, final Object oldValue) {
        super(source, eventType);
        this.key = key;
        this.value = value;
        this.oldValue = oldValue;
    }
    
    @Override
    public K getKey() {
        return (K)this.key;
    }
    
    @Override
    public V getValue() {
        return (V)this.value;
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) {
        if (clazz.isAssignableFrom(this.getClass())) {
            return clazz.cast(this);
        }
        return null;
    }
    
    @Override
    public V getOldValue() {
        return (V)this.oldValue;
    }
    
    @Override
    public boolean isOldValueAvailable() {
        return this.oldValue != null;
    }
}
