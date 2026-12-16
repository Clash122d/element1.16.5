// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RRingBufferReactive<V> extends RQueueReactive<V>
{
    Mono<Boolean> trySetCapacity(final int p0);
    
    Mono<Void> setCapacity(final int p0);
    
    Mono<Integer> remainingCapacity();
    
    Mono<Integer> capacity();
}
