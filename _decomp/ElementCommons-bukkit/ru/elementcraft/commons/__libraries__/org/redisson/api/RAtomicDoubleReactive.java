// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RAtomicDoubleReactive extends RExpirableReactive
{
    Mono<Boolean> compareAndSet(final double p0, final double p1);
    
    Mono<Double> addAndGet(final double p0);
    
    Mono<Double> decrementAndGet();
    
    Mono<Double> get();
    
    Mono<Double> getAndDelete();
    
    Mono<Double> getAndAdd(final double p0);
    
    Mono<Double> getAndSet(final double p0);
    
    Mono<Double> incrementAndGet();
    
    Mono<Double> getAndIncrement();
    
    Mono<Double> getAndDecrement();
    
    Mono<Void> set(final double p0);
    
    Mono<Boolean> setIfLess(final double p0, final double p1);
    
    Mono<Boolean> setIfGreater(final double p0, final double p1);
}
