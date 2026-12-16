// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.time.Duration;

public interface RMapCacheNativeReactive<K, V> extends RMapReactive<K, V>, RDestroyable
{
    Mono<V> put(final K p0, final V p1, final Duration p2);
    
    Mono<Boolean> fastPut(final K p0, final V p1, final Duration p2);
    
    Mono<V> putIfAbsent(final K p0, final V p1, final Duration p2);
    
    Mono<Boolean> fastPutIfAbsent(final K p0, final V p1, final Duration p2);
    
    Mono<Long> remainTimeToLive(final K p0);
    
    Mono<Map<K, Long>> remainTimeToLive(final Set<K> p0);
    
    Mono<Void> putAll(final Map<? extends K, ? extends V> p0, final Duration p1);
    
    Mono<Boolean> clearExpire(final K p0);
    
    Mono<Map<K, Boolean>> clearExpire(final Set<K> p0);
    
    Mono<Boolean> expireEntry(final K p0, final Duration p1);
    
    Mono<Boolean> expireEntryIfNotSet(final K p0, final Duration p1);
    
    Mono<Boolean> expireEntryIfGreater(final K p0, final Duration p1);
    
    Mono<Boolean> expireEntryIfLess(final K p0, final Duration p1);
    
    Mono<Integer> expireEntries(final Set<K> p0, final Duration p1);
    
    Mono<Integer> expireEntriesIfGreater(final Set<K> p0, final Duration p1);
    
    Mono<Integer> expireEntriesIfLess(final Set<K> p0, final Duration p1);
    
    Mono<Integer> expireEntriesIfNotSet(final Set<K> p0, final Duration p1);
    
    Mono<Integer> addListener(final ObjectListener p0);
}
