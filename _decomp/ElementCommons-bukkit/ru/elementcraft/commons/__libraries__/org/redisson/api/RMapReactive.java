// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.function.BiFunction;

public interface RMapReactive<K, V> extends RExpirableReactive
{
    Mono<V> merge(final K p0, final V p1, final BiFunction<? super V, ? super V, ? extends V> p2);
    
    Mono<V> compute(final K p0, final BiFunction<? super K, ? super V, ? extends V> p1);
    
    Mono<V> computeIfAbsent(final K p0, final Function<? super K, ? extends V> p1);
    
    Mono<V> computeIfPresent(final K p0, final BiFunction<? super K, ? super V, ? extends V> p1);
    
    Mono<Void> loadAll(final boolean p0, final int p1);
    
    Mono<Void> loadAll(final Set<? extends K> p0, final boolean p1, final int p2);
    
    Mono<Integer> valueSize(final K p0);
    
    Mono<Map<K, V>> getAll(final Set<K> p0);
    
    Mono<Void> putAll(final Map<? extends K, ? extends V> p0);
    
    Mono<V> addAndGet(final K p0, final Number p1);
    
    Mono<Boolean> containsValue(final Object p0);
    
    Mono<Boolean> containsKey(final Object p0);
    
    Mono<Integer> size();
    
    Mono<Long> fastRemove(final K... p0);
    
    Mono<Boolean> fastPut(final K p0, final V p1);
    
    Mono<Boolean> fastPutIfAbsent(final K p0, final V p1);
    
    Mono<Set<K>> readAllKeySet();
    
    Mono<Collection<V>> readAllValues();
    
    Mono<Set<Map.Entry<K, V>>> readAllEntrySet();
    
    Mono<Map<K, V>> readAllMap();
    
    Mono<V> get(final K p0);
    
    Mono<V> put(final K p0, final V p1);
    
    Mono<V> remove(final K p0);
    
    Mono<V> replace(final K p0, final V p1);
    
    Mono<Boolean> replace(final K p0, final V p1, final V p2);
    
    Mono<Boolean> remove(final Object p0, final Object p1);
    
    Mono<V> putIfAbsent(final K p0, final V p1);
    
    Mono<V> putIfExists(final K p0, final V p1);
    
    Mono<Set<K>> randomKeys(final int p0);
    
    Mono<Map<K, V>> randomEntries(final int p0);
    
    Mono<Boolean> fastPutIfExists(final K p0, final V p1);
    
    Flux<Map.Entry<K, V>> entryIterator();
    
    Flux<Map.Entry<K, V>> entryIterator(final int p0);
    
    Flux<Map.Entry<K, V>> entryIterator(final String p0);
    
    Flux<Map.Entry<K, V>> entryIterator(final String p0, final int p1);
    
    Flux<V> valueIterator();
    
    Flux<V> valueIterator(final int p0);
    
    Flux<V> valueIterator(final String p0);
    
    Flux<V> valueIterator(final String p0, final int p1);
    
    Flux<K> keyIterator();
    
    Flux<K> keyIterator(final int p0);
    
    Flux<K> keyIterator(final String p0);
    
    Flux<K> keyIterator(final String p0, final int p1);
    
    RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final K p0);
    
    RSemaphoreReactive getSemaphore(final K p0);
    
    RLockReactive getFairLock(final K p0);
    
    RReadWriteLockReactive getReadWriteLock(final K p0);
    
    RLockReactive getLock(final K p0);
    
    Mono<Integer> addListener(final ObjectListener p0);
}
