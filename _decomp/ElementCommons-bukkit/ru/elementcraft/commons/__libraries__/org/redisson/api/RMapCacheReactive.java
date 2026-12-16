// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.MapEntryListener;
import java.util.Set;
import java.util.Map;
import java.util.function.Function;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RMapCacheReactive<K, V> extends RMapReactive<K, V>, RDestroyable
{
    Mono<Void> setMaxSize(final int p0);
    
    Mono<Void> setMaxSize(final int p0, final EvictionMode p1);
    
    Mono<Boolean> trySetMaxSize(final int p0);
    
    Mono<Boolean> trySetMaxSize(final int p0, final EvictionMode p1);
    
    Mono<V> putIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    Mono<V> putIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    Mono<V> computeIfAbsent(final K p0, final Duration p1, final Function<? super K, ? extends V> p2);
    
    Mono<V> put(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    Mono<V> put(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    Mono<Void> putAll(final Map<? extends K, ? extends V> p0, final long p1, final TimeUnit p2);
    
    Mono<Boolean> fastPut(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    Mono<Boolean> fastPut(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    Mono<Boolean> fastPutIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    @Deprecated
    Mono<Boolean> updateEntryExpiration(final K p0, final long p1, final TimeUnit p2, final long p3, final TimeUnit p4);
    
    Mono<Boolean> expireEntry(final K p0, final Duration p1, final Duration p2);
    
    Mono<Integer> expireEntries(final Set<K> p0, final Duration p1, final Duration p2);
    
    Mono<Boolean> expireEntryIfNotSet(final K p0, final Duration p1, final Duration p2);
    
    Mono<Integer> expireEntriesIfNotSet(final Set<K> p0, final Duration p1, final Duration p2);
    
    Mono<V> getWithTTLOnly(final K p0);
    
    Mono<Map<K, V>> getAllWithTTLOnly(final Set<K> p0);
    
    Mono<Integer> size();
    
    Mono<Long> remainTimeToLive(final K p0);
    
    Mono<Integer> addListener(final MapEntryListener p0);
}
