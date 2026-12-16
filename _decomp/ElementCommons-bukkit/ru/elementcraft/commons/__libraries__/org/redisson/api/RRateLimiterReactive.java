// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RRateLimiterReactive extends RExpirableReactive
{
    @Deprecated
    Mono<Boolean> trySetRate(final RateType p0, final long p1, final long p2, final RateIntervalUnit p3);
    
    Mono<Boolean> trySetRate(final RateType p0, final long p1, final Duration p2);
    
    Mono<Boolean> trySetRate(final RateType p0, final long p1, final Duration p2, final Duration p3);
    
    @Deprecated
    Mono<Void> setRate(final RateType p0, final long p1, final long p2, final RateIntervalUnit p3);
    
    Mono<Void> setRate(final RateType p0, final long p1, final Duration p2);
    
    Mono<Void> setRate(final RateType p0, final long p1, final Duration p2, final Duration p3);
    
    Mono<Boolean> tryAcquire();
    
    Mono<Boolean> tryAcquire(final long p0);
    
    Mono<Void> acquire();
    
    Mono<Void> acquire(final long p0);
    
    @Deprecated
    Mono<Boolean> tryAcquire(final long p0, final TimeUnit p1);
    
    Mono<Boolean> tryAcquire(final Duration p0);
    
    @Deprecated
    Mono<Boolean> tryAcquire(final long p0, final long p1, final TimeUnit p2);
    
    Mono<Boolean> tryAcquire(final long p0, final Duration p1);
    
    Mono<Long> availablePermits();
}
