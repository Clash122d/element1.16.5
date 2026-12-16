// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RIdGeneratorReactive extends RExpirableReactive
{
    Mono<Boolean> tryInit(final long p0, final long p1);
    
    Mono<Long> nextId();
}
