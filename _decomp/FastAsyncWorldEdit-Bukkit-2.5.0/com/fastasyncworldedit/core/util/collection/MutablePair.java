// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import java.util.Map;

public class MutablePair<K, V> implements Map.Entry<K, V>
{
    private K key;
    private V value;
    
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
        return this.value = value;
    }
    
    public void setKey(final K key) {
        this.key = key;
    }
}
