// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.time.Duration;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.TimeUnit;

public interface RSetCacheReactive<V> extends RCollectionReactive<V>, RDestroyable
{
    RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final V p0);
    
    RSemaphoreReactive getSemaphore(final V p0);
    
    RLockReactive getFairLock(final V p0);
    
    RReadWriteLockReactive getReadWriteLock(final V p0);
    
    RLockReactive getLock(final V p0);
    
    Mono<Boolean> add(final V p0, final long p1, final TimeUnit p2);
    
    Mono<Integer> size();
    
    Mono<Set<V>> readAll();
    
    Mono<Boolean> tryAdd(final V... p0);
    
    @Deprecated
    Mono<Boolean> tryAdd(final long p0, final TimeUnit p1, final V... p2);
    
    Mono<Boolean> addIfAbsent(final Duration p0, final V p1);
    
    Mono<Boolean> addIfAbsent(final Map<V, Duration> p0);
    
    Mono<Boolean> addIfExists(final Duration p0, final V p1);
    
    Mono<Boolean> addIfLess(final Duration p0, final V p1);
    
    Mono<Boolean> addIfGreater(final Duration p0, final V p1);
    
    Mono<Integer> addAll(final Map<V, Duration> p0);
    
    Mono<Integer> addAllIfAbsent(final Map<V, Duration> p0);
    
    Mono<Integer> addAllIfExist(final Map<V, Duration> p0);
    
    Mono<Integer> addAllIfGreater(final Map<V, Duration> p0);
    
    Mono<Integer> addAllIfLess(final Map<V, Duration> p0);
    
    Mono<Integer> addListener(final ObjectListener p0);
}
