// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RSetMultimapReactive<K, V> extends RMultimapReactive<K, V>
{
    RSetReactive<V> get(final K p0);
    
    Mono<Set<V>> getAll(final K p0);
    
    Mono<Set<V>> removeAll(final Object p0);
    
    Mono<Set<V>> replaceValues(final K p0, final Iterable<? extends V> p1);
    
    Mono<Integer> addListener(final ObjectListener p0);
}
