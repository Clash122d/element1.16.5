// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveArgs;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RDequeReactive<V> extends RQueueReactive<V>
{
    Mono<Integer> addFirstIfExists(final V... p0);
    
    Mono<Integer> addLastIfExists(final V... p0);
    
    Mono<Integer> addFirst(final V... p0);
    
    Mono<Integer> addLast(final V... p0);
    
    Flux<V> descendingIterator();
    
    Mono<Boolean> removeLastOccurrence(final Object p0);
    
    Mono<V> removeLast();
    
    Mono<V> removeFirst();
    
    Mono<Boolean> removeFirstOccurrence(final Object p0);
    
    Mono<Void> push(final V p0);
    
    Mono<V> pop();
    
    Mono<V> pollLast();
    
    Mono<V> pollFirst();
    
    Flux<V> pollLast(final int p0);
    
    Flux<V> pollFirst(final int p0);
    
    Mono<V> peekLast();
    
    Mono<V> peekFirst();
    
    Mono<Boolean> offerLast(final V p0);
    
    Mono<V> getLast();
    
    Mono<Void> addLast(final V p0);
    
    Mono<Void> addFirst(final V p0);
    
    Mono<Boolean> offerFirst(final V p0);
    
    Mono<V> move(final DequeMoveArgs p0);
}
