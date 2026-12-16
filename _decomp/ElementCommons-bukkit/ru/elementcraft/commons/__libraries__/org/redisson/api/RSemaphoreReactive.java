// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RSemaphoreReactive extends RExpirableReactive
{
    Mono<Boolean> tryAcquire();
    
    Mono<Boolean> tryAcquire(final int p0);
    
    Mono<Void> acquire();
    
    Mono<Void> acquire(final int p0);
    
    Mono<Void> release();
    
    Mono<Void> release(final int p0);
    
    Mono<Boolean> trySetPermits(final int p0);
    
    Mono<Boolean> trySetPermits(final int p0, final Duration p1);
    
    @Deprecated
    Mono<Boolean> tryAcquire(final long p0, final TimeUnit p1);
    
    Mono<Boolean> tryAcquire(final Duration p0);
    
    @Deprecated
    Mono<Boolean> tryAcquire(final int p0, final long p1, final TimeUnit p2);
    
    Mono<Boolean> tryAcquire(final int p0, final Duration p1);
    
    Mono<Void> addPermits(final int p0);
    
    Mono<Integer> availablePermits();
    
    Mono<Integer> drainPermits();
}
