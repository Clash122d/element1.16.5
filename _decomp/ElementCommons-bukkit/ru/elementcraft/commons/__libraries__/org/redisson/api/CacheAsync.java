// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.util.Set;

public interface CacheAsync<K, V>
{
    RFuture<V> getAsync(final K p0);
    
    RFuture<Map<K, V>> getAllAsync(final Set<? extends K> p0);
    
    RFuture<Boolean> containsKeyAsync(final K p0);
    
    RFuture<Void> putAsync(final K p0, final V p1);
    
    RFuture<V> getAndPutAsync(final K p0, final V p1);
    
    RFuture<Void> putAllAsync(final Map<? extends K, ? extends V> p0);
    
    RFuture<Boolean> putIfAbsentAsync(final K p0, final V p1);
    
    RFuture<Boolean> removeAsync(final K p0);
    
    RFuture<Boolean> removeAsync(final K p0, final V p1);
    
    RFuture<V> getAndRemoveAsync(final K p0);
    
    RFuture<Boolean> replaceAsync(final K p0, final V p1, final V p2);
    
    RFuture<Boolean> replaceAsync(final K p0, final V p1);
    
    RFuture<V> getAndReplaceAsync(final K p0, final V p1);
    
    RFuture<Void> removeAllAsync(final Set<? extends K> p0);
    
    RFuture<Void> clearAsync();
}
