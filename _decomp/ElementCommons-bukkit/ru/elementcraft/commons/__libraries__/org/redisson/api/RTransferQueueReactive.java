// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RTransferQueueReactive<V> extends RBlockingQueueReactive<V>
{
    Mono<Boolean> tryTransfer(final V p0);
    
    Mono<Void> transfer(final V p0);
    
    Mono<Boolean> tryTransfer(final V p0, final long p1, final TimeUnit p2);
}
