// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.List;

public interface RListReactive<V> extends RCollectionReactive<V>, RSortableReactive<List<V>>
{
    Mono<List<V>> get(final int... p0);
    
    Mono<Integer> addAfter(final V p0, final V p1);
    
    Mono<Integer> addBefore(final V p0, final V p1);
    
    Flux<V> descendingIterator();
    
    Flux<V> descendingIterator(final int p0);
    
    Flux<V> iterator(final int p0);
    
    Mono<Integer> lastIndexOf(final Object p0);
    
    Mono<Integer> indexOf(final Object p0);
    
    Mono<Void> add(final int p0, final V p1);
    
    Mono<Boolean> addAll(final int p0, final Collection<? extends V> p1);
    
    Mono<Void> fastSet(final int p0, final V p1);
    
    Mono<V> set(final int p0, final V p1);
    
    Mono<V> get(final int p0);
    
    Mono<V> remove(final int p0);
    
    Mono<List<V>> readAll();
    
    Mono<Void> trim(final int p0, final int p1);
    
    Mono<Void> fastRemove(final int p0);
    
    Mono<List<V>> range(final int p0);
    
    Mono<List<V>> range(final int p0, final int p1);
    
    Mono<Integer> addListener(final ObjectListener p0);
}
