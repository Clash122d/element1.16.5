// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Set;
import java.util.Collection;

public interface RMultimapAsync<K, V> extends RExpirableAsync
{
    RFuture<Integer> sizeAsync();
    
    RFuture<Boolean> containsKeyAsync(final Object p0);
    
    RFuture<Boolean> containsValueAsync(final Object p0);
    
    RFuture<Boolean> containsEntryAsync(final Object p0, final Object p1);
    
    RFuture<Boolean> putAsync(final K p0, final V p1);
    
    RFuture<Boolean> removeAsync(final Object p0, final Object p1);
    
    RFuture<Boolean> putAllAsync(final K p0, final Iterable<? extends V> p1);
    
    RFuture<Collection<V>> replaceValuesAsync(final K p0, final Iterable<? extends V> p1);
    
    RFuture<Void> fastReplaceValuesAsync(final K p0, final Iterable<? extends V> p1);
    
    RFuture<Collection<V>> removeAllAsync(final Object p0);
    
    RFuture<Collection<V>> getAllAsync(final K p0);
    
    RFuture<Integer> keySizeAsync();
    
    RFuture<Long> fastRemoveAsync(final K... p0);
    
    RFuture<Long> fastRemoveValueAsync(final V... p0);
    
    RFuture<Set<K>> readAllKeySetAsync();
}
