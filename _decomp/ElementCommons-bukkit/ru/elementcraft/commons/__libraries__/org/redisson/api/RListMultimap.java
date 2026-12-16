// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.List;

public interface RListMultimap<K, V> extends RMultimap<K, V>
{
    RList<V> get(final K p0);
    
    List<V> getAll(final K p0);
    
    List<V> removeAll(final Object p0);
    
    List<V> replaceValues(final K p0, final Iterable<? extends V> p1);
    
    int addListener(final ObjectListener p0);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}
