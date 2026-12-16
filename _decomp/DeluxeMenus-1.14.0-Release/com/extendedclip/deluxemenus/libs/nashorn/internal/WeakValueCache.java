// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal;

import java.lang.ref.WeakReference;
import java.util.function.Function;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;

public final class WeakValueCache<K, V>
{
    private final HashMap<K, KeyValueReference<K, V>> map;
    private final ReferenceQueue<V> refQueue;
    
    public WeakValueCache() {
        this.map = new HashMap<K, KeyValueReference<K, V>>();
        this.refQueue = new ReferenceQueue<V>();
    }
    
    public V get(final K key) {
        while (true) {
            final KeyValueReference<?, ?> ref = (KeyValueReference)this.refQueue.poll();
            if (ref == null) {
                break;
            }
            this.map.remove(ref.key, ref);
        }
        final KeyValueReference<K, V> ref2 = this.map.get(key);
        if (ref2 != null) {
            return (V)ref2.get();
        }
        return null;
    }
    
    public V getOrCreate(final K key, final Function<? super K, ? extends V> creator) {
        V value = this.get(key);
        if (value == null) {
            value = (V)creator.apply(key);
            this.map.put(key, new KeyValueReference<K, V>(key, value));
        }
        return value;
    }
    
    private static class KeyValueReference<K, V> extends WeakReference<V>
    {
        final K key;
        
        KeyValueReference(final K key, final V value) {
            super(value);
            this.key = key;
        }
    }
}
