// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

public interface MapOptions<K, V> extends ExMapOptions<MapOptions<K, V>, K, V>
{
    default <K, V> MapOptions<K, V> name(final String name) {
        return new MapParams<K, V>(name);
    }
}
