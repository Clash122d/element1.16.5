// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.concurrent.TimeUnit;

public interface RMultimapCacheReactive<K, V>
{
    Mono<Boolean> expireKey(final K p0, final long p1, final TimeUnit p2);
}
