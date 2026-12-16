// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Map;

public class RedissonMapEntry<K, V> implements Map.Entry<K, V>
{
    private final K key;
    private final V value;
    
    public RedissonMapEntry(final K key, final V value) {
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
    public V setValue(final V value) {
        throw new UnsupportedOperationException();
    }
}
