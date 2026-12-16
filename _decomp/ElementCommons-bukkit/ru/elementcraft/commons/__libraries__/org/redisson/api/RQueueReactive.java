// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RQueueReactive<V> extends RCollectionReactive<V>
{
    Mono<V> peek();
    
    Mono<V> poll();
    
    Mono<List<V>> poll(final int p0);
    
    Mono<Boolean> offer(final V p0);
    
    Mono<V> pollLastAndOfferFirstTo(final String p0);
    
    Mono<List<V>> readAll();
    
    Mono<Integer> addListener(final ObjectListener p0);
}
