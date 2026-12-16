// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.MapEntryListener;
import java.util.Set;
import java.util.function.Function;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public interface RMapCacheAsync<K, V> extends RMapAsync<K, V>
{
    RFuture<Void> setMaxSizeAsync(final int p0);
    
    RFuture<Void> setMaxSizeAsync(final int p0, final EvictionMode p1);
    
    RFuture<Boolean> trySetMaxSizeAsync(final int p0);
    
    RFuture<Boolean> trySetMaxSizeAsync(final int p0, final EvictionMode p1);
    
    RFuture<V> putIfAbsentAsync(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    RFuture<V> putIfAbsentAsync(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    RFuture<V> putAsync(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    RFuture<V> putAsync(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    RFuture<Void> putAllAsync(final Map<? extends K, ? extends V> p0, final long p1, final TimeUnit p2);
    
    RFuture<Boolean> fastPutAsync(final K p0, final V p1, final long p2, final TimeUnit p3);
    
    RFuture<Boolean> fastPutAsync(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    RFuture<Boolean> fastPutIfAbsentAsync(final K p0, final V p1, final long p2, final TimeUnit p3, final long p4, final TimeUnit p5);
    
    RFuture<V> computeIfAbsentAsync(final K p0, final Duration p1, final Function<? super K, ? extends V> p2);
    
    @Deprecated
    RFuture<Boolean> updateEntryExpirationAsync(final K p0, final long p1, final TimeUnit p2, final long p3, final TimeUnit p4);
    
    RFuture<Boolean> expireEntryAsync(final K p0, final Duration p1, final Duration p2);
    
    RFuture<Integer> expireEntriesAsync(final Set<K> p0, final Duration p1, final Duration p2);
    
    RFuture<V> getWithTTLOnlyAsync(final K p0);
    
    RFuture<Map<K, V>> getAllWithTTLOnlyAsync(final Set<K> p0);
    
    RFuture<Integer> sizeAsync();
    
    RFuture<Long> remainTimeToLiveAsync(final K p0);
    
    RFuture<Integer> addListenerAsync(final MapEntryListener p0);
}
