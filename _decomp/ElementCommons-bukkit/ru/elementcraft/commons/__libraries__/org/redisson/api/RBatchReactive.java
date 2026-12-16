// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RBatchReactive
{
     <K, V> RStreamReactive<K, V> getStream(final String p0);
    
     <K, V> RStreamReactive<K, V> getStream(final String p0, final Codec p1);
    
     <V> RGeoReactive<V> getGeo(final String p0);
    
     <V> RGeoReactive<V> getGeo(final String p0, final Codec p1);
    
     <K, V> RSetMultimapReactive<K, V> getSetMultimap(final String p0);
    
     <K, V> RSetMultimapReactive<K, V> getSetMultimap(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final String p0);
    
     <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final String p0, final Codec p1);
    
     <V> RSetCacheReactive<V> getSetCache(final String p0);
    
     <V> RSetCacheReactive<V> getSetCache(final String p0, final Codec p1);
    
     <K, V> RMapCacheReactive<K, V> getMapCache(final String p0, final Codec p1);
    
     <K, V> RMapCacheReactive<K, V> getMapCache(final String p0);
    
     <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final String p0);
    
     <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final String p0, final Codec p1);
    
     <K, V> RListMultimapCacheReactive<K, V> getListMultimapCacheNative(final String p0);
    
     <K, V> RListMultimapCacheReactive<K, V> getListMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCacheNative(final String p0);
    
     <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCacheNative(final String p0, final Codec p1);
    
     <V> RBucketReactive<V> getBucket(final String p0);
    
     <V> RBucketReactive<V> getBucket(final String p0, final Codec p1);
    
     <V> RJsonBucketReactive<V> getJsonBucket(final String p0, final JsonCodec p1);
    
     <V> RHyperLogLogReactive<V> getHyperLogLog(final String p0);
    
     <V> RHyperLogLogReactive<V> getHyperLogLog(final String p0, final Codec p1);
    
     <V> RListReactive<V> getList(final String p0);
    
     <V> RListReactive<V> getList(final String p0, final Codec p1);
    
     <K, V> RListMultimapReactive<K, V> getListMultimap(final String p0);
    
     <K, V> RListMultimapReactive<K, V> getListMultimap(final String p0, final Codec p1);
    
     <K, V> RListMultimapReactive<K, V> getListMultimapCache(final String p0);
    
     <K, V> RListMultimapReactive<K, V> getListMultimapCache(final String p0, final Codec p1);
    
     <K, V> RMapReactive<K, V> getMap(final String p0);
    
     <K, V> RMapReactive<K, V> getMap(final String p0, final Codec p1);
    
     <V> RSetReactive<V> getSet(final String p0);
    
     <V> RSetReactive<V> getSet(final String p0, final Codec p1);
    
    RTopicReactive getTopic(final String p0);
    
    RTopicReactive getTopic(final String p0, final Codec p1);
    
    RShardedTopicReactive getShardedTopic(final String p0);
    
    RShardedTopicReactive getShardedTopic(final String p0, final Codec p1);
    
     <V> RQueueReactive<V> getQueue(final String p0);
    
     <V> RQueueReactive<V> getQueue(final String p0, final Codec p1);
    
     <V> RBlockingQueueReactive<V> getBlockingQueue(final String p0);
    
     <V> RBlockingQueueReactive<V> getBlockingQueue(final String p0, final Codec p1);
    
     <V> RBlockingDequeReactive<V> getBlockingDeque(final String p0);
    
     <V> RBlockingDequeReactive<V> getBlockingDeque(final String p0, final Codec p1);
    
     <V> RDequeReactive<V> getDeque(final String p0);
    
     <V> RDequeReactive<V> getDeque(final String p0, final Codec p1);
    
    RAtomicLongReactive getAtomicLong(final String p0);
    
    RAtomicDoubleReactive getAtomicDouble(final String p0);
    
     <V> RScoredSortedSetReactive<V> getScoredSortedSet(final String p0);
    
     <V> RScoredSortedSetReactive<V> getScoredSortedSet(final String p0, final Codec p1);
    
    RLexSortedSetReactive getLexSortedSet(final String p0);
    
    RBitSetReactive getBitSet(final String p0);
    
    RScriptReactive getScript();
    
    RScriptReactive getScript(final Codec p0);
    
    RFunctionReactive getFunction();
    
    RFunctionReactive getFunction(final Codec p0);
    
    RKeysReactive getKeys();
    
    RSearchReactive getSearch();
    
    RSearchReactive getSearch(final Codec p0);
    
    Mono<BatchResult<?>> execute();
    
    Mono<Void> discard();
}
