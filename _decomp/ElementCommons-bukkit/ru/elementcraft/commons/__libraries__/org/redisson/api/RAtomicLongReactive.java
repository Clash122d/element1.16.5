// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RAtomicLongReactive extends RExpirableReactive
{
    Mono<Boolean> compareAndSet(final long p0, final long p1);
    
    Mono<Long> addAndGet(final long p0);
    
    Mono<Long> decrementAndGet();
    
    Mono<Long> get();
    
    Mono<Long> getAndDelete();
    
    Mono<Long> getAndAdd(final long p0);
    
    Mono<Long> getAndSet(final long p0);
    
    Mono<Long> incrementAndGet();
    
    Mono<Long> getAndIncrement();
    
    Mono<Long> getAndDecrement();
    
    Mono<Void> set(final long p0);
    
    Mono<Boolean> setIfLess(final long p0, final long p1);
    
    Mono<Boolean> setIfGreater(final long p0, final long p1);
}
