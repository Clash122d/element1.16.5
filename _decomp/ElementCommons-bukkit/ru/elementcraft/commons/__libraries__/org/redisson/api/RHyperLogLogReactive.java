// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RHyperLogLogReactive<V> extends RExpirableReactive
{
    Mono<Boolean> add(final V p0);
    
    Mono<Boolean> addAll(final Collection<V> p0);
    
    Mono<Long> count();
    
    Mono<Long> countWith(final String... p0);
    
    Mono<Void> mergeWith(final String... p0);
}
