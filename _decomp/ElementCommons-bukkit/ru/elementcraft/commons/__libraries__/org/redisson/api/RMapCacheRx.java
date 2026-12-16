// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.MapEntryListener;
import java.util.Set;
import java.util.Map;
import java.util.function.Function;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public interface RMapCacheRx<K, V> extends RMapRx<K, V>, RDestroyable
{
    Completable setMaxSize(final int p0);
    
    Completable setMaxSize(final int p0, final EvictionMode p1);
    
    Single<Boolean> trySetMaxSize(final int p0);
    
    Single<Boolean> trySetMaxSize(final int p0, final EvictionMode p1);
    
    Maybe<V> putIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    Maybe<V> putIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    Maybe<V> computeIfAbsent(final K p0, final Duration p1, final Function<? super K, ? extends V> p2);
    
    Maybe<V> put(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    Maybe<V> put(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    Completable putAll(final Map<? extends K, ? extends V> p0, final long p1, final TimeUnit p2);
    
    Single<Boolean> fastPut(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    Single<Boolean> fastPut(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    Single<Boolean> fastPutIfAbsent(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    @Deprecated
    Single<Boolean> updateEntryExpiration(final K p0, final long p1, final TimeUnit p2, final long p3, final TimeUnit p4);
    
    Single<Boolean> expireEntry(final K p0, final Duration p1, final Duration p2);
    
    Single<Integer> expireEntries(final Set<K> p0, final Duration p1, final Duration p2);
    
    Single<Boolean> expireEntryIfNotSet(final K p0, final Duration p1, final Duration p2);
    
    Single<Integer> expireEntriesIfNotSet(final Set<K> p0, final Duration p1, final Duration p2);
    
    Maybe<V> getWithTTLOnly(final K p0);
    
    Single<Map<K, V>> getAllWithTTLOnly(final Set<K> p0);
    
    Single<Integer> size();
    
    Single<Long> remainTimeToLive(final K p0);
    
    Single<Integer> addListener(final MapEntryListener p0);
}
