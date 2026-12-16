// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RLockReactive extends RObservableReactive
{
    String getName();
    
    Mono<Boolean> forceUnlock();
    
    Mono<Void> unlock();
    
    Mono<Void> unlock(final long p0);
    
    Mono<Boolean> tryLock();
    
    Mono<Void> lock();
    
    Mono<Void> lock(final long p0);
    
    Mono<Void> lock(final long p0, final TimeUnit p1);
    
    Mono<Void> lock(final long p0, final TimeUnit p1, final long p2);
    
    Mono<Boolean> tryLock(final long p0);
    
    Mono<Boolean> tryLock(final long p0, final TimeUnit p1);
    
    Mono<Boolean> tryLock(final long p0, final long p1, final TimeUnit p2);
    
    Mono<Boolean> tryLock(final long p0, final long p1, final TimeUnit p2, final long p3);
    
    Mono<Integer> getHoldCount();
    
    Mono<Boolean> isLocked();
    
    Mono<Boolean> isHeldByThread(final long p0);
    
    Mono<Long> remainTimeToLive();
}
