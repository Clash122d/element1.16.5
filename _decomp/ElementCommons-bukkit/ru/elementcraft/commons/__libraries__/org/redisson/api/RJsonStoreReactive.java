// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Instant;
import java.time.Duration;
import java.util.Map;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public interface RJsonStoreReactive<K, V> extends RExpirableReactive
{
     <T> Mono<T> get(final K p0, final JsonCodec p1, final String... p2);
    
    Mono<Boolean> setIfAbsent(final K p0, final String p1, final Object p2);
    
    Mono<Boolean> setIfExists(final K p0, final String p1, final Object p2);
    
    Mono<Boolean> compareAndSet(final K p0, final String p1, final Object p2, final Object p3);
    
     <T> Mono<T> getAndSet(final K p0, final JsonCodec p1, final String p2, final Object p3);
    
    Mono<Void> set(final K p0, final String p1, final Object p2);
    
    Mono<Long> stringSize(final K p0, final String p1);
    
    Mono<List<Long>> stringSizeMulti(final K p0, final String p1);
    
    Mono<Long> stringAppend(final K p0, final String p1, final Object p2);
    
    Mono<List<Long>> stringAppendMulti(final K p0, final String p1, final Object p2);
    
    Mono<Long> arrayAppend(final K p0, final String p1, final Object... p2);
    
    Mono<List<Long>> arrayAppendMulti(final K p0, final String p1, final Object... p2);
    
    Mono<Long> arrayIndex(final K p0, final String p1, final Object p2);
    
    Mono<List<Long>> arrayIndexMulti(final K p0, final String p1, final Object p2);
    
    Mono<Long> arrayIndex(final K p0, final String p1, final Object p2, final Long p3, final Long p4);
    
    Mono<List<Long>> arrayIndexMulti(final K p0, final String p1, final Object p2, final Long p3, final Long p4);
    
    Mono<Long> arrayInsert(final K p0, final String p1, final Long p2, final Object... p3);
    
    Mono<List<Long>> arrayInsertMulti(final K p0, final String p1, final Long p2, final Object... p3);
    
    Mono<Long> arraySize(final K p0, final String p1);
    
    Mono<List<Long>> arraySizeMulti(final K p0, final String p1);
    
     <T> Mono<T> arrayPollLast(final K p0, final JsonCodec p1, final String p2);
    
     <T> Mono<List<T>> arrayPollLastMulti(final K p0, final JsonCodec p1, final String p2);
    
     <T> Mono<T> arrayPollFirst(final K p0, final JsonCodec p1, final String p2);
    
     <T> Mono<List<T>> arrayPollFirstMulti(final K p0, final JsonCodec p1, final String p2);
    
     <T> Mono<T> arrayPop(final K p0, final JsonCodec p1, final String p2, final Long p3);
    
     <T> Mono<List<T>> arrayPopMulti(final K p0, final JsonCodec p1, final String p2, final Long p3);
    
    Mono<Long> arrayTrim(final K p0, final String p1, final Long p2, final Long p3);
    
    Mono<List<Long>> arrayTrimMulti(final K p0, final String p1, final Long p2, final Long p3);
    
    Mono<Boolean> clear(final K p0);
    
    Mono<Long> clear(final Set<K> p0);
    
    Mono<Long> clear(final String p0, final Set<K> p1);
    
     <T extends Number> Mono<T> incrementAndGet(final K p0, final String p1, final T p2);
    
     <T extends Number> Mono<List<T>> incrementAndGetMulti(final K p0, final String p1, final T p2);
    
    Mono<Void> merge(final K p0, final String p1, final Object p2);
    
    Mono<Long> countKeys(final K p0);
    
    Mono<Long> countKeys(final K p0, final String p1);
    
    Mono<List<Long>> countKeysMulti(final K p0, final String p1);
    
    Mono<List<String>> getKeys(final K p0);
    
    Mono<List<String>> getKeys(final K p0, final String p1);
    
    List<Mono<List<String>>> getKeysMulti(final K p0, final String p1);
    
    Mono<Boolean> toggle(final K p0, final String p1);
    
    List<Mono<Boolean>> toggleMulti(final K p0, final String p1);
    
    Mono<JsonType> getType(final K p0);
    
    Mono<JsonType> getType(final K p0, final String p1);
    
    Mono<Boolean> delete(final K p0);
    
    Mono<Long> delete(final Set<K> p0);
    
    Mono<Long> delete(final String p0, final Set<K> p1);
    
    Mono<Long> sizeInMemory(final K p0);
    
    Mono<V> get(final K p0);
    
    Mono<Map<K, V>> get(final Set<K> p0);
    
    Mono<Map<K, V>> get(final String p0, final Set<K> p1);
    
    Mono<V> getAndDelete(final K p0);
    
    Mono<Boolean> setIfAbsent(final K p0, final V p1);
    
    Mono<Boolean> setIfAbsent(final K p0, final V p1, final Duration p2);
    
    Mono<Boolean> setIfExists(final K p0, final V p1);
    
    Mono<Boolean> setIfExists(final K p0, final V p1, final Duration p2);
    
    Mono<Boolean> compareAndSet(final K p0, final V p1, final V p2);
    
    Mono<V> getAndSet(final K p0, final V p1);
    
    Mono<V> getAndSet(final K p0, final V p1, final Duration p2);
    
    Mono<V> getAndExpire(final K p0, final Duration p1);
    
    Mono<V> getAndExpire(final K p0, final Instant p1);
    
    Mono<V> getAndClearExpire(final K p0);
    
    Mono<Void> set(final K p0, final V p1);
    
    Mono<Void> set(final Map<K, V> p0);
    
    Mono<Void> set(final String p0, final Map<K, V> p1);
    
    Mono<Void> set(final K p0, final V p1, final Duration p2);
    
    Mono<Void> set(final Map<K, V> p0, final Duration p1);
    
    Mono<Void> setAndKeepTTL(final K p0, final V p1);
    
    Mono<Integer> addListener(final ObjectListener p0);
    
    Mono<Long> remainTimeToLive(final K p0);
    
    Mono<Boolean> containsKey(final Object p0);
    
    Mono<Set<K>> readAllKeySet();
    
    Mono<Integer> size();
    
    RCountDownLatchReactive getCountDownLatch(final K p0);
    
    RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final K p0);
    
    RSemaphoreReactive getSemaphore(final K p0);
    
    RLockReactive getFairLock(final K p0);
    
    RReadWriteLockReactive getReadWriteLock(final K p0);
    
    RLockReactive getLock(final K p0);
}
