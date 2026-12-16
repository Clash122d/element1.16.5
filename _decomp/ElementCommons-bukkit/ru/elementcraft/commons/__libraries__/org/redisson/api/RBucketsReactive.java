// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RBucketsReactive
{
     <V> Mono<Map<String, V>> get(final String... p0);
    
    Mono<Boolean> trySet(final Map<String, ?> p0);
    
    Mono<Void> set(final Map<String, ?> p0);
}
