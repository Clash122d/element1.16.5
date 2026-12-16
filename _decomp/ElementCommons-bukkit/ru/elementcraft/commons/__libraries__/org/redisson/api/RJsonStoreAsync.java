// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Instant;
import java.time.Duration;
import java.util.Map;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public interface RJsonStoreAsync<K, V> extends RExpirableAsync
{
     <T> RFuture<T> getAsync(final K p0, final JsonCodec p1, final String... p2);
    
    RFuture<Boolean> setIfAbsentAsync(final K p0, final String p1, final Object p2);
    
    RFuture<Boolean> setIfExistsAsync(final K p0, final String p1, final Object p2);
    
    RFuture<Boolean> compareAndSetAsync(final K p0, final String p1, final Object p2, final Object p3);
    
     <T> RFuture<T> getAndSetAsync(final K p0, final JsonCodec p1, final String p2, final Object p3);
    
    RFuture<Void> setAsync(final K p0, final String p1, final Object p2);
    
    RFuture<Long> stringSizeAsync(final K p0, final String p1);
    
    RFuture<List<Long>> stringSizeMultiAsync(final K p0, final String p1);
    
    RFuture<Long> stringAppendAsync(final K p0, final String p1, final Object p2);
    
    RFuture<List<Long>> stringAppendMultiAsync(final K p0, final String p1, final Object p2);
    
    RFuture<Long> arrayAppendAsync(final K p0, final String p1, final Object... p2);
    
    RFuture<List<Long>> arrayAppendMultiAsync(final K p0, final String p1, final Object... p2);
    
    RFuture<Long> arrayIndexAsync(final K p0, final String p1, final Object p2);
    
    RFuture<List<Long>> arrayIndexMultiAsync(final K p0, final String p1, final Object p2);
    
    RFuture<Long> arrayIndexAsync(final K p0, final String p1, final Object p2, final long p3, final long p4);
    
    RFuture<List<Long>> arrayIndexMultiAsync(final K p0, final String p1, final Object p2, final long p3, final long p4);
    
    RFuture<Long> arrayInsertAsync(final K p0, final String p1, final long p2, final Object... p3);
    
    RFuture<List<Long>> arrayInsertMultiAsync(final K p0, final String p1, final long p2, final Object... p3);
    
    RFuture<Long> arraySizeAsync(final K p0, final String p1);
    
    RFuture<List<Long>> arraySizeMultiAsync(final K p0, final String p1);
    
     <T> RFuture<T> arrayPollLastAsync(final K p0, final JsonCodec p1, final String p2);
    
     <T> RFuture<List<T>> arrayPollLastMultiAsync(final K p0, final JsonCodec p1, final String p2);
    
     <T> RFuture<T> arrayPollFirstAsync(final K p0, final JsonCodec p1, final String p2);
    
     <T> RFuture<List<T>> arrayPollFirstMultiAsync(final K p0, final JsonCodec p1, final String p2);
    
     <T> RFuture<T> arrayPopAsync(final K p0, final JsonCodec p1, final String p2, final long p3);
    
     <T> RFuture<List<T>> arrayPopMultiAsync(final K p0, final JsonCodec p1, final String p2, final long p3);
    
    RFuture<Long> arrayTrimAsync(final K p0, final String p1, final long p2, final long p3);
    
    RFuture<List<Long>> arrayTrimMultiAsync(final K p0, final String p1, final long p2, final long p3);
    
    RFuture<Boolean> clearAsync(final K p0);
    
    RFuture<Long> clearAsync(final Set<K> p0);
    
    RFuture<Long> clearAsync(final String p0, final Set<K> p1);
    
     <T extends Number> RFuture<T> incrementAndGetAsync(final K p0, final String p1, final T p2);
    
     <T extends Number> RFuture<List<T>> incrementAndGetMultiAsync(final K p0, final String p1, final T p2);
    
    RFuture<Void> mergeAsync(final K p0, final String p1, final Object p2);
    
    RFuture<Long> countKeysAsync(final K p0);
    
    RFuture<Long> countKeysAsync(final K p0, final String p1);
    
    RFuture<List<Long>> countKeysMultiAsync(final K p0, final String p1);
    
    RFuture<List<String>> getKeysAsync(final K p0);
    
    RFuture<List<String>> getKeysAsync(final K p0, final String p1);
    
    RFuture<List<List<String>>> getKeysMultiAsync(final K p0, final String p1);
    
    RFuture<Boolean> toggleAsync(final K p0, final String p1);
    
    RFuture<List<Boolean>> toggleMultiAsync(final K p0, final String p1);
    
    RFuture<JsonType> getTypeAsync(final K p0);
    
    RFuture<JsonType> getTypeAsync(final K p0, final String p1);
    
    RFuture<Boolean> deleteAsync(final K p0);
    
    RFuture<Long> deleteAsync(final Set<K> p0);
    
    RFuture<Long> deleteAsync(final String p0, final Set<K> p1);
    
    RFuture<Long> sizeInMemoryAsync(final K p0);
    
    RFuture<V> getAsync(final K p0);
    
    RFuture<Map<K, V>> getAsync(final Set<K> p0);
    
    RFuture<Map<K, V>> getAsync(final String p0, final Set<K> p1);
    
    RFuture<V> getAndDeleteAsync(final K p0);
    
    RFuture<Boolean> setIfAbsentAsync(final K p0, final V p1);
    
    RFuture<Boolean> setIfAbsentAsync(final K p0, final V p1, final Duration p2);
    
    RFuture<Boolean> setIfExistsAsync(final K p0, final V p1);
    
    RFuture<Boolean> setIfExistsAsync(final K p0, final V p1, final Duration p2);
    
    RFuture<Boolean> compareAndSetAsync(final K p0, final V p1, final V p2);
    
    RFuture<V> getAndSetAsync(final K p0, final V p1);
    
    RFuture<V> getAndSetAsync(final K p0, final V p1, final Duration p2);
    
    RFuture<V> getAndExpireAsync(final K p0, final Duration p1);
    
    RFuture<V> getAndExpireAsync(final K p0, final Instant p1);
    
    RFuture<V> getAndClearExpireAsync(final K p0);
    
    RFuture<Void> setAsync(final K p0, final V p1);
    
    RFuture<Void> setAsync(final Map<K, V> p0);
    
    RFuture<Void> setAsync(final String p0, final Map<K, V> p1);
    
    RFuture<Void> setAsync(final K p0, final V p1, final Duration p2);
    
    RFuture<Void> setAsync(final Map<K, V> p0, final Duration p1);
    
    RFuture<Void> setAndKeepTTLAsync(final K p0, final V p1);
    
    RFuture<Long> remainTimeToLiveAsync(final K p0);
    
    RFuture<Boolean> containsKeyAsync(final Object p0);
    
    RFuture<Set<K>> readAllKeySetAsync();
    
    RFuture<Integer> sizeAsync();
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}
