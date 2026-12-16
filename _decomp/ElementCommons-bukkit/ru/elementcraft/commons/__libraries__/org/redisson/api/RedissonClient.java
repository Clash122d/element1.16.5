// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.BaseRedisNodes;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisNodes;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ClientSideCachingOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.LiveObjectOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PatternTopicOptions;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.JsonBucketOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.CommonOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.OptionalOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PlainOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RedissonClient
{
     <V, L> RTimeSeries<V, L> getTimeSeries(final String p0);
    
     <V, L> RTimeSeries<V, L> getTimeSeries(final String p0, final Codec p1);
    
     <V, L> RTimeSeries<V, L> getTimeSeries(final PlainOptions p0);
    
     <K, V> RStream<K, V> getStream(final String p0);
    
     <K, V> RStream<K, V> getStream(final String p0, final Codec p1);
    
     <K, V> RStream<K, V> getStream(final PlainOptions p0);
    
    RSearch getSearch();
    
    RSearch getSearch(final Codec p0);
    
    RSearch getSearch(final OptionalOptions p0);
    
    RRateLimiter getRateLimiter(final String p0);
    
    RRateLimiter getRateLimiter(final CommonOptions p0);
    
    RBinaryStream getBinaryStream(final String p0);
    
    RBinaryStream getBinaryStream(final CommonOptions p0);
    
     <V> RGeo<V> getGeo(final String p0);
    
     <V> RGeo<V> getGeo(final String p0, final Codec p1);
    
     <V> RGeo<V> getGeo(final PlainOptions p0);
    
     <V> RSetCache<V> getSetCache(final String p0);
    
     <V> RSetCache<V> getSetCache(final String p0, final Codec p1);
    
     <V> RSetCache<V> getSetCache(final PlainOptions p0);
    
     <K, V> RMapCache<K, V> getMapCache(final String p0, final Codec p1);
    
    @Deprecated
     <K, V> RMapCache<K, V> getMapCache(final String p0, final Codec p1, final MapCacheOptions<K, V> p2);
    
     <K, V> RMapCache<K, V> getMapCache(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapCacheOptions<K, V> p0);
    
     <K, V> RMapCache<K, V> getMapCache(final String p0);
    
    @Deprecated
     <K, V> RMapCache<K, V> getMapCache(final String p0, final MapCacheOptions<K, V> p1);
    
     <V> RBucket<V> getBucket(final String p0);
    
     <V> RBucket<V> getBucket(final String p0, final Codec p1);
    
     <V> RBucket<V> getBucket(final PlainOptions p0);
    
    RBuckets getBuckets();
    
    RBuckets getBuckets(final Codec p0);
    
    RBuckets getBuckets(final OptionalOptions p0);
    
     <V> RJsonBucket<V> getJsonBucket(final String p0, final JsonCodec p1);
    
     <V> RJsonBucket<V> getJsonBucket(final JsonBucketOptions<V> p0);
    
    RJsonBuckets getJsonBuckets(final JsonCodec p0);
    
     <V> RHyperLogLog<V> getHyperLogLog(final String p0);
    
     <V> RHyperLogLog<V> getHyperLogLog(final String p0, final Codec p1);
    
     <V> RHyperLogLog<V> getHyperLogLog(final PlainOptions p0);
    
     <V> RList<V> getList(final String p0);
    
     <V> RList<V> getList(final String p0, final Codec p1);
    
     <V> RList<V> getList(final PlainOptions p0);
    
     <K, V> RListMultimap<K, V> getListMultimap(final String p0);
    
     <K, V> RListMultimap<K, V> getListMultimap(final String p0, final Codec p1);
    
     <K, V> RListMultimap<K, V> getListMultimap(final PlainOptions p0);
    
     <K, V> RListMultimapCache<K, V> getListMultimapCache(final String p0);
    
     <K, V> RListMultimapCache<K, V> getListMultimapCache(final String p0, final Codec p1);
    
     <K, V> RListMultimapCache<K, V> getListMultimapCache(final PlainOptions p0);
    
     <K, V> RLocalCachedMapCache<K, V> getLocalCachedMapCache(final String p0, final LocalCachedMapCacheOptions<K, V> p1);
    
     <K, V> RLocalCachedMapCache<K, V> getLocalCachedMapCache(final String p0, final Codec p1, final LocalCachedMapCacheOptions<K, V> p2);
    
     <K, V> RListMultimapCacheNative<K, V> getListMultimapCacheNative(final String p0);
    
     <K, V> RListMultimapCacheNative<K, V> getListMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RListMultimapCacheNative<K, V> getListMultimapCacheNative(final PlainOptions p0);
    
    @Deprecated
     <K, V> RLocalCachedMap<K, V> getLocalCachedMap(final String p0, final LocalCachedMapOptions<K, V> p1);
    
    @Deprecated
     <K, V> RLocalCachedMap<K, V> getLocalCachedMap(final String p0, final Codec p1, final LocalCachedMapOptions<K, V> p2);
    
     <K, V> RLocalCachedMap<K, V> getLocalCachedMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.LocalCachedMapOptions<K, V> p0);
    
     <K, V> RMap<K, V> getMap(final String p0);
    
    @Deprecated
     <K, V> RMap<K, V> getMap(final String p0, final MapOptions<K, V> p1);
    
     <K, V> RMap<K, V> getMap(final String p0, final Codec p1);
    
    @Deprecated
     <K, V> RMap<K, V> getMap(final String p0, final Codec p1, final MapOptions<K, V> p2);
    
     <K, V> RMap<K, V> getMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions<K, V> p0);
    
     <K, V> RMapCacheNative<K, V> getMapCacheNative(final String p0);
    
     <K, V> RMapCacheNative<K, V> getMapCacheNative(final String p0, final Codec p1);
    
     <K, V> RMapCacheNative<K, V> getMapCacheNative(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions<K, V> p0);
    
     <K, V> RSetMultimap<K, V> getSetMultimap(final String p0);
    
     <K, V> RSetMultimap<K, V> getSetMultimap(final String p0, final Codec p1);
    
     <K, V> RSetMultimap<K, V> getSetMultimap(final PlainOptions p0);
    
     <K, V> RSetMultimapCache<K, V> getSetMultimapCache(final String p0);
    
     <K, V> RSetMultimapCache<K, V> getSetMultimapCache(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCache<K, V> getSetMultimapCache(final PlainOptions p0);
    
     <K, V> RSetMultimapCacheNative<K, V> getSetMultimapCacheNative(final String p0);
    
     <K, V> RSetMultimapCacheNative<K, V> getSetMultimapCacheNative(final String p0, final Codec p1);
    
     <K, V> RSetMultimapCacheNative<K, V> getSetMultimapCacheNative(final PlainOptions p0);
    
    RSemaphore getSemaphore(final String p0);
    
    RSemaphore getSemaphore(final CommonOptions p0);
    
    RPermitExpirableSemaphore getPermitExpirableSemaphore(final String p0);
    
    RPermitExpirableSemaphore getPermitExpirableSemaphore(final CommonOptions p0);
    
    RLock getLock(final String p0);
    
    RLock getLock(final CommonOptions p0);
    
    RLock getSpinLock(final String p0);
    
    RLock getSpinLock(final String p0, final LockOptions.BackOff p1);
    
    RFencedLock getFencedLock(final String p0);
    
    RFencedLock getFencedLock(final CommonOptions p0);
    
    RLock getMultiLock(final RLock... p0);
    
    RLock getMultiLock(final String p0, final Collection<Object> p1);
    
    @Deprecated
    RLock getRedLock(final RLock... p0);
    
    RLock getFairLock(final String p0);
    
    RLock getFairLock(final CommonOptions p0);
    
    RReadWriteLock getReadWriteLock(final String p0);
    
    RReadWriteLock getReadWriteLock(final CommonOptions p0);
    
     <V> RSet<V> getSet(final String p0);
    
     <V> RSet<V> getSet(final String p0, final Codec p1);
    
     <V> RSet<V> getSet(final PlainOptions p0);
    
     <V> RSortedSet<V> getSortedSet(final String p0);
    
     <V> RSortedSet<V> getSortedSet(final String p0, final Codec p1);
    
     <V> RSortedSet<V> getSortedSet(final PlainOptions p0);
    
     <V> RScoredSortedSet<V> getScoredSortedSet(final String p0);
    
     <V> RScoredSortedSet<V> getScoredSortedSet(final String p0, final Codec p1);
    
     <V> RScoredSortedSet<V> getScoredSortedSet(final PlainOptions p0);
    
    RLexSortedSet getLexSortedSet(final String p0);
    
    RLexSortedSet getLexSortedSet(final CommonOptions p0);
    
    RShardedTopic getShardedTopic(final String p0);
    
    RShardedTopic getShardedTopic(final String p0, final Codec p1);
    
    RShardedTopic getShardedTopic(final PlainOptions p0);
    
    RTopic getTopic(final String p0);
    
    RTopic getTopic(final String p0, final Codec p1);
    
    RTopic getTopic(final PlainOptions p0);
    
    RReliableTopic getReliableTopic(final String p0);
    
    RReliableTopic getReliableTopic(final String p0, final Codec p1);
    
    RReliableTopic getReliableTopic(final PlainOptions p0);
    
    RPatternTopic getPatternTopic(final String p0);
    
    RPatternTopic getPatternTopic(final String p0, final Codec p1);
    
    RPatternTopic getPatternTopic(final PatternTopicOptions p0);
    
     <V> RQueue<V> getQueue(final String p0);
    
     <V> RTransferQueue<V> getTransferQueue(final String p0);
    
     <V> RTransferQueue<V> getTransferQueue(final String p0, final Codec p1);
    
     <V> RTransferQueue<V> getTransferQueue(final PlainOptions p0);
    
     <V> RDelayedQueue<V> getDelayedQueue(final RQueue<V> p0);
    
     <V> RQueue<V> getQueue(final String p0, final Codec p1);
    
     <V> RQueue<V> getQueue(final PlainOptions p0);
    
     <V> RRingBuffer<V> getRingBuffer(final String p0);
    
     <V> RRingBuffer<V> getRingBuffer(final String p0, final Codec p1);
    
     <V> RRingBuffer<V> getRingBuffer(final PlainOptions p0);
    
     <V> RPriorityQueue<V> getPriorityQueue(final String p0);
    
     <V> RPriorityQueue<V> getPriorityQueue(final String p0, final Codec p1);
    
     <V> RPriorityQueue<V> getPriorityQueue(final PlainOptions p0);
    
     <V> RPriorityBlockingQueue<V> getPriorityBlockingQueue(final String p0);
    
     <V> RPriorityBlockingQueue<V> getPriorityBlockingQueue(final String p0, final Codec p1);
    
     <V> RPriorityBlockingQueue<V> getPriorityBlockingQueue(final PlainOptions p0);
    
     <V> RPriorityBlockingDeque<V> getPriorityBlockingDeque(final String p0);
    
     <V> RPriorityBlockingDeque<V> getPriorityBlockingDeque(final String p0, final Codec p1);
    
     <V> RPriorityBlockingDeque<V> getPriorityBlockingDeque(final PlainOptions p0);
    
     <V> RPriorityDeque<V> getPriorityDeque(final String p0);
    
     <V> RPriorityDeque<V> getPriorityDeque(final String p0, final Codec p1);
    
     <V> RPriorityDeque<V> getPriorityDeque(final PlainOptions p0);
    
     <V> RBlockingQueue<V> getBlockingQueue(final String p0);
    
     <V> RBlockingQueue<V> getBlockingQueue(final String p0, final Codec p1);
    
     <V> RBlockingQueue<V> getBlockingQueue(final PlainOptions p0);
    
     <V> RBoundedBlockingQueue<V> getBoundedBlockingQueue(final String p0);
    
     <V> RBoundedBlockingQueue<V> getBoundedBlockingQueue(final String p0, final Codec p1);
    
     <V> RBoundedBlockingQueue<V> getBoundedBlockingQueue(final PlainOptions p0);
    
     <V> RDeque<V> getDeque(final String p0);
    
     <V> RDeque<V> getDeque(final String p0, final Codec p1);
    
     <V> RDeque<V> getDeque(final PlainOptions p0);
    
     <V> RBlockingDeque<V> getBlockingDeque(final String p0);
    
     <V> RBlockingDeque<V> getBlockingDeque(final String p0, final Codec p1);
    
     <V> RBlockingDeque<V> getBlockingDeque(final PlainOptions p0);
    
    RAtomicLong getAtomicLong(final String p0);
    
    RAtomicLong getAtomicLong(final CommonOptions p0);
    
    RAtomicDouble getAtomicDouble(final String p0);
    
    RAtomicDouble getAtomicDouble(final CommonOptions p0);
    
    RLongAdder getLongAdder(final String p0);
    
    RLongAdder getLongAdder(final CommonOptions p0);
    
    RDoubleAdder getDoubleAdder(final String p0);
    
    RDoubleAdder getDoubleAdder(final CommonOptions p0);
    
    RCountDownLatch getCountDownLatch(final String p0);
    
    RCountDownLatch getCountDownLatch(final CommonOptions p0);
    
    RBitSet getBitSet(final String p0);
    
    RBitSet getBitSet(final CommonOptions p0);
    
     <V> RBloomFilter<V> getBloomFilter(final String p0);
    
     <V> RBloomFilter<V> getBloomFilter(final String p0, final Codec p1);
    
     <V> RBloomFilter<V> getBloomFilter(final PlainOptions p0);
    
    RIdGenerator getIdGenerator(final String p0);
    
    RIdGenerator getIdGenerator(final CommonOptions p0);
    
    RFunction getFunction();
    
    RFunction getFunction(final Codec p0);
    
    RFunction getFunction(final OptionalOptions p0);
    
    RScript getScript();
    
    RScript getScript(final Codec p0);
    
    RScript getScript(final OptionalOptions p0);
    
    RScheduledExecutorService getExecutorService(final String p0);
    
    @Deprecated
    RScheduledExecutorService getExecutorService(final String p0, final ExecutorOptions p1);
    
    RScheduledExecutorService getExecutorService(final String p0, final Codec p1);
    
    @Deprecated
    RScheduledExecutorService getExecutorService(final String p0, final Codec p1, final ExecutorOptions p2);
    
    RScheduledExecutorService getExecutorService(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.ExecutorOptions p0);
    
    @Deprecated
    RRemoteService getRemoteService();
    
    @Deprecated
    RRemoteService getRemoteService(final Codec p0);
    
    RRemoteService getRemoteService(final String p0);
    
    RRemoteService getRemoteService(final String p0, final Codec p1);
    
    RRemoteService getRemoteService(final PlainOptions p0);
    
    RTransaction createTransaction(final TransactionOptions p0);
    
    RBatch createBatch(final BatchOptions p0);
    
    RBatch createBatch();
    
    RKeys getKeys();
    
    RKeys getKeys(final KeysOptions p0);
    
    RLiveObjectService getLiveObjectService();
    
    RLiveObjectService getLiveObjectService(final LiveObjectOptions p0);
    
    RClientSideCaching getClientSideCaching(final ClientSideCachingOptions p0);
    
    RedissonRxClient rxJava();
    
    RedissonReactiveClient reactive();
    
    void shutdown();
    
    void shutdown(final long p0, final long p1, final TimeUnit p2);
    
    Config getConfig();
    
     <T extends BaseRedisNodes> T getRedisNodes(final RedisNodes<T> p0);
    
    @Deprecated
    NodesGroup<Node> getNodesGroup();
    
    @Deprecated
    ClusterNodesGroup getClusterNodesGroup();
    
    boolean isShutdown();
    
    boolean isShuttingDown();
    
    String getId();
}
