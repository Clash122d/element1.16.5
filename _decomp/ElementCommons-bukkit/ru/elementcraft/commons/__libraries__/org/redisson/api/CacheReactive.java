// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface CacheReactive<K, V>
{
    Mono<V> get(final K p0);
    
    Mono<Map<K, V>> getAll(final Set<? extends K> p0);
    
    Mono<Boolean> containsKey(final K p0);
    
    Mono<Void> put(final K p0, final V p1);
    
    Mono<V> getAndPut(final K p0, final V p1);
    
    Mono<Void> putAll(final Map<? extends K, ? extends V> p0);
    
    Mono<Boolean> putIfAbsent(final K p0, final V p1);
    
    Mono<Boolean> remove(final K p0);
    
    Mono<Boolean> remove(final K p0, final V p1);
    
    Mono<V> getAndRemove(final K p0);
    
    Mono<Boolean> replace(final K p0, final V p1, final V p2);
    
    Mono<Boolean> replace(final K p0, final V p1);
    
    Mono<V> getAndReplace(final K p0, final V p1);
    
    Mono<Void> removeAll(final Set<? extends K> p0);
    
    Mono<Void> clear();
}
