// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RStreamAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMultimapCacheAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RGeoAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMultimapAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCacheAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSearchAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeysAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFunctionAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScriptAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheNativeAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBitSetAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSetAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicDoubleAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicLongAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDequeAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingDequeAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueueAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RShardedTopicAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopicAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RHyperLogLogAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBucketAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucketAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBatch;

public class RedissonBatch implements RBatch
{
    private final EvictionScheduler evictionScheduler;
    private final CommandBatchService executorService;
    
    public RedissonBatch(final EvictionScheduler evictionScheduler, final CommandAsyncExecutor executor, final BatchOptions options) {
        this.executorService = executor.createCommandBatchService(options);
        this.evictionScheduler = evictionScheduler;
    }
    
    @Override
    public <V> RBucketAsync<V> getBucket(final String name) {
        return new RedissonBucket<V>(this.executorService, name);
    }
    
    @Override
    public <V> RBucketAsync<V> getBucket(final String name, final Codec codec) {
        return new RedissonBucket<V>(codec, this.executorService, name);
    }
    
    @Override
    public <V> RJsonBucketAsync<V> getJsonBucket(final String name, final JsonCodec codec) {
        return new RedissonJsonBucket<V>(codec, this.executorService, name);
    }
    
    @Override
    public <V> RHyperLogLogAsync<V> getHyperLogLog(final String name) {
        return new RedissonHyperLogLog<V>(this.executorService, name);
    }
    
    @Override
    public <V> RHyperLogLogAsync<V> getHyperLogLog(final String name, final Codec codec) {
        return new RedissonHyperLogLog<V>(codec, this.executorService, name);
    }
    
    @Override
    public <V> RListAsync<V> getList(final String name) {
        return new RedissonList<V>(this.executorService, name, null);
    }
    
    @Override
    public <V> RListAsync<V> getList(final String name, final Codec codec) {
        return new RedissonList<V>(codec, this.executorService, name, null);
    }
    
    @Override
    public <K, V> RMapAsync<K, V> getMap(final String name) {
        return new RedissonMap<K, V>(this.executorService, name, null, null, null);
    }
    
    @Override
    public <K, V> RMapAsync<K, V> getMap(final String name, final Codec codec) {
        return new RedissonMap<K, V>(codec, this.executorService, name, null, null, null);
    }
    
    @Override
    public <V> RSetAsync<V> getSet(final String name) {
        return new RedissonSet<V>(this.executorService, name, null);
    }
    
    @Override
    public <V> RSetAsync<V> getSet(final String name, final Codec codec) {
        return new RedissonSet<V>(codec, this.executorService, name, null);
    }
    
    @Override
    public RTopicAsync getTopic(final String name) {
        return new RedissonTopic(this.executorService, name);
    }
    
    @Override
    public RTopicAsync getTopic(final String name, final Codec codec) {
        return new RedissonTopic(codec, this.executorService, name);
    }
    
    @Override
    public RShardedTopicAsync getShardedTopic(final String name) {
        return new RedissonShardedTopic(this.executorService, name);
    }
    
    @Override
    public RShardedTopicAsync getShardedTopic(final String name, final Codec codec) {
        return new RedissonShardedTopic(codec, this.executorService, name);
    }
    
    @Override
    public <V> RQueueAsync<V> getQueue(final String name) {
        return new RedissonQueue<V>(this.executorService, name, null);
    }
    
    @Override
    public <V> RQueueAsync<V> getQueue(final String name, final Codec codec) {
        return new RedissonQueue<V>(codec, this.executorService, name, null);
    }
    
    @Override
    public <V> RBlockingQueueAsync<V> getBlockingQueue(final String name) {
        return new RedissonBlockingQueue<V>(this.executorService, name, null);
    }
    
    @Override
    public <V> RBlockingQueueAsync<V> getBlockingQueue(final String name, final Codec codec) {
        return new RedissonBlockingQueue<V>(codec, this.executorService, name, null);
    }
    
    @Override
    public <V> RBlockingDequeAsync<V> getBlockingDeque(final String name) {
        return new RedissonBlockingDeque<V>(this.executorService, name, null);
    }
    
    @Override
    public <V> RBlockingDequeAsync<V> getBlockingDeque(final String name, final Codec codec) {
        return new RedissonBlockingDeque<V>(codec, this.executorService, name, null);
    }
    
    @Override
    public <V> RDequeAsync<V> getDeque(final String name) {
        return new RedissonDeque<V>(this.executorService, name, null);
    }
    
    @Override
    public <V> RDequeAsync<V> getDeque(final String name, final Codec codec) {
        return new RedissonDeque<V>(codec, this.executorService, name, null);
    }
    
    @Override
    public RAtomicLongAsync getAtomicLong(final String name) {
        return new RedissonAtomicLong(this.executorService, name);
    }
    
    @Override
    public RAtomicDoubleAsync getAtomicDouble(final String name) {
        return new RedissonAtomicDouble(this.executorService, name);
    }
    
    @Override
    public <V> RScoredSortedSetAsync<V> getScoredSortedSet(final String name) {
        return new RedissonScoredSortedSet<V>(this.executorService, name, null);
    }
    
    @Override
    public <V> RScoredSortedSetAsync<V> getScoredSortedSet(final String name, final Codec codec) {
        return new RedissonScoredSortedSet<V>(codec, this.executorService, name, null);
    }
    
