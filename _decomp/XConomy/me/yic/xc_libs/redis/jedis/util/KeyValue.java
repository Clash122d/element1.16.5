// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.util;

import java.util.AbstractMap;

public class KeyValue<K, V> extends AbstractMap.SimpleImmutableEntry<K, V>
{
    public KeyValue(final K key, final V value) {
        super(key, value);
    }
    
    public static <K, V> KeyValue<K, V> of(final K key, final V value) {
        return new KeyValue<K, V>(key, value);
    }
}
