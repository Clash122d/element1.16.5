// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RObservableReactive
{
    Mono<Integer> addListener(final ObjectListener p0);
    
    Mono<Void> removeListener(final int p0);
}
