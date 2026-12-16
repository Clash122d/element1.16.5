// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PatternTopicOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.JsonBucketOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.CommonOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.OptionalOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PlainOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RedissonRxClient
{
     <V, L> RTimeSeriesRx<V, L> getTimeSeries(final String p0);
    
     <V, L> RTimeSeriesRx<V, L> getTimeSeries(final String p0, final Codec p1);
    
     <V, L> RTimeSeriesRx<V, L> getTimeSeries(final PlainOptions p0);
    
     <K, V> RStreamRx<K, V> getStream(final String p0);
    
     <K, V> RStreamRx<K, V> getStream(final String p0, final Codec p1);
    
     <K, V> RStreamRx<K, V> getStream(final PlainOptions p0);
    
    RSearchRx getSearch();
    
    RSearchRx getSearch(final Codec p0);
    
    RSearchRx getSearch(final OptionalOptions p0);
    
     <V> RGeoRx<V> getGeo(final String p0);
    
     <V> RGeoRx<V> getGeo(final String p0, final Codec p1);
    
     <V> RGeoRx<V> getGeo(final PlainOptions p0);
    
    RRateLimiterRx getRateLimiter(final String p0);
    
    RRateLimiterRx getRateLimiter(final CommonOptions p0);
    
    RBinaryStreamRx getBinaryStream(final String p0);
    
    RBinaryStreamRx getBinaryStream(final CommonOptions p0);
    
    RSemaphoreRx getSemaphore(final String p0);
    
    RSemaphoreRx getSemaphore(final CommonOptions p0);
    
    RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final String p0);
    
    RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final CommonOptions p0);
    
    RReadWriteLockRx getReadWriteLock(final String p0);
    
    RReadWriteLockRx getReadWriteLock(final CommonOptions p0);
    
    RLockRx getFairLock(final String p0);
    
    RLockRx getFairLock(final CommonOptions p0);
    
    RLockRx getLock(final String p0);
    
    RLockRx getLock(final CommonOptions p0);
    
    RLockRx getSpinLock(final String p0);
    
    RLockRx getSpinLock(final String p0, final LockOptions.BackOff p1);
    
    RFencedLockRx getFencedLock(final String p0);
    
    RFencedLockRx getFencedLock(final CommonOptions p0);
    
    RLockRx getMultiLock(final RLockRx... p0);
    
    RLockRx getMultiLock(final String p0, final Collection<Object> p1);
    
    @Deprecated
    RLockRx getMultiLock(final RLock... p0);
    
    @Deprecated
    RLockRx getRedLock(final RLock... p0);
    
    RCountDownLatchRx getCountDownLatch(final String p0);
    
    RCountDownLatchRx getCountDownLatch(final CommonOptions p0);
    
     <V> RSetCacheRx<V> getSetCache(final String p0);
    
     <V> RSetCacheRx<V> getSetCache(final String p0, final Codec p1);
    
     <V> RSetCacheRx<V> getSetCache(final PlainOptions p0);
    
     <K, V> RMapCacheRx<K, V> getMapCache(final String p0, final Codec p1);
    
    @Deprecated
     <K, V> RMapCacheRx<K, V> getMapCache(final String p0, final Codec p1, final MapCacheOptions<K, V> p2);
    
     <K, V> RMapCacheRx<K, V> getMapCache(final String p0);
    
    @Deprecated
     <K, V> RMapCacheRx<K, V> getMapCache(final String p0, final MapCacheOptions<K, V> p1);
    
     <K, V> RMapCacheRx<K, V> getMapCache(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapCacheOptions<K, V> p0);
    
     <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final String p0);
    
     <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final String p0, final Codec p1);
    
     <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final MapOptions<K, V> p0);
    
     <V> RBucketRx<V> getBucket(final String p0);
    
     <V> RBucketRx<V> getBucket(final String p0, final Codec p1);
    
     <V> RBucketRx<V> getBucket(final PlainOptions p0);
    
    RBucketsRx getBuckets();
    
    RBucketsRx getBuckets(final Codec p0);
    
    RBucketsRx getBuckets(final OptionalOptions p0);
    
     <V> RJsonBucketRx<V> getJsonBucket(final String p0, final JsonCodec p1);
    
     <V> RJsonBucketRx<V> getJsonBucket(final JsonBucketOptions<V> p0);
    
    RJsonBucketsRx getJsonBuckets(final JsonCodec p0);
    
     <V> RHyperLogLogRx<V> getHyperLogLog(final String p0);
    
     <V> RHyperLogLogRx<V> getHyperLogLog(final String p0, final Codec p1);
    
     <V> RHyperLogLogRx<V> getHyperLogLog(final PlainOptions p0);
    
    RIdGeneratorRx getIdGenerator(final String p0);
    
    RIdGeneratorRx getIdGenerator(final CommonOptions p0);
    
     <V> RListRx<V> getList(final String p0);
    
     <V> RListRx<V> getList(final String p0, final Codec p1);
    
     <V> RListRx<V> getList(final PlainOptions p0);
    
     <K, V> RListMultimapRx<K, V> getListMultimap(final String p0);
    
     <K, V> RListMultimapRx<K, V> getListMultimap(final String p0, final Codec p1);
    
     <K, V> RListMultimapRx<K, V> getListMultimap(final PlainOptions p0);
    
     <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final String p0);
    
     <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final String p0, final Codec p1);
    
     <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final PlainOptions p0);
    
     <K, V> RListMultimapCacheNativeRx<K, V> getListMultimapCacheNative(final String p0);
    
     <K, V> RListMultimapCacheNativeRx<K, V> getListMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RListMultimapCacheNativeRx<K, V> getListMultimapCacheNative(final PlainOptions p0);
    
     <K, V> RSetMultimapRx<K, V> getSetMultimap(final String p0);
    
     <K, V> RSetMultimapRx<K, V> getSetMultimap(final String p0, final Codec p1);
    
     <K, V> RSetMultimapRx<K, V> getSetMultimap(final PlainOptions p0);
    
     <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final String p0);
    
     <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final PlainOptions p0);
    
     <K, V> RSetMultimapCacheNativeRx<K, V> getSetMultimapCacheNative(final String p0);
    
     <K, V> RSetMultimapCacheNativeRx<K, V> getSetMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCacheNativeRx<K, V> getSetMultimapCacheNative(final PlainOptions p0);
    
     <K, V> RMapRx<K, V> getMap(final String p0);
    
    @Deprecated
     <K, V> RMapRx<K, V> getMap(final String p0, final ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions<K, V> p1);
    
     <K, V> RMapRx<K, V> getMap(final String p0, final Codec p1);
    
    @Deprecated
     <K, V> RMapRx<K, V> getMap(final String p0, final Codec p1, final ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions<K, V> p2);
    
     <K, V> RMapRx<K, V> getMap(final MapOptions<K, V> p0);
    
    @Deprecated
     <K, V> RLocalCachedMapRx<K, V> getLocalCachedMap(final String p0, final LocalCachedMapOptions<K, V> p1);
    
    @Deprecated
     <K, V> RLocalCachedMapRx<K, V> getLocalCachedMap(final String p0, final Codec p1, final LocalCachedMapOptions<K, V> p2);
    
     <K, V> RLocalCachedMapRx<K, V> getLocalCachedMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.LocalCachedMapOptions<K, V> p0);
    
     <K, V> RLocalCachedMapCacheRx<K, V> getLocalCachedMapCache(final String p0, final LocalCachedMapCacheOptions<K, V> p1);
    
     <K, V> RLocalCachedMapCacheRx<K, V> getLocalCachedMapCache(final String p0, final Codec p1, final LocalCachedMapCacheOptions<K, V> p2);
    
     <V> RSetRx<V> getSet(final String p0);
    
     <V> RSetRx<V> getSet(final String p0, final Codec p1);
    
     <V> RSetRx<V> getSet(final PlainOptions p0);
    
     <V> RScoredSortedSetRx<V> getScoredSortedSet(final String p0);
    
     <V> RScoredSortedSetRx<V> getScoredSortedSet(final String p0, final Codec p1);
    
     <V> RScoredSortedSetRx<V> getScoredSortedSet(final PlainOptions p0);
    
    RLexSortedSetRx getLexSortedSet(final String p0);
    
    RLexSortedSetRx getLexSortedSet(final CommonOptions p0);
    
    RShardedTopicRx getShardedTopic(final String p0);
    
    RShardedTopicRx getShardedTopic(final String p0, final Codec p1);
    
    RShardedTopicRx getShardedTopic(final PlainOptions p0);
    
    RTopicRx getTopic(final String p0);
    
    RTopicRx getTopic(final String p0, final Codec p1);
    
    RTopicRx getTopic(final PlainOptions p0);
    
    RReliableTopicRx getReliableTopic(final String p0);
    
    RReliableTopicRx getReliableTopic(final String p0, final Codec p1);
    
    RReliableTopicRx getReliableTopic(final PlainOptions p0);
    
    RPatternTopicRx getPatternTopic(final String p0);
    
    RPatternTopicRx getPatternTopic(final String p0, final Codec p1);
    
    RPatternTopicRx getPatternTopic(final PatternTopicOptions p0);
    
     <V> RQueueRx<V> getQueue(final String p0);
    
     <V> RQueueRx<V> getQueue(final String p0, final Codec p1);
    
     <V> RQueueRx<V> getQueue(final PlainOptions p0);
    
     <V> RRingBufferRx<V> getRingBuffer(final String p0);
    
     <V> RRingBufferRx<V> getRingBuffer(final String p0, final Codec p1);
    
     <V> RRingBufferRx<V> getRingBuffer(final PlainOptions p0);
    
     <V> RBlockingQueueRx<V> getBlockingQueue(final String p0);
    
     <V> RBlockingQueueRx<V> getBlockingQueue(final String p0, final Codec p1);
    
     <V> RBlockingQueueRx<V> getBlockingQueue(final PlainOptions p0);
    
     <V> RBlockingDequeRx<V> getBlockingDeque(final String p0);
    
     <V> RBlockingDequeRx<V> getBlockingDeque(final String p0, final Codec p1);
    
     <V> RBlockingDequeRx<V> getBlockingDeque(final PlainOptions p0);
    
     <V> RTransferQueueRx<V> getTransferQueue(final String p0);
    
     <V> RTransferQueueRx<V> getTransferQueue(final String p0, final Codec p1);
    
     <V> RTransferQueueRx<V> getTransferQueue(final PlainOptions p0);
    
     <V> RDequeRx<V> getDeque(final String p0);
    
     <V> RDequeRx<V> getDeque(final String p0, final Codec p1);
    
     <V> RDequeRx<V> getDeque(final PlainOptions p0);
    
    RAtomicLongRx getAtomicLong(final String p0);
    
    RAtomicLongRx getAtomicLong(final CommonOptions p0);
    
    RAtomicDoubleRx getAtomicDouble(final String p0);
    
    RAtomicDoubleRx getAtomicDouble(final CommonOptions p0);
    
    @Deprecated
    RRemoteService getRemoteService();
    
    @Deprecated
    RRemoteService getRemoteService(final Codec p0);
    
    RRemoteService getRemoteService(final String p0);
    
    RRemoteService getRemoteService(final String p0, final Codec p1);
    
    RRemoteService getRemoteService(final PlainOptions p0);
    
    RBitSetRx getBitSet(final String p0);
    
    RBitSetRx getBitSet(final CommonOptions p0);
    
     <V> RBloomFilterRx<V> getBloomFilter(final String p0);
    
     <V> RBloomFilterRx<V> getBloomFilter(final String p0, final Codec p1);
    
     <V> RBloomFilterRx<V> getBloomFilter(final PlainOptions p0);
    
    RFunctionRx getFunction();
    
    RFunctionRx getFunction(final Codec p0);
    
    RFunctionRx getFunction(final OptionalOptions p0);
    
    RScriptRx getScript();
    
    RScriptRx getScript(final Codec p0);
    
    RScriptRx getScript(final OptionalOptions p0);
    
    RTransactionRx createTransaction(final TransactionOptions p0);
    
    RBatchRx createBatch(final BatchOptions p0);
    
    RBatchRx createBatch();
    
    RKeysRx getKeys();
    
    RKeysRx getKeys(final KeysOptions p0);
    
    @Deprecated
    void shutdown();
    
    Config getConfig();
    
    @Deprecated
    NodesGroup<Node> getNodesGroup();
    
    @Deprecated
    NodesGroup<ClusterNode> getClusterNodesGroup();
    
    boolean isShutdown();
    
    boolean isShuttingDown();
    
    String getId();
}
