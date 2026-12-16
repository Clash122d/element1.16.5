// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.TimeUnit;

public interface RBlockingQueueReactive<V> extends RQueueReactive<V>
{
    Mono<V> pollFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Mono<Entry<String, V>> pollFromAnyWithName(final Duration p0, final String... p1);
    
    Mono<Entry<String, V>> pollLastFromAnyWithName(final Duration p0, final String... p1);
    
    Mono<Map<String, List<V>>> pollFirstFromAny(final Duration p0, final int p1, final String... p2) throws InterruptedException;
    
    Mono<Map<String, List<V>>> pollLastFromAny(final Duration p0, final int p1, final String... p2) throws InterruptedException;
    
    Mono<Integer> drainTo(final Collection<? super V> p0, final int p1);
    
    Mono<Integer> drainTo(final Collection<? super V> p0);
    
    Mono<V> pollLastAndOfferFirstTo(final String p0, final long p1, final TimeUnit p2);
    
    Mono<V> poll(final long p0, final TimeUnit p1);
    
    Mono<V> takeLastAndOfferFirstTo(final String p0);
    
    Mono<V> take();
    
    Mono<Void> put(final V p0);
    
    Flux<V> takeElements();
}
