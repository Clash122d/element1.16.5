// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RBloomFilterReactive<T> extends RExpirableReactive
{
    Mono<Boolean> add(final T p0);
    
    Mono<Long> add(final Collection<T> p0);
    
    Mono<Boolean> contains(final T p0);
    
    Mono<Long> contains(final Collection<T> p0);
    
    Mono<Boolean> tryInit(final long p0, final double p1);
    
    Mono<Long> getExpectedInsertions();
    
    Mono<Double> getFalseProbability();
    
    Mono<Long> getSize();
    
    Mono<Integer> getHashIterations();
    
    Mono<Long> count();
}
