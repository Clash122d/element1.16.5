// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.Map;

public class MapEntry<K, V> implements Map.Entry<K, V>
{
    private K key;
    private V value;
    
    public static <T, R> MapEntry<T, R> of(final T key, final R value) {
        return new MapEntry<T, R>(key, value);
    }
    
    public static <T, R> MapEntry<T, R> ofUnmodifiable(final T key, final R value) {
        return new MapEntry<T, R>(key, value) {
            @Override
            public final R setValue(final R value) {
                throw new UnsupportedOperationException("The key can't be modified");
            }
            
            @Override
            public final T setKey(final T key) {
                throw new UnsupportedOperationException("The value can't be modified");
            }
        };
    }
    
    public MapEntry(final K key, final V value) {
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
        return this.value = value;
    }
    
    public K setKey(final K key) {
        return this.key = key;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        final Map.Entry entry = (Map.Entry)obj;
        if (this.key == null) {
            if (entry.getKey() != null) {
                return false;
            }
        }
        else if (!this.key.equals(entry.getKey())) {
            return false;
        }
        if ((this.value != null) ? this.value.equals(entry.getValue()) : (entry.getValue() == null)) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return ((this.key == null) ? 0 : this.key.hashCode()) ^ ((this.value == null) ? 0 : this.value.hashCode());
    }
}
