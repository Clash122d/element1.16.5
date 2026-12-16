// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Instant;
import java.time.Duration;
import java.util.Map;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public interface RJsonStoreRx<K, V> extends RExpirableRx
{
     <T> Maybe<T> get(final K p0, final JsonCodec p1, final String... p2);
    
    Single<Boolean> setIfAbsent(final K p0, final String p1, final Object p2);
    
    Single<Boolean> setIfExists(final K p0, final String p1, final Object p2);
    
    Single<Boolean> compareAndSet(final K p0, final String p1, final Object p2, final Object p3);
    
     <T> Maybe<T> getAndSet(final K p0, final JsonCodec p1, final String p2, final Object p3);
    
    Completable set(final K p0, final String p1, final Object p2);
    
    Maybe<Long> stringSize(final K p0, final String p1);
    
    Single<List<Long>> stringSizeMulti(final K p0, final String p1);
    
    Single<Long> stringAppend(final K p0, final String p1, final Object p2);
    
    Single<List<Long>> stringAppendMulti(final K p0, final String p1, final Object p2);
    
    Single<Long> arrayAppend(final K p0, final String p1, final Object... p2);
    
    Single<List<Long>> arrayAppendMulti(final K p0, final String p1, final Object... p2);
    
    Single<Long> arrayIndex(final K p0, final String p1, final Object p2);
    
    Single<List<Long>> arrayIndexMulti(final K p0, final String p1, final Object p2);
    
    Single<Long> arrayIndex(final K p0, final String p1, final Object p2, final Long p3, final Long p4);
    
    Single<List<Long>> arrayIndexMulti(final K p0, final String p1, final Object p2, final Long p3, final Long p4);
    
    Single<Long> arrayInsert(final K p0, final String p1, final Long p2, final Object... p3);
    
    Single<List<Long>> arrayInsertMulti(final K p0, final String p1, final Long p2, final Object... p3);
    
    Single<Long> arraySize(final K p0, final String p1);
    
    Single<List<Long>> arraySizeMulti(final K p0, final String p1);
    
     <T> Maybe<T> arrayPollLast(final K p0, final JsonCodec p1, final String p2);
    
     <T> Single<List<T>> arrayPollLastMulti(final K p0, final JsonCodec p1, final String p2);
    
     <T> Maybe<T> arrayPollFirst(final K p0, final JsonCodec p1, final String p2);
    
     <T> Single<List<T>> arrayPollFirstMulti(final K p0, final JsonCodec p1, final String p2);
    
     <T> Maybe<T> arrayPop(final K p0, final JsonCodec p1, final String p2, final Long p3);
    
     <T> Single<List<T>> arrayPopMulti(final K p0, final JsonCodec p1, final String p2, final Long p3);
    
    Single<Long> arrayTrim(final K p0, final String p1, final Long p2, final Long p3);
    
    Single<List<Long>> arrayTrimMulti(final K p0, final String p1, final Long p2, final Long p3);
    
    Single<Boolean> clear(final K p0);
    
    Single<Long> clear(final Set<K> p0);
    
    Single<Long> clear(final String p0, final Set<K> p1);
    
     <T extends Number> Maybe<T> incrementAndGet(final K p0, final String p1, final T p2);
    
     <T extends Number> List<T> incrementAndGetMulti(final K p0, final String p1, final T p2);
    
    Completable merge(final K p0, final String p1, final Object p2);
    
    Maybe<Long> countKeys(final K p0);
    
    Maybe<Long> countKeys(final K p0, final String p1);
    
    Single<List<Long>> countKeysMulti(final K p0, final String p1);
    
    Single<List<String>> getKeys(final K p0);
    
    Single<List<String>> getKeys(final K p0, final String p1);
    
    Single<List<List<String>>> getKeysMulti(final K p0, final String p1);
    
    Single<Boolean> toggle(final K p0, final String p1);
    
    Single<List<Boolean>> toggleMulti(final K p0, final String p1);
    
    Single<JsonType> getType(final K p0);
    
    Single<JsonType> getType(final K p0, final String p1);
    
    Single<Boolean> delete(final K p0);
    
    Single<Long> delete(final Set<K> p0);
    
    Single<Long> delete(final String p0, final Set<K> p1);
    
    Single<Long> sizeInMemory(final K p0);
    
    Maybe<V> get(final K p0);
    
    Single<Map<K, V>> get(final Set<K> p0);
    
    Single<Map<K, V>> get(final String p0, final Set<K> p1);
    
    Maybe<V> getAndDelete(final K p0);
    
    Single<Boolean> setIfAbsent(final K p0, final V p1);
    
    Single<Boolean> setIfAbsent(final K p0, final V p1, final Duration p2);
    
    Single<Boolean> setIfExists(final K p0, final V p1);
    
    Single<Boolean> setIfExists(final K p0, final V p1, final Duration p2);
    
    Single<Boolean> compareAndSet(final K p0, final V p1, final V p2);
    
    Maybe<V> getAndSet(final K p0, final V p1);
    
    Maybe<V> getAndSet(final K p0, final V p1, final Duration p2);
    
    Maybe<V> getAndExpire(final K p0, final Duration p1);
    
    Maybe<V> getAndExpire(final K p0, final Instant p1);
    
    Maybe<V> getAndClearExpire(final K p0);
    
    Completable set(final K p0, final V p1);
    
    Completable set(final Map<K, V> p0);
    
    Completable set(final String p0, final Map<K, V> p1);
    
    Completable set(final K p0, final V p1, final Duration p2);
    
    Completable set(final Map<K, V> p0, final Duration p1);
    
    Completable setAndKeepTTL(final K p0, final V p1);
    
    Single<Integer> addListener(final ObjectListener p0);
    
    Single<Long> remainTimeToLive(final K p0);
    
    Single<Boolean> containsKey(final Object p0);
    
    Single<Set<K>> readAllKeySet();
    
    Single<Integer> size();
    
    RCountDownLatchRx getCountDownLatch(final K p0);
    
    RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final K p0);
    
    RSemaphoreRx getSemaphore(final K p0);
    
    RLockRx getFairLock(final K p0);
    
    RReadWriteLockRx getReadWriteLock(final K p0);
    
    RLockRx getLock(final K p0);
}
