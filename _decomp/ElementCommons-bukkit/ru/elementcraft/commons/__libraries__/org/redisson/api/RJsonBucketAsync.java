// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;

public interface RJsonBucketAsync<V> extends RBucketAsync<V>
{
     <T> RFuture<T> getAsync(final JsonCodec p0, final String... p1);
    
    RFuture<Boolean> setIfAbsentAsync(final String p0, final Object p1);
    
    @Deprecated
    RFuture<Boolean> trySetAsync(final String p0, final Object p1);
    
    RFuture<Boolean> setIfExistsAsync(final String p0, final Object p1);
    
    RFuture<Boolean> compareAndSetAsync(final String p0, final Object p1, final Object p2);
    
     <T> RFuture<T> getAndSetAsync(final JsonCodec p0, final String p1, final Object p2);
    
    RFuture<Void> setAsync(final String p0, final Object p1);
    
    RFuture<Long> stringSizeAsync(final String p0);
    
    RFuture<List<Long>> stringSizeMultiAsync(final String p0);
    
    RFuture<Long> stringAppendAsync(final String p0, final Object p1);
    
    RFuture<List<Long>> stringAppendMultiAsync(final String p0, final Object p1);
    
    RFuture<Long> arrayAppendAsync(final String p0, final Object... p1);
    
    RFuture<List<Long>> arrayAppendMultiAsync(final String p0, final Object... p1);
    
    RFuture<Long> arrayIndexAsync(final String p0, final Object p1);
    
    RFuture<List<Long>> arrayIndexMultiAsync(final String p0, final Object p1);
    
    RFuture<Long> arrayIndexAsync(final String p0, final Object p1, final long p2, final long p3);
    
    RFuture<List<Long>> arrayIndexMultiAsync(final String p0, final Object p1, final long p2, final long p3);
    
    RFuture<Long> arrayInsertAsync(final String p0, final long p1, final Object... p2);
    
    RFuture<List<Long>> arrayInsertMultiAsync(final String p0, final long p1, final Object... p2);
    
    RFuture<Long> arraySizeAsync(final String p0);
    
    RFuture<List<Long>> arraySizeMultiAsync(final String p0);
    
     <T> RFuture<T> arrayPollLastAsync(final JsonCodec p0, final String p1);
    
     <T> RFuture<List<T>> arrayPollLastMultiAsync(final JsonCodec p0, final String p1);
    
     <T> RFuture<T> arrayPollFirstAsync(final JsonCodec p0, final String p1);
    
     <T> RFuture<List<T>> arrayPollFirstMultiAsync(final JsonCodec p0, final String p1);
    
     <T> RFuture<T> arrayPopAsync(final JsonCodec p0, final String p1, final long p2);
    
     <T> RFuture<List<T>> arrayPopMultiAsync(final JsonCodec p0, final String p1, final long p2);
    
    RFuture<Long> arrayTrimAsync(final String p0, final long p1, final long p2);
    
    RFuture<List<Long>> arrayTrimMultiAsync(final String p0, final long p1, final long p2);
    
    RFuture<Long> clearAsync();
    
    RFuture<Long> clearAsync(final String p0);
    
     <T extends Number> RFuture<T> incrementAndGetAsync(final String p0, final T p1);
    
     <T extends Number> RFuture<List<T>> incrementAndGetMultiAsync(final String p0, final T p1);
    
    RFuture<Void> mergeAsync(final String p0, final Object p1);
    
    RFuture<Long> countKeysAsync();
    
    RFuture<Long> countKeysAsync(final String p0);
    
    RFuture<List<Long>> countKeysMultiAsync(final String p0);
    
    RFuture<List<String>> getKeysAsync();
    
    RFuture<List<String>> getKeysAsync(final String p0);
    
    RFuture<List<List<String>>> getKeysMultiAsync(final String p0);
    
    RFuture<Boolean> toggleAsync(final String p0);
    
    RFuture<List<Boolean>> toggleMultiAsync(final String p0);
    
    RFuture<JsonType> getTypeAsync();
    
    RFuture<JsonType> getTypeAsync(final String p0);
    
    RFuture<Long> deleteAsync(final String p0);
}
