// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RBatch
{
     <K, V> RStreamAsync<K, V> getStream(final String p0);
    
     <K, V> RStreamAsync<K, V> getStream(final String p0, final Codec p1);
    
     <V> RGeoAsync<V> getGeo(final String p0);
    
     <V> RGeoAsync<V> getGeo(final String p0, final Codec p1);
    
     <K, V> RMultimapAsync<K, V> getSetMultimap(final String p0);
    
     <K, V> RMultimapAsync<K, V> getSetMultimap(final String p0, final Codec p1);
    
     <K, V> RMultimapCacheAsync<K, V> getSetMultimapCache(final String p0);
    
     <K, V> RMultimapCacheAsync<K, V> getSetMultimapCache(final String p0, final Codec p1);
    
     <V> RSetCacheAsync<V> getSetCache(final String p0);
    
     <V> RSetCacheAsync<V> getSetCache(final String p0, final Codec p1);
    
     <K, V> RMapCacheAsync<K, V> getMapCache(final String p0, final Codec p1);
    
     <K, V> RMapCacheAsync<K, V> getMapCache(final String p0);
    
     <K, V> RMapCacheNativeAsync<K, V> getMapCacheNative(final String p0);
    
     <K, V> RMapCacheNativeAsync<K, V> getMapCacheNative(final String p0, final Codec p1);
    
     <V> RBucketAsync<V> getBucket(final String p0);
    
     <V> RBucketAsync<V> getBucket(final String p0, final Codec p1);
    
     <V> RJsonBucketAsync<V> getJsonBucket(final String p0, final JsonCodec p1);
    
     <V> RHyperLogLogAsync<V> getHyperLogLog(final String p0);
    
     <V> RHyperLogLogAsync<V> getHyperLogLog(final String p0, final Codec p1);
    
     <V> RListAsync<V> getList(final String p0);
    
     <V> RListAsync<V> getList(final String p0, final Codec p1);
    
     <K, V> RMultimapAsync<K, V> getListMultimap(final String p0);
    
     <K, V> RMultimapAsync<K, V> getListMultimap(final String p0, final Codec p1);
    
     <K, V> RMultimapCacheAsync<K, V> getListMultimapCache(final String p0);
    
     <K, V> RMultimapCacheAsync<K, V> getListMultimapCache(final String p0, final Codec p1);
    
     <K, V> RMultimapCacheAsync<K, V> getListMultimapCacheNative(final String p0);
    
     <K, V> RMultimapCacheAsync<K, V> getListMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RMultimapCacheAsync<K, V> getSetMultimapCacheNative(final String p0);
    
     <K, V> RMultimapCacheAsync<K, V> getSetMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RMapAsync<K, V> getMap(final String p0);
    
     <K, V> RMapAsync<K, V> getMap(final String p0, final Codec p1);
    
     <V> RSetAsync<V> getSet(final String p0);
    
     <V> RSetAsync<V> getSet(final String p0, final Codec p1);
    
    RTopicAsync getTopic(final String p0);
    
    RTopicAsync getTopic(final String p0, final Codec p1);
    
    RShardedTopicAsync getShardedTopic(final String p0);
    
    RShardedTopicAsync getShardedTopic(final String p0, final Codec p1);
    
     <V> RQueueAsync<V> getQueue(final String p0);
    
     <V> RQueueAsync<V> getQueue(final String p0, final Codec p1);
    
     <V> RBlockingQueueAsync<V> getBlockingQueue(final String p0);
    
     <V> RBlockingQueueAsync<V> getBlockingQueue(final String p0, final Codec p1);
    
     <V> RDequeAsync<V> getDeque(final String p0);
    
     <V> RDequeAsync<V> getDeque(final String p0, final Codec p1);
    
     <V> RBlockingDequeAsync<V> getBlockingDeque(final String p0);
    
     <V> RBlockingDequeAsync<V> getBlockingDeque(final String p0, final Codec p1);
    
    RAtomicLongAsync getAtomicLong(final String p0);
    
    RAtomicDoubleAsync getAtomicDouble(final String p0);
    
     <V> RScoredSortedSetAsync<V> getScoredSortedSet(final String p0);
    
     <V> RScoredSortedSetAsync<V> getScoredSortedSet(final String p0, final Codec p1);
    
    RLexSortedSetAsync getLexSortedSet(final String p0);
    
    RBitSetAsync getBitSet(final String p0);
    
    RScriptAsync getScript();
    
    RScriptAsync getScript(final Codec p0);
    
    RFunctionAsync getFunction();
    
    RFunctionAsync getFunction(final Codec p0);
    
    RKeysAsync getKeys();
    
    RSearchAsync getSearch();
    
    RSearchAsync getSearch(final Codec p0);
    
    BatchResult<?> execute() throws RedisException;
    
    RFuture<BatchResult<?>> executeAsync();
    
    void discard();
    
    RFuture<Void> discardAsync();
}
