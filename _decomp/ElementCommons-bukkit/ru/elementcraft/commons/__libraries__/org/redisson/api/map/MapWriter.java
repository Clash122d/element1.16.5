// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map;

import java.util.Collection;
import java.util.Map;

public interface MapWriter<K, V>
{
    void write(final Map<K, V> p0);
    
    void delete(final Collection<K> p0);
}
