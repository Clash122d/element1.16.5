// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.util.Set;
import java.time.Duration;

public interface RMapCacheNativeAsync<K, V> extends RMapAsync<K, V>
{
    RFuture<V> putAsync(final K p0, final V p1, final Duration p2);
    
    RFuture<Boolean> fastPutAsync(final K p0, final V p1, final Duration p2);
    
    RFuture<V> putIfAbsentAsync(final K p0, final V p1, final Duration p2);
    
    RFuture<Boolean> fastPutIfAbsentAsync(final K p0, final V p1, final Duration p2);
    
    RFuture<Long> remainTimeToLiveAsync(final K p0);
    
    RFuture<Map<K, Long>> remainTimeToLiveAsync(final Set<K> p0);
    
    RFuture<Void> putAllAsync(final Map<? extends K, ? extends V> p0, final Duration p1);
    
    RFuture<Boolean> clearExpireAsync(final K p0);
    
    RFuture<Map<K, Boolean>> clearExpireAsync(final Set<K> p0);
    
    RFuture<Boolean> expireEntryAsync(final K p0, final Duration p1);
    
    RFuture<Boolean> expireEntryIfNotSetAsync(final K p0, final Duration p1);
    
    RFuture<Boolean> expireEntryIfGreaterAsync(final K p0, final Duration p1);
    
    RFuture<Boolean> expireEntryIfLessAsync(final K p0, final Duration p1);
    
    RFuture<Integer> expireEntriesAsync(final Set<K> p0, final Duration p1);
    
    RFuture<Integer> expireEntriesIfNotSetAsync(final Set<K> p0, final Duration p1);
    
    RFuture<Integer> expireEntriesIfGreaterAsync(final Set<K> p0, final Duration p1);
    
    RFuture<Integer> expireEntriesIfLessAsync(final Set<K> p0, final Duration p1);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}
