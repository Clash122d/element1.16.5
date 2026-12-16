// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RBatchRx
{
     <K, V> RStreamRx<K, V> getStream(final String p0);
    
     <K, V> RStreamRx<K, V> getStream(final String p0, final Codec p1);
    
     <V> RGeoRx<V> getGeo(final String p0);
    
     <V> RGeoRx<V> getGeo(final String p0, final Codec p1);
    
     <K, V> RSetMultimapRx<K, V> getSetMultimap(final String p0);
    
     <K, V> RSetMultimapRx<K, V> getSetMultimap(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final String p0);
    
     <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final String p0, final Codec p1);
    
     <V> RSetCacheRx<V> getSetCache(final String p0);
    
     <V> RSetCacheRx<V> getSetCache(final String p0, final Codec p1);
    
     <K, V> RMapCacheRx<K, V> getMapCache(final String p0, final Codec p1);
    
     <K, V> RMapCacheRx<K, V> getMapCache(final String p0);
    
     <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final String p0);
    
     <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final String p0, final Codec p1);
    
     <K, V> RListMultimapCacheRx<K, V> getListMultimapCacheNative(final String p0);
    
     <K, V> RListMultimapCacheRx<K, V> getListMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCacheNative(final String p0);
    
     <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCacheNative(final String p0, final Codec p1);
    
     <V> RBucketRx<V> getBucket(final String p0);
    
     <V> RBucketRx<V> getBucket(final String p0, final Codec p1);
    
     <V> RJsonBucketRx<V> getJsonBucket(final String p0, final JsonCodec p1);
    
     <V> RHyperLogLogRx<V> getHyperLogLog(final String p0);
    
     <V> RHyperLogLogRx<V> getHyperLogLog(final String p0, final Codec p1);
    
     <V> RListRx<V> getList(final String p0);
    
     <V> RListRx<V> getList(final String p0, final Codec p1);
    
     <K, V> RListMultimapRx<K, V> getListMultimap(final String p0);
    
     <K, V> RListMultimapRx<K, V> getListMultimap(final String p0, final Codec p1);
    
     <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final String p0);
    
     <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final String p0, final Codec p1);
    
     <K, V> RMapRx<K, V> getMap(final String p0);
    
     <K, V> RMapRx<K, V> getMap(final String p0, final Codec p1);
    
     <V> RSetRx<V> getSet(final String p0);
    
     <V> RSetRx<V> getSet(final String p0, final Codec p1);
    
    RTopicRx getTopic(final String p0);
    
    RTopicRx getTopic(final String p0, final Codec p1);
    
    RShardedTopicRx getShardedTopic(final String p0);
    
    RShardedTopicRx getShardedTopic(final String p0, final Codec p1);
    
     <V> RQueueRx<V> getQueue(final String p0);
    
     <V> RQueueRx<V> getQueue(final String p0, final Codec p1);
    
     <V> RBlockingQueueRx<V> getBlockingQueue(final String p0);
    
     <V> RBlockingQueueRx<V> getBlockingQueue(final String p0, final Codec p1);
    
     <V> RBlockingDequeRx<V> getBlockingDeque(final String p0);
    
     <V> RBlockingDequeRx<V> getBlockingDeque(final String p0, final Codec p1);
    
     <V> RDequeRx<V> getDeque(final String p0);
    
     <V> RDequeRx<V> getDeque(final String p0, final Codec p1);
    
    RAtomicLongRx getAtomicLong(final String p0);
    
    RAtomicDoubleRx getAtomicDouble(final String p0);
    
     <V> RScoredSortedSetRx<V> getScoredSortedSet(final String p0);
    
     <V> RScoredSortedSetRx<V> getScoredSortedSet(final String p0, final Codec p1);
    
    RLexSortedSetRx getLexSortedSet(final String p0);
    
    RBitSetRx getBitSet(final String p0);
    
    RScriptRx getScript();
    
    RScriptRx getScript(final Codec p0);
    
    RFunctionRx getFunction();
    
    RFunctionRx getFunction(final Codec p0);
    
    RKeysRx getKeys();
    
    RSearchRx getSearch();
    
    RSearchRx getSearch(final Codec p0);
    
    Maybe<BatchResult<?>> execute();
    
    Completable discard();
}
