// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

public interface RSetMultimap<K, V> extends RMultimap<K, V>
{
    RSet<V> get(final K p0);
    
    Set<V> getAll(final K p0);
    
    Set<V> removeAll(final Object p0);
    
    Set<V> replaceValues(final K p0, final Iterable<? extends V> p1);
    
    Set<Map.Entry<K, V>> entries();
    
    int addListener(final ObjectListener p0);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}
