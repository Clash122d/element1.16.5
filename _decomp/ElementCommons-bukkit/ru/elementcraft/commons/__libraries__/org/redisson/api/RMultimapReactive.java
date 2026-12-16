// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RMultimapReactive<K, V> extends RExpirableReactive
{
    Mono<Integer> size();
    
    Mono<Boolean> containsKey(final Object p0);
    
    Mono<Boolean> containsValue(final Object p0);
    
    Mono<Boolean> containsEntry(final Object p0, final Object p1);
    
    Mono<Boolean> put(final K p0, final V p1);
    
    Mono<Boolean> remove(final Object p0, final Object p1);
    
    Mono<Boolean> putAll(final K p0, final Iterable<? extends V> p1);
    
    Mono<Integer> keySize();
    
    Mono<Void> fastReplaceValues(final K p0, final Iterable<? extends V> p1);
    
    Mono<Long> fastRemove(final K... p0);
    
    Mono<Long> fastRemoveValue(final V... p0);
    
    Mono<Set<K>> readAllKeySet();
}
