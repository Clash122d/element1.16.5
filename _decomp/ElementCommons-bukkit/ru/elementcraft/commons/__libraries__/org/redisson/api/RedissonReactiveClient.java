// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PatternTopicOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.JsonBucketOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.CommonOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.OptionalOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PlainOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RedissonReactiveClient
{
     <V, L> RTimeSeriesReactive<V, L> getTimeSeries(final String p0);
    
     <V, L> RTimeSeriesReactive<V, L> getTimeSeries(final String p0, final Codec p1);
    
     <V, L> RTimeSeriesReactive<V, L> getTimeSeries(final PlainOptions p0);
    
     <K, V> RStreamReactive<K, V> getStream(final String p0);
    
     <K, V> RStreamReactive<K, V> getStream(final String p0, final Codec p1);
    
     <K, V> RStreamReactive<K, V> getStream(final PlainOptions p0);
    
    RSearchReactive getSearch();
    
    RSearchReactive getSearch(final Codec p0);
    
    RSearchReactive getSearch(final OptionalOptions p0);
    
     <V> RGeoReactive<V> getGeo(final String p0);
    
     <V> RGeoReactive<V> getGeo(final String p0, final Codec p1);
    
     <V> RGeoReactive<V> getGeo(final PlainOptions p0);
    
    RRateLimiterReactive getRateLimiter(final String p0);
    
    RRateLimiterReactive getRateLimiter(final CommonOptions p0);
    
    RBinaryStreamReactive getBinaryStream(final String p0);
    
    RBinaryStreamReactive getBinaryStream(final CommonOptions p0);
    
    RSemaphoreReactive getSemaphore(final String p0);
    
    RSemaphoreReactive getSemaphore(final CommonOptions p0);
    
    RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final String p0);
    
    RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final CommonOptions p0);
    
    RReadWriteLockReactive getReadWriteLock(final String p0);
    
    RReadWriteLockReactive getReadWriteLock(final CommonOptions p0);
    
    RLockReactive getFairLock(final String p0);
    
    RLockReactive getFairLock(final CommonOptions p0);
    
    RLockReactive getLock(final String p0);
    
    RLockReactive getLock(final CommonOptions p0);
    
    RLockReactive getSpinLock(final String p0);
    
    RLockReactive getSpinLock(final String p0, final LockOptions.BackOff p1);
    
    RFencedLockReactive getFencedLock(final String p0);
    
    RFencedLockReactive getFencedLock(final CommonOptions p0);
    
    RLockReactive getMultiLock(final RLockReactive... p0);
    
    RLockReactive getMultiLock(final String p0, final Collection<Object> p1);
    
    @Deprecated
    RLockReactive getMultiLock(final RLock... p0);
    
    @Deprecated
    RLockReactive getRedLock(final RLock... p0);
    
    RCountDownLatchReactive getCountDownLatch(final String p0);
    
    RCountDownLatchReactive getCountDownLatch(final CommonOptions p0);
    
     <V> RSetCacheReactive<V> getSetCache(final String p0);
    
     <V> RSetCacheReactive<V> getSetCache(final String p0, final Codec p1);
    
     <V> RSetCacheReactive<V> getSetCache(final PlainOptions p0);
    
     <K, V> RMapCacheReactive<K, V> getMapCache(final String p0, final Codec p1);
    
    @Deprecated
     <K, V> RMapCacheReactive<K, V> getMapCache(final String p0, final Codec p1, final MapCacheOptions<K, V> p2);
    
     <K, V> RMapCacheReactive<K, V> getMapCache(final String p0);
    
    @Deprecated
     <K, V> RMapCacheReactive<K, V> getMapCache(final String p0, final MapCacheOptions<K, V> p1);
    
     <K, V> RMapCacheReactive<K, V> getMapCache(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapCacheOptions<K, V> p0);
    
     <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final String p0);
    
     <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final String p0, final Codec p1);
    
     <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final MapOptions<K, V> p0);
    
     <V> RBucketReactive<V> getBucket(final String p0);
    
     <V> RBucketReactive<V> getBucket(final String p0, final Codec p1);
    
     <V> RBucketReactive<V> getBucket(final PlainOptions p0);
    
    RBucketsReactive getBuckets();
    
    RBucketsReactive getBuckets(final Codec p0);
    
    RBucketsReactive getBuckets(final OptionalOptions p0);
    
    @Deprecated
     <V> List<RBucketReactive<V>> findBuckets(final String p0);
    
     <V> RJsonBucketReactive<V> getJsonBucket(final String p0, final JsonCodec p1);
    
     <V> RJsonBucketReactive<V> getJsonBucket(final JsonBucketOptions<V> p0);
    
    RJsonBucketsReactive getJsonBuckets(final JsonCodec p0);
    
     <V> RHyperLogLogReactive<V> getHyperLogLog(final String p0);
    
     <V> RHyperLogLogReactive<V> getHyperLogLog(final String p0, final Codec p1);
    
     <V> RHyperLogLogReactive<V> getHyperLogLog(final PlainOptions p0);
    
    RIdGeneratorReactive getIdGenerator(final String p0);
    
    RIdGeneratorReactive getIdGenerator(final CommonOptions p0);
    
     <V> RListReactive<V> getList(final String p0);
    
     <V> RListReactive<V> getList(final String p0, final Codec p1);
    
     <V> RListReactive<V> getList(final PlainOptions p0);
    
     <K, V> RListMultimapReactive<K, V> getListMultimap(final String p0);
    
     <K, V> RListMultimapReactive<K, V> getListMultimap(final String p0, final Codec p1);
    
     <K, V> RListMultimapReactive<K, V> getListMultimap(final PlainOptions p0);
    
     <K, V> RListMultimapCacheReactive<K, V> getListMultimapCache(final String p0);
    
     <K, V> RListMultimapCacheReactive<K, V> getListMultimapCache(final String p0, final Codec p1);
    
     <K, V> RListMultimapCacheReactive<K, V> getListMultimapCache(final PlainOptions p0);
    
     <K, V> RListMultimapCacheNativeReactive<K, V> getListMultimapCacheNative(final String p0);
    
     <K, V> RListMultimapCacheNativeReactive<K, V> getListMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RListMultimapCacheNativeReactive<K, V> getListMultimapCacheNative(final PlainOptions p0);
    
     <K, V> RSetMultimapReactive<K, V> getSetMultimap(final String p0);
    
     <K, V> RSetMultimapReactive<K, V> getSetMultimap(final String p0, final Codec p1);
    
     <K, V> RSetMultimapReactive<K, V> getSetMultimap(final PlainOptions p0);
    
     <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final String p0);
    
     <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final PlainOptions p0);
    
     <K, V> RSetMultimapCacheNativeReactive<K, V> getSetMultimapCacheNative(final String p0);
    
     <K, V> RSetMultimapCacheNativeReactive<K, V> getSetMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCacheNativeReactive<K, V> getSetMultimapCacheNative(final PlainOptions p0);
    
     <K, V> RMapReactive<K, V> getMap(final String p0);
    
    @Deprecated
     <K, V> RMapReactive<K, V> getMap(final String p0, final ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions<K, V> p1);
    
     <K, V> RMapReactive<K, V> getMap(final String p0, final Codec p1);
    
    @Deprecated
     <K, V> RMapReactive<K, V> getMap(final String p0, final Codec p1, final ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions<K, V> p2);
    
     <K, V> RMapReactive<K, V> getMap(final MapOptions<K, V> p0);
    
    @Deprecated
     <K, V> RLocalCachedMapReactive<K, V> getLocalCachedMap(final String p0, final LocalCachedMapOptions<K, V> p1);
    
    @Deprecated
     <K, V> RLocalCachedMapReactive<K, V> getLocalCachedMap(final String p0, final Codec p1, final LocalCachedMapOptions<K, V> p2);
    
     <K, V> RLocalCachedMapReactive<K, V> getLocalCachedMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.LocalCachedMapOptions<K, V> p0);
    
     <K, V> RLocalCachedMapCacheReactive<K, V> getLocalCachedMapCache(final String p0, final LocalCachedMapCacheOptions<K, V> p1);
    
     <K, V> RLocalCachedMapCacheReactive<K, V> getLocalCachedMapCache(final String p0, final Codec p1, final LocalCachedMapCacheOptions<K, V> p2);
    
     <V> RSetReactive<V> getSet(final String p0);
    
     <V> RSetReactive<V> getSet(final String p0, final Codec p1);
    
     <V> RSetReactive<V> getSet(final PlainOptions p0);
    
     <V> RScoredSortedSetReactive<V> getScoredSortedSet(final String p0);
    
     <V> RScoredSortedSetReactive<V> getScoredSortedSet(final String p0, final Codec p1);
    
     <V> RScoredSortedSetReactive<V> getScoredSortedSet(final PlainOptions p0);
    
    RLexSortedSetReactive getLexSortedSet(final String p0);
    
    RLexSortedSetReactive getLexSortedSet(final CommonOptions p0);
    
    RShardedTopicReactive getShardedTopic(final String p0);
    
    RShardedTopicReactive getShardedTopic(final String p0, final Codec p1);
    
    RShardedTopicReactive getShardedTopic(final PlainOptions p0);
    
    RTopicReactive getTopic(final String p0);
    
    RTopicReactive getTopic(final String p0, final Codec p1);
    
    RTopicReactive getTopic(final PlainOptions p0);
    
    RReliableTopicReactive getReliableTopic(final String p0);
    
    RReliableTopicReactive getReliableTopic(final String p0, final Codec p1);
    
    RReliableTopicReactive getReliableTopic(final PlainOptions p0);
    
    RPatternTopicReactive getPatternTopic(final String p0);
    
    RPatternTopicReactive getPatternTopic(final String p0, final Codec p1);
    
    RPatternTopicReactive getPatternTopic(final PatternTopicOptions p0);
    
     <V> RQueueReactive<V> getQueue(final String p0);
    
     <V> RQueueReactive<V> getQueue(final String p0, final Codec p1);
    
     <V> RQueueReactive<V> getQueue(final PlainOptions p0);
    
     <V> RRingBufferReactive<V> getRingBuffer(final String p0);
    
     <V> RRingBufferReactive<V> getRingBuffer(final String p0, final Codec p1);
    
     <V> RRingBufferReactive<V> getRingBuffer(final PlainOptions p0);
    
     <V> RBlockingQueueReactive<V> getBlockingQueue(final String p0);
    
     <V> RBlockingQueueReactive<V> getBlockingQueue(final String p0, final Codec p1);
    
     <V> RBlockingQueueReactive<V> getBlockingQueue(final PlainOptions p0);
    
     <V> RBlockingDequeReactive<V> getBlockingDeque(final String p0);
    
     <V> RBlockingDequeReactive<V> getBlockingDeque(final String p0, final Codec p1);
    
     <V> RBlockingDequeReactive<V> getBlockingDeque(final PlainOptions p0);
    
     <V> RTransferQueueReactive<V> getTransferQueue(final String p0);
    
     <V> RTransferQueueReactive<V> getTransferQueue(final String p0, final Codec p1);
    
     <V> RTransferQueueReactive<V> getTransferQueue(final PlainOptions p0);
    
     <V> RDequeReactive<V> getDeque(final String p0);
    
     <V> RDequeReactive<V> getDeque(final String p0, final Codec p1);
    
     <V> RDequeReactive<V> getDeque(final PlainOptions p0);
    
    RAtomicLongReactive getAtomicLong(final String p0);
    
    RAtomicLongReactive getAtomicLong(final CommonOptions p0);
    
    RAtomicDoubleReactive getAtomicDouble(final String p0);
    
    RAtomicDoubleReactive getAtomicDouble(final CommonOptions p0);
    
    @Deprecated
    RRemoteService getRemoteService();
    
    @Deprecated
    RRemoteService getRemoteService(final Codec p0);
    
    RRemoteService getRemoteService(final String p0);
    
    RRemoteService getRemoteService(final String p0, final Codec p1);
    
    RRemoteService getRemoteService(final PlainOptions p0);
    
    RBitSetReactive getBitSet(final String p0);
    
    RBitSetReactive getBitSet(final CommonOptions p0);
    
     <V> RBloomFilterReactive<V> getBloomFilter(final String p0);
    
     <V> RBloomFilterReactive<V> getBloomFilter(final String p0, final Codec p1);
    
     <V> RBloomFilterReactive<V> getBloomFilter(final PlainOptions p0);
    
    RFunctionReactive getFunction();
    
    RFunctionReactive getFunction(final Codec p0);
    
    RFunctionReactive getFunction(final OptionalOptions p0);
    
    RScriptReactive getScript();
    
    RScriptReactive getScript(final Codec p0);
    
    RScriptReactive getScript(final OptionalOptions p0);
    
    RTransactionReactive createTransaction(final TransactionOptions p0);
    
    RBatchReactive createBatch(final BatchOptions p0);
    
    RBatchReactive createBatch();
    
    RKeysReactive getKeys();
    
    RKeysReactive getKeys(final KeysOptions p0);
    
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
