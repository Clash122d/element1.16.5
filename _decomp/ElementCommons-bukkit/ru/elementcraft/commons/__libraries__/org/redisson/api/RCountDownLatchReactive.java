// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RCountDownLatchReactive extends RObjectRx
{
    Mono<Void> await();
    
    Mono<Boolean> await(final long p0, final TimeUnit p1);
    
    Mono<Void> countDown();
    
    Mono<Long> getCount();
    
    Mono<Boolean> trySetCount(final long p0);
}
