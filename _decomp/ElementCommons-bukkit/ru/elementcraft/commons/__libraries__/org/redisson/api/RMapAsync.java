// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.BiFunction;

public interface RMapAsync<K, V> extends RExpirableAsync
{
    RFuture<V> mergeAsync(final K p0, final V p1, final BiFunction<? super V, ? super V, ? extends V> p2);
    
    RFuture<V> computeAsync(final K p0, final BiFunction<? super K, ? super V, ? extends V> p1);
    
    RFuture<V> computeIfAbsentAsync(final K p0, final Function<? super K, ? extends V> p1);
    
    RFuture<V> computeIfPresentAsync(final K p0, final BiFunction<? super K, ? super V, ? extends V> p1);
    
    RFuture<Void> loadAllAsync(final boolean p0, final int p1);
    
    RFuture<Void> loadAllAsync(final Set<? extends K> p0, final boolean p1, final int p2);
    
    RFuture<Integer> valueSizeAsync(final K p0);
    
    RFuture<Map<K, V>> getAllAsync(final Set<K> p0);
    
    RFuture<Void> putAllAsync(final Map<? extends K, ? extends V> p0);
    
    RFuture<Void> putAllAsync(final Map<? extends K, ? extends V> p0, final int p1);
    
    RFuture<Set<K>> randomKeysAsync(final int p0);
    
    RFuture<Map<K, V>> randomEntriesAsync(final int p0);
    
    RFuture<V> addAndGetAsync(final K p0, final Number p1);
    
    RFuture<Boolean> containsValueAsync(final Object p0);
    
    RFuture<Boolean> containsKeyAsync(final Object p0);
    
    RFuture<Integer> sizeAsync();
    
    AsyncIterator<V> valuesAsync();
    
    AsyncIterator<V> valuesAsync(final String p0);
    
    AsyncIterator<V> valuesAsync(final String p0, final int p1);
    
    AsyncIterator<V> valuesAsync(final int p0);
    
    AsyncIterator<Map.Entry<K, V>> entrySetAsync();
    
    AsyncIterator<Map.Entry<K, V>> entrySetAsync(final String p0);
    
    AsyncIterator<Map.Entry<K, V>> entrySetAsync(final String p0, final int p1);
    
    AsyncIterator<Map.Entry<K, V>> entrySetAsync(final int p0);
    
    RFuture<Long> fastRemoveAsync(final K... p0);
    
    RFuture<Boolean> fastPutAsync(final K p0, final V p1);
    
    RFuture<Boolean> fastReplaceAsync(final K p0, final V p1);
    
    RFuture<Boolean> fastPutIfAbsentAsync(final K p0, final V p1);
    
    RFuture<Boolean> fastPutIfExistsAsync(final K p0, final V p1);
    
    RFuture<Set<K>> readAllKeySetAsync();
    
    RFuture<Collection<V>> readAllValuesAsync();
    
    RFuture<Set<Map.Entry<K, V>>> readAllEntrySetAsync();
    
    RFuture<Map<K, V>> readAllMapAsync();
    
    RFuture<V> getAsync(final K p0);
    
    RFuture<V> putAsync(final K p0, final V p1);
    
    RFuture<V> removeAsync(final K p0);
    
    RFuture<V> replaceAsync(final K p0, final V p1);
    
    RFuture<Boolean> replaceAsync(final K p0, final V p1, final V p2);
    
    RFuture<Boolean> removeAsync(final Object p0, final Object p1);
    
    RFuture<V> putIfAbsentAsync(final K p0, final V p1);
    
    RFuture<V> putIfExistsAsync(final K p0, final V p1);
    
    RFuture<Boolean> clearAsync();
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}
