// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.function;

import lombok.Generated;

public class Pair<K, V>
{
    private K key;
    private V value;
    
    public Pair(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
    
    @Generated
    public K getKey() {
        return this.key;
    }
    
    @Generated
    public void setKey(final K key) {
        this.key = key;
    }
    
    @Generated
    public V getValue() {
        return this.value;
    }
    
    @Generated
    public void setValue(final V value) {
        this.value = value;
    }
}
