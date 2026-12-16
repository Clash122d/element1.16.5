// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RPermitExpirableSemaphoreReactive extends RExpirableReactive
{
    Mono<String> acquire();
    
    Mono<List<String>> acquire(final int p0);
    
    Mono<String> acquire(final long p0, final TimeUnit p1);
    
    Mono<List<String>> acquire(final int p0, final long p1, final TimeUnit p2);
    
    Mono<String> tryAcquire();
    
    Mono<List<String>> tryAcquire(final int p0);
    
    Mono<String> tryAcquire(final long p0, final TimeUnit p1);
    
    Mono<String> tryAcquire(final long p0, final long p1, final TimeUnit p2);
    
    Mono<List<String>> tryAcquire(final int p0, final long p1, final long p2, final TimeUnit p3);
    
    Mono<Boolean> tryRelease(final String p0);
    
    Mono<Integer> tryRelease(final List<String> p0);
    
    Mono<Void> release(final String p0);
    
    Mono<Void> release(final List<String> p0);
    
    Mono<Integer> availablePermits();
    
    Mono<Integer> getPermits();
    
    Mono<Integer> acquiredPermits();
    
    Mono<Boolean> trySetPermits(final int p0);
    
    Mono<Void> setPermits(final int p0);
    
    Mono<Void> addPermits(final int p0);
    
    Mono<Boolean> updateLeaseTime(final String p0, final long p1, final TimeUnit p2);
    
    Mono<Long> getLeaseTime(final String p0);
}
