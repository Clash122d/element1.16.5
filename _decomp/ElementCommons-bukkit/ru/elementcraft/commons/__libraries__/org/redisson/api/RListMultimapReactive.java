// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RListMultimapReactive<K, V> extends RMultimapReactive<K, V>
{
    RListReactive<V> get(final K p0);
    
    Mono<List<V>> getAll(final K p0);
    
    Mono<List<V>> removeAll(final Object p0);
    
    Mono<List<V>> replaceValues(final K p0, final Iterable<? extends V> p1);
    
    Mono<Integer> addListener(final ObjectListener p0);
}