    @Override
    public RLexSortedSetAsync getLexSortedSet(final String name) {
        return new RedissonLexSortedSet(this.executorService, name, null);
    }
    
    @Override
    public RBitSetAsync getBitSet(final String name) {
        return new RedissonBitSet(this.executorService, name);
    }
    
    @Override
    public <K, V> RMapCacheAsync<K, V> getMapCache(final String name, final Codec codec) {
        return new RedissonMapCache<K, V>(codec, this.evictionScheduler, this.executorService, name, null, null, null);
    }
    
    @Override
    public <K, V> RMapCacheAsync<K, V> getMapCache(final String name) {
        return new RedissonMapCache<K, V>(this.evictionScheduler, this.executorService, name, null, null, null);
    }
    
    @Override
    public <K, V> RMapCacheNativeAsync<K, V> getMapCacheNative(final String name) {
        return new RedissonMapCacheNative<K, V>(this.executorService, name, null, null, null);
    }
    
    @Override
    public <K, V> RMapCacheNativeAsync<K, V> getMapCacheNative(final String name, final Codec codec) {
        return new RedissonMapCacheNative<K, V>(codec, this.executorService, name, null, null, null);
    }
    
    @Override
    public RScriptAsync getScript() {
        return new RedissonScript(this.executorService);
    }
    
    @Override
    public RScriptAsync getScript(final Codec codec) {
        return new RedissonScript(this.executorService, codec);
    }
    
    @Override
    public RFunctionAsync getFunction() {
        return new RedissonFuction(this.executorService);
    }
    
    @Override
    public RFunctionAsync getFunction(final Codec codec) {
        return new RedissonFuction(this.executorService, codec);
    }
    
    @Override
    public RKeysAsync getKeys() {
        return new RedissonKeys(this.executorService);
    }
    
    @Override
    public RSearchAsync getSearch() {
        return new RedissonSearch(this.executorService);
    }
    
    @Override
    public RSearchAsync getSearch(final Codec codec) {
        return new RedissonSearch(codec, this.executorService);
    }
    
    @Override
    public <V> RSetCacheAsync<V> getSetCache(final String name) {
        return new RedissonSetCache<V>(this.evictionScheduler, this.executorService, name, null);
    }
    
    @Override
    public <V> RSetCacheAsync<V> getSetCache(final String name, final Codec codec) {
        return new RedissonSetCache<V>(codec, this.evictionScheduler, this.executorService, name, null);
    }
    
    @Override
    public BatchResult<?> execute() {
        return this.executorService.execute();
    }
    
    @Override
    public RFuture<BatchResult<?>> executeAsync() {
        return this.executorService.executeAsync();
    }
    
    @Override
    public void discard() {
        this.executorService.discard();
    }
    
    @Override
    public RFuture<Void> discardAsync() {
        return this.executorService.discardAsync();
    }
    
    @Override
    public <K, V> RMultimapAsync<K, V> getSetMultimap(final String name) {
        return new RedissonSetMultimap<K, V>(this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapAsync<K, V> getSetMultimap(final String name, final Codec codec) {
        return new RedissonSetMultimap<K, V>(codec, this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapAsync<K, V> getListMultimap(final String name) {
        return new RedissonListMultimap<K, V>(this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapAsync<K, V> getListMultimap(final String name, final Codec codec) {
        return new RedissonListMultimap<K, V>(codec, this.executorService, name);
    }
    
    @Override
    public <V> RGeoAsync<V> getGeo(final String name) {
        return new RedissonGeo<V>(this.executorService, name, null);
    }
    
    @Override
    public <V> RGeoAsync<V> getGeo(final String name, final Codec codec) {
        return new RedissonGeo<V>(codec, this.executorService, name, null);
    }
    
    @Override
    public <K, V> RMultimapCacheAsync<K, V> getSetMultimapCache(final String name) {
        return new RedissonSetMultimapCache<K, V>(this.evictionScheduler, this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapCacheAsync<K, V> getSetMultimapCache(final String name, final Codec codec) {
        return new RedissonSetMultimapCache<K, V>(this.evictionScheduler, codec, this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapCacheAsync<K, V> getListMultimapCache(final String name) {
        return new RedissonListMultimapCache<K, V>(this.evictionScheduler, this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapCacheAsync<K, V> getListMultimapCache(final String name, final Codec codec) {
        return new RedissonListMultimapCache<K, V>(this.evictionScheduler, codec, this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapCacheAsync<K, V> getListMultimapCacheNative(final String name) {
        return new RedissonListMultimapCacheNative<K, V>(this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapCacheAsync<K, V> getListMultimapCacheNative(final String name, final Codec codec) {
        return new RedissonListMultimapCacheNative<K, V>(codec, this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapCacheAsync<K, V> getSetMultimapCacheNative(final String name) {
        return new RedissonSetMultimapCacheNative<K, V>(this.executorService, name);
    }
    
    @Override
    public <K, V> RMultimapCacheAsync<K, V> getSetMultimapCacheNative(final String name, final Codec codec) {
        return new RedissonSetMultimapCacheNative<K, V>(codec, this.executorService, name);
    }
    
    @Override
    public <K, V> RStreamAsync<K, V> getStream(final String name) {
        return new RedissonStream<K, V>(this.executorService, name);
    }
    
    @Override
    public <K, V> RStreamAsync<K, V> getStream(final String name, final Codec codec) {
        return new RedissonStream<K, V>(codec, this.executorService, name);
    }
}
