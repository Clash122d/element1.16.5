// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map;

public interface MapLoader<K, V>
{
    V load(final K p0);
    
    Iterable<K> loadAllKeys();
}
