// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RListMultimapRx<K, V> extends RMultimapRx<K, V>
{
    RListRx<V> get(final K p0);
    
    Single<List<V>> getAll(final K p0);
    
    Single<List<V>> removeAll(final Object p0);
    
    Single<List<V>> replaceValues(final K p0, final Iterable<? extends V> p1);
    
    Single<Integer> addListener(final ObjectListener p0);
}
