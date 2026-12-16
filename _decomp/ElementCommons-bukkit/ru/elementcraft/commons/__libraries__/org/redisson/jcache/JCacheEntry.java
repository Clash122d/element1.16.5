// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache;

import ru.elementcraft.commons.__libraries__.javax.cache.Cache;

public class JCacheEntry<K, V> implements Cache.Entry<K, V>
{
    private final K key;
    private final V value;
    
    public JCacheEntry(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
    
    @Override
    public K getKey() {
        return this.key;
    }
    
    @Override
    public V getValue() {
        return this.value;
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) {
        if (clazz.isAssignableFrom(this.getClass())) {
            return clazz.cast(this);
        }
        return null;
    }
}
