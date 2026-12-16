// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.Collection;
import java.util.Set;

public interface RSetReactive<V> extends RCollectionReactive<V>, RSortableReactive<Set<V>>
{
    Mono<Integer> addAllCounted(final Collection<? extends V> p0);
    
    Mono<Integer> removeAllCounted(final Collection<? extends V> p0);
    
    RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final V p0);
    
    RSemaphoreReactive getSemaphore(final V p0);
    
    RLockReactive getFairLock(final V p0);
    
    RReadWriteLockReactive getReadWriteLock(final V p0);
    
    RLockReactive getLock(final V p0);
    
    Flux<V> iterator(final int p0);
    
    Flux<V> iterator(final String p0, final int p1);
    
    Flux<V> iterator(final String p0);
    
    Mono<Set<V>> removeRandom(final int p0);
    
    Mono<V> removeRandom();
    
    Mono<V> random();
    
    Mono<Set<V>> random(final int p0);
    
    Mono<Boolean> move(final String p0, final V p1);
    
    Mono<Set<V>> readAll();
    
    Mono<Integer> union(final String... p0);
    
    Mono<Set<V>> readUnion(final String... p0);
    
    Mono<Integer> diff(final String... p0);
    
    Mono<Set<V>> readDiff(final String... p0);
    
    Mono<Integer> intersection(final String... p0);
    
    Mono<Integer> countIntersection(final String... p0);
    
    Mono<Integer> countIntersection(final int p0, final String... p1);
    
    Mono<Set<V>> readIntersection(final String... p0);
    
    Mono<Boolean> tryAdd(final V... p0);
    
    Mono<List<V>> containsEach(final Collection<V> p0);
    
    Mono<Integer> addListener(final ObjectListener p0);
}
