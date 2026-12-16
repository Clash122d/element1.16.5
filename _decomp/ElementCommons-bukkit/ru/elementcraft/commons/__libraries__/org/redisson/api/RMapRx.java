// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.function.BiFunction;

public interface RMapRx<K, V> extends RExpirableRx
{
    Maybe<V> merge(final K p0, final V p1, final BiFunction<? super V, ? super V, ? extends V> p2);
    
    Maybe<V> compute(final K p0, final BiFunction<? super K, ? super V, ? extends V> p1);
    
    Maybe<V> computeIfAbsent(final K p0, final Function<? super K, ? extends V> p1);
    
    Maybe<V> computeIfPresent(final K p0, final BiFunction<? super K, ? super V, ? extends V> p1);
    
    Completable loadAll(final boolean p0, final int p1);
    
    Completable loadAll(final Set<? extends K> p0, final boolean p1, final int p2);
    
    Single<Integer> valueSize(final K p0);
    
    Single<Map<K, V>> getAll(final Set<K> p0);
    
    Completable putAll(final Map<? extends K, ? extends V> p0);
    
    Single<V> addAndGet(final K p0, final Number p1);
    
    Single<Boolean> containsValue(final Object p0);
    
    Single<Boolean> containsKey(final Object p0);
    
    Single<Integer> size();
    
    Single<Long> fastRemove(final K... p0);
    
    Single<Boolean> fastPut(final K p0, final V p1);
    
    Single<Boolean> fastPutIfAbsent(final K p0, final V p1);
    
    Single<Set<K>> readAllKeySet();
    
    Single<Collection<V>> readAllValues();
    
    Single<Set<Map.Entry<K, V>>> readAllEntrySet();
    
    Single<Map<K, V>> readAllMap();
    
    Maybe<V> get(final K p0);
    
    Maybe<V> put(final K p0, final V p1);
    
    Maybe<V> remove(final K p0);
    
    Maybe<V> replace(final K p0, final V p1);
    
    Single<Boolean> replace(final K p0, final V p1, final V p2);
    
    Single<Boolean> remove(final Object p0, final Object p1);
    
    Maybe<V> putIfAbsent(final K p0, final V p1);
    
    Maybe<V> putIfExists(final K p0, final V p1);
    
    Single<Set<K>> randomKeys(final int p0);
    
    Single<Map<K, V>> randomEntries(final int p0);
    
    Single<Boolean> fastPutIfExists(final K p0, final V p1);
    
    Flowable<Map.Entry<K, V>> entryIterator();
    
    Flowable<Map.Entry<K, V>> entryIterator(final int p0);
    
    Flowable<Map.Entry<K, V>> entryIterator(final String p0);
    
    Flowable<Map.Entry<K, V>> entryIterator(final String p0, final int p1);
    
    Flowable<V> valueIterator();
    
    Flowable<V> valueIterator(final int p0);
    
    Flowable<V> valueIterator(final String p0);
    
    Flowable<V> valueIterator(final String p0, final int p1);
    
    Flowable<K> keyIterator();
    
    Flowable<K> keyIterator(final int p0);
    
    Flowable<K> keyIterator(final String p0);
    
    Flowable<K> keyIterator(final String p0, final int p1);
    
    RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final K p0);
    
    RSemaphoreRx getSemaphore(final K p0);
    
    RLockRx getFairLock(final K p0);
    
    RReadWriteLockRx getReadWriteLock(final K p0);
    
    RLockRx getLock(final K p0);
    
    Single<Integer> addListener(final ObjectListener p0);
}
