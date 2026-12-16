// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;

public interface RCollectionReactive<V> extends RExpirableReactive
{
    Flux<V> iterator();
    
    Mono<Boolean> retainAll(final Collection<?> p0);
    
    Mono<Boolean> removeAll(final Collection<?> p0);
    
    Mono<Boolean> contains(final V p0);
    
    Mono<Boolean> containsAll(final Collection<?> p0);
    
    Mono<Boolean> remove(final V p0);
    
    Mono<Integer> size();
    
    Mono<Boolean> add(final V p0);
    
    Mono<Boolean> addAll(final Publisher<? extends V> p0);
    
    Mono<Boolean> addAll(final Collection<? extends V> p0);
}
