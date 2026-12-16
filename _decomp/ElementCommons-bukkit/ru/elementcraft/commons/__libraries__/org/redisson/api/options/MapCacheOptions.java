// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

public interface MapCacheOptions<K, V> extends ExMapOptions<MapCacheOptions<K, V>, K, V>
{
    default <K, V> MapCacheOptions<K, V> name(final String name) {
        return new MapCacheParams<K, V>(name);
    }
    
    MapCacheOptions<K, V> removeEmptyEvictionTask();
}
