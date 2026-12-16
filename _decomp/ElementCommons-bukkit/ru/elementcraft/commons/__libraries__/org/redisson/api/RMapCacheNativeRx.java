// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.time.Duration;

public interface RMapCacheNativeRx<K, V> extends RMapRx<K, V>, RDestroyable
{
    Maybe<V> put(final K p0, final V p1, final Duration p2);
    
    Single<Boolean> fastPut(final K p0, final V p1, final Duration p2);
    
    Maybe<V> putIfAbsent(final K p0, final V p1, final Duration p2);
    
    Single<Boolean> fastPutIfAbsent(final K p0, final V p1, final Duration p2);
    
    Single<Long> remainTimeToLive(final K p0);
    
    Single<Map<K, Long>> remainTimeToLive(final Set<K> p0);
    
    Completable putAll(final Map<? extends K, ? extends V> p0, final Duration p1);
    
    Maybe<Boolean> clearExpire(final K p0);
    
    Single<Map<K, Boolean>> clearExpire(final Set<K> p0);
    
    Single<Boolean> expireEntry(final K p0, final Duration p1);
    
    Single<Boolean> expireEntryIfNotSet(final K p0, final Duration p1);
    
    Single<Boolean> expireEntryIfGreater(final K p0, final Duration p1);
    
    Single<Boolean> expireEntryIfLess(final K p0, final Duration p1);
    
    Single<Integer> expireEntries(final Set<K> p0, final Duration p1);
    
    Single<Integer> expireEntriesIfGreater(final Set<K> p0, final Duration p1);
    
    Single<Integer> expireEntriesIfLess(final Set<K> p0, final Duration p1);
    
    Single<Integer> expireEntriesIfNotSet(final Set<K> p0, final Duration p1);
    
    Single<Integer> addListener(final ObjectListener p0);
}
