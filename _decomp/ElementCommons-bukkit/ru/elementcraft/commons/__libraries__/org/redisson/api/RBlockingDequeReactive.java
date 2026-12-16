// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.TimeUnit;

public interface RBlockingDequeReactive<V> extends RDequeReactive<V>, RBlockingQueueReactive<V>
{
    Mono<V> pollFirstFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Mono<V> pollLastFromAny(final long p0, final TimeUnit p1, final String... p2);
    
    Mono<Void> putFirst(final V p0);
    
    Mono<Void> putLast(final V p0);
    
    Mono<V> pollLast(final long p0, final TimeUnit p1);
    
    Mono<V> takeLast();
    
    Mono<V> pollFirst(final long p0, final TimeUnit p1);
    
    Mono<V> takeFirst();
    
    Flux<V> takeFirstElements();
    
    Flux<V> takeLastElements();
}
