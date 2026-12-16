// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RSetMultimapRx<K, V> extends RMultimapRx<K, V>
{
    RSetRx<V> get(final K p0);
    
    Single<Set<V>> getAll(final K p0);
    
    Single<Set<V>> removeAll(final Object p0);
    
    Single<Set<V>> replaceValues(final K p0, final Iterable<? extends V> p1);
    
    Single<Integer> addListener(final ObjectListener p0);
}
