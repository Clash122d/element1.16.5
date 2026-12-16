// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RFencedLockReactive extends RLockReactive
{
    Mono<Long> getToken();
    
    Mono<Long> lockAndGetToken();
    
    Mono<Long> lockAndGetToken(final long p0, final TimeUnit p1);
    
    Mono<Long> tryLockAndGetToken();
    
    Mono<Long> tryLockAndGetToken(final long p0, final TimeUnit p1);
    
    Mono<Long> tryLockAndGetToken(final long p0, final long p1, final TimeUnit p2);
}
