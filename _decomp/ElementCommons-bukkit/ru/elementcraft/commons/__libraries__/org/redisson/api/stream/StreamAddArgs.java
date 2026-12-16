// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import java.util.HashMap;
import java.util.Map;
import java.util.Collections;

public interface StreamAddArgs<K, V>
{
    StreamAddArgs<K, V> noMakeStream();
    
    StreamTrimStrategyArgs<StreamAddArgs<K, V>> trim();
    
    StreamTrimStrategyArgs<StreamAddArgs<K, V>> trimNonStrict();
    
    default <K, V> StreamAddArgs<K, V> entry(final K k1, final V v1) {
        return entries((Map<K, V>)Collections.singletonMap((K)k1, (V)v1));
    }
    
    default <K, V> StreamAddArgs<K, V> entries(final K k1, final V v1, final K k2, final V v2) {
        final Map<K, V> map = new HashMap<K, V>();
        map.put(k1, v1);
        map.put(k2, v2);
        return entries(map);
    }
    
    default <K, V> StreamAddArgs<K, V> entries(final K k1, final V v1, final K k2, final V v2, final K k3, final V v3) {
        final Map<K, V> map = new HashMap<K, V>();
        map.put(k1, v1);
        map.put(k2, v2);
        map.put(k3, v3);
        return entries(map);
    }
    
    default <K, V> StreamAddArgs<K, V> entries(final K k1, final V v1, final K k2, final V v2, final K k3, final V v3, final K k4, final V v4) {
        final Map<K, V> map = new HashMap<K, V>();
        map.put(k1, v1);
        map.put(k2, v2);
        map.put(k3, v3);
        map.put(k4, v4);
        return entries(map);
    }
    
    default <K, V> StreamAddArgs<K, V> entries(final K k1, final V v1, final K k2, final V v2, final K k3, final V v3, final K k4, final V v4, final K k5, final V v5) {
        final Map<K, V> map = new HashMap<K, V>();
        map.put(k1, v1);
        map.put(k2, v2);
        map.put(k3, v3);
        map.put(k4, v4);
        map.put(k5, v5);
        return entries(map);
    }
    
    default <K, V> StreamAddArgs<K, V> entries(final Map<K, V> entries) {
        return new StreamAddParams<K, V>(entries);
    }
}
