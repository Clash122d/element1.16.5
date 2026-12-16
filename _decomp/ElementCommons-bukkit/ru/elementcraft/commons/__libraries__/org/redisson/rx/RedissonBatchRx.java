// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingDequeRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonAtomicDouble;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicDoubleRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonListMultimapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonListMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetMultimapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonGeo;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RGeoRx;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchResult;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSearch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSearchRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonKeys;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeysRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonFuction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFunctionRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScript;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScriptRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBitSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBitSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLexSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonAtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicLongRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDequeRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueueRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonShardedTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RShardedTopicRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopicRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonRxClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetMultimapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonListMultimapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheNativeRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.WriteBehindService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.BaseRedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonHyperLogLog;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RHyperLogLogRx;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonJsonBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBucketRx;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucketRx;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonStream;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RStreamRx;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBatchRx;

public class RedissonBatchRx implements RBatchRx
{
    private final EvictionScheduler evictionScheduler;
    private final CommandRxBatchService executorService;
    private final CommandRxExecutor commandExecutor;
    
    public RedissonBatchRx(final EvictionScheduler evictionScheduler, final ConnectionManager connectionManager, final CommandRxExecutor commandExecutor, final BatchOptions options) {
        this.evictionScheduler = evictionScheduler;
        this.executorService = new CommandRxBatchService(connectionManager, commandExecutor, options);
        this.commandExecutor = commandExecutor;
    }
    
    @Override
    public <K, V> RStreamRx<K, V> getStream(final String name) {
        return RxProxyBuilder.create(this.executorService, new RedissonStream(this.executorService, name), RStreamRx.class);
    }
    
    @Override
    public <K, V> RStreamRx<K, V> getStream(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.executorService, new RedissonStream(codec, this.executorService, name), RStreamRx.class);
    }
    
    @Override
    public <V> RBucketRx<V> getBucket(final String name) {
        return RxProxyBuilder.create(this.executorService, new RedissonBucket(this.executorService, name), RBucketRx.class);
    }
    
    @Override
    public <V> RBucketRx<V> getBucket(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.executorService, new RedissonBucket(codec, this.executorService, name), RBucketRx.class);
    }
    
    @Override
    public <V> RJsonBucketRx<V> getJsonBucket(final String name, final JsonCodec codec) {
        return RxProxyBuilder.create(this.executorService, new RedissonJsonBucket(codec, this.executorService, name), RJsonBucketRx.class);
    }
    
    @Override
    public <V> RHyperLogLogRx<V> getHyperLogLog(final String name) {
        return RxProxyBuilder.create(this.executorService, new RedissonHyperLogLog(this.executorService, name), RHyperLogLogRx.class);
    }
    
    @Override
    public <V> RHyperLogLogRx<V> getHyperLogLog(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.executorService, new RedissonHyperLogLog(codec, this.executorService, name), RHyperLogLogRx.class);
    }
    
    @Override
    public <V> RListRx<V> getList(final String name) {
        final RedissonList<V> list = new RedissonList<V>(this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, list, new RedissonListRx((BaseRedissonList<Object>)list), RListRx.class);
    }
    
    @Override
    public <V> RListRx<V> getList(final String name, final Codec codec) {
        final RedissonList<V> list = new RedissonList<V>(codec, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, list, new RedissonListRx((BaseRedissonList<Object>)list), RListRx.class);
    }
    
    @Override
    public <K, V> RMapRx<K, V> getMap(final String name) {
        final RedissonMap<K, V> map = new RedissonMap<K, V>(this.executorService, name, null, null, null);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapRx((RMap<Object, Object>)map, null), RMapRx.class);
    }
    
    @Override
    public <K, V> RMapRx<K, V> getMap(final String name, final Codec codec) {
        final RedissonMap<K, V> map = new RedissonMap<K, V>(codec, this.executorService, name, null, null, null);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapRx((RMap<Object, Object>)map, null), RMapRx.class);
    }
    
    @Override
    public <K, V> RMapCacheRx<K, V> getMapCache(final String name, final Codec codec) {
        final RMapCache<K, V> map = new RedissonMapCache<K, V>(codec, this.evictionScheduler, this.executorService, name, null, null, null);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheRx.class);
    }
    
    @Override
    public <K, V> RMapCacheRx<K, V> getMapCache(final String name) {
        final RMapCache<K, V> map = new RedissonMapCache<K, V>(this.evictionScheduler, this.executorService, name, null, null, null);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheRx.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final String name) {
        final RMap<K, V> map = new RedissonMapCacheNative<K, V>(this.executorService, name, null, null, null);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final String name, final Codec codec) {
        final RMap<K, V> map = new RedissonMapCacheNative<K, V>(codec, this.executorService, name, null, null, null);
        return RxProxyBuilder.create(this.executorService, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheRx<K, V> getListMultimapCacheNative(final String name) {
        final RListMultimap<K, V> listMultimap = new RedissonListMultimapCacheNative<K, V>(this.executorService, name);
        return RxProxyBuilder.create(this.executorService, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.executorService), RListMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheRx<K, V> getListMultimapCacheNative(final String name, final Codec codec) {
        final RListMultimap<K, V> listMultimap = new RedissonListMultimapCacheNative<K, V>(codec, this.executorService, name);
        return RxProxyBuilder.create(this.executorService, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.executorService), RListMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCacheNative(final String name) {
        final RSetMultimap<K, V> setMultimap = new RedissonSetMultimapCacheNative<K, V>(this.executorService, name);
        return RxProxyBuilder.create(this.executorService, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.executorService, null), RSetMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCacheNative(final String name, final Codec codec) {
        final RSetMultimap<K, V> setMultimap = new RedissonSetMultimapCacheNative<K, V>(codec, this.executorService, name);
        return RxProxyBuilder.create(this.executorService, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.executorService, null), RSetMultimapCacheRx.class);
    }
    
    @Override
    public <V> RSetRx<V> getSet(final String name) {
        final RedissonSet<V> set = new RedissonSet<V>(this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, set, new RedissonSetRx((RSet<Object>)set, null), RSetRx.class);
    }
    
    @Override
    public <V> RSetRx<V> getSet(final String name, final Codec codec) {
        final RedissonSet<V> set = new RedissonSet<V>(codec, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, set, new RedissonSetRx((RSet<Object>)set, null), RSetRx.class);
    }
    
    @Override
    public RTopicRx getTopic(final String name) {
        return RxProxyBuilder.create(this.executorService, new RedissonTopic(this.executorService, name), RTopicRx.class);
    }
    
    @Override
    public RTopicRx getTopic(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.executorService, new RedissonTopic(codec, this.executorService, name), RTopicRx.class);
    }
    
    @Override
    public RShardedTopicRx getShardedTopic(final String name) {
        return RxProxyBuilder.create(this.executorService, new RedissonShardedTopic(this.executorService, name), RShardedTopicRx.class);
    }
    
    @Override
    public RShardedTopicRx getShardedTopic(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.executorService, new RedissonShardedTopic(codec, this.executorService, name), RShardedTopicRx.class);
    }
    
    @Override
    public <V> RQueueRx<V> getQueue(final String name) {
        final RedissonQueue<V> queue = new RedissonQueue<V>(this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, queue, new RedissonListRx((BaseRedissonList<Object>)queue), RQueueRx.class);
    }
    
    @Override
    public <V> RQueueRx<V> getQueue(final String name, final Codec codec) {
        final RedissonQueue<V> queue = new RedissonQueue<V>(codec, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, queue, new RedissonListRx((BaseRedissonList<Object>)queue), RQueueRx.class);
    }
    
    @Override
    public <V> RBlockingQueueRx<V> getBlockingQueue(final String name) {
        final RedissonBlockingQueue<V> queue = new RedissonBlockingQueue<V>(this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, queue, new RedissonListRx((BaseRedissonList<Object>)queue), RBlockingQueueRx.class);
    }
    
    @Override
    public <V> RBlockingQueueRx<V> getBlockingQueue(final String name, final Codec codec) {
        final RedissonBlockingQueue<V> queue = new RedissonBlockingQueue<V>(codec, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, queue, new RedissonListRx((BaseRedissonList<Object>)queue), RBlockingQueueRx.class);
    }
    
    @Override
    public <V> RDequeRx<V> getDeque(final String name) {
        final RedissonDeque<V> deque = new RedissonDeque<V>(this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, deque, new RedissonListRx((BaseRedissonList<Object>)deque), RDequeRx.class);
    }
    
    @Override
    public <V> RDequeRx<V> getDeque(final String name, final Codec codec) {
        final RedissonDeque<V> deque = new RedissonDeque<V>(codec, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, deque, new RedissonListRx((BaseRedissonList<Object>)deque), RDequeRx.class);
    }
    
    @Override
    public RAtomicLongRx getAtomicLong(final String name) {
        return RxProxyBuilder.create(this.executorService, new RedissonAtomicLong(this.executorService, name), RAtomicLongRx.class);
    }
    
    @Override
    public <V> RSetCacheRx<V> getSetCache(final String name) {
        final RSetCache<V> set = new RedissonSetCache<V>(this.evictionScheduler, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, set, new RedissonSetCacheRx((RSetCache<Object>)set, null), RSetCacheRx.class);
    }
    
    @Override
    public <V> RSetCacheRx<V> getSetCache(final String name, final Codec codec) {
        final RSetCache<V> set = new RedissonSetCache<V>(codec, this.evictionScheduler, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, set, new RedissonSetCacheRx((RSetCache<Object>)set, null), RSetCacheRx.class);
    }
    
    @Override
    public <V> RScoredSortedSetRx<V> getScoredSortedSet(final String name) {
        final RedissonScoredSortedSet<V> set = new RedissonScoredSortedSet<V>(this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, set, new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)set), RScoredSortedSetRx.class);
    }
    
    @Override
    public <V> RScoredSortedSetRx<V> getScoredSortedSet(final String name, final Codec codec) {
        final RedissonScoredSortedSet<V> set = new RedissonScoredSortedSet<V>(codec, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, set, new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)set), RScoredSortedSetRx.class);
    }
    
    @Override
    public RLexSortedSetRx getLexSortedSet(final String name) {
        final RedissonLexSortedSet set = new RedissonLexSortedSet(this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, set, new RedissonLexSortedSetRx(set), RLexSortedSetRx.class);
    }
    
    @Override
    public RBitSetRx getBitSet(final String name) {
        return RxProxyBuilder.create(this.executorService, new RedissonBitSet(this.executorService, name), RBitSetRx.class);
    }
    
    @Override
    public RScriptRx getScript() {
        return RxProxyBuilder.create(this.executorService, new RedissonScript(this.executorService), RScriptRx.class);
    }
    
    @Override
    public RScriptRx getScript(final Codec codec) {
        return RxProxyBuilder.create(this.executorService, new RedissonScript(this.executorService, codec), RScriptRx.class);
    }
    
    @Override
    public RFunctionRx getFunction() {
        return RxProxyBuilder.create(this.executorService, new RedissonFuction(this.executorService), RFunctionRx.class);
    }
    
    @Override
    public RFunctionRx getFunction(final Codec codec) {
        return RxProxyBuilder.create(this.executorService, new RedissonFuction(this.executorService, codec), RFunctionRx.class);
    }
    
    @Override
    public RKeysRx getKeys() {
        return RxProxyBuilder.create(this.executorService, new RedissonKeys(this.executorService), new RedissonKeysRx(this.executorService), RKeysRx.class);
    }
    
    @Override
    public RSearchRx getSearch() {
        return RxProxyBuilder.create(this.executorService, new RedissonSearch(this.executorService), RSearchRx.class);
    }
    
    @Override
    public RSearchRx getSearch(final Codec codec) {
        return RxProxyBuilder.create(this.executorService, new RedissonSearch(codec, this.executorService), RSearchRx.class);
    }
    
    @Override
    public Maybe<BatchResult<?>> execute() {
        return this.commandExecutor.flowable(() -> this.executorService.executeAsync()).singleElement();
    }
    
    @Override
    public Completable discard() {
        return this.commandExecutor.flowable(() -> this.executorService.discardAsync()).ignoreElements();
    }
    
    @Override
    public <V> RGeoRx<V> getGeo(final String name) {
        final RedissonGeo<V> geo = new RedissonGeo<V>(this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, geo, new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)geo), RGeoRx.class);
    }
    
    @Override
    public <V> RGeoRx<V> getGeo(final String name, final Codec codec) {
        final RedissonGeo<V> geo = new RedissonGeo<V>(codec, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, geo, new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)geo), RGeoRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapRx<K, V> getSetMultimap(final String name) {
        final RedissonSetMultimap<K, V> setMultimap = new RedissonSetMultimap<K, V>(this.executorService, name);
        return RxProxyBuilder.create(this.executorService, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.executorService, null), RSetMultimapRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapRx<K, V> getSetMultimap(final String name, final Codec codec) {
        final RedissonSetMultimap<K, V> setMultimap = new RedissonSetMultimap<K, V>(codec, this.executorService, name);
        return RxProxyBuilder.create(this.executorService, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.executorService, null), RSetMultimapRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final String name) {
        final RSetMultimap<K, V> setMultimap = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, this.executorService, name);
        return RxProxyBuilder.create(this.executorService, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.executorService, null), RSetMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final String name, final Codec codec) {
        final RSetMultimap<K, V> setMultimap = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, codec, this.executorService, name);
        return RxProxyBuilder.create(this.executorService, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.executorService, null), RSetMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RListMultimapRx<K, V> getListMultimap(final String name) {
        final RedissonListMultimap<K, V> listMultimap = new RedissonListMultimap<K, V>(this.executorService, name);
        return RxProxyBuilder.create(this.executorService, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.executorService), RListMultimapRx.class);
    }
    
    @Override
    public <K, V> RListMultimapRx<K, V> getListMultimap(final String name, final Codec codec) {
        final RedissonListMultimap<K, V> listMultimap = new RedissonListMultimap<K, V>(codec, this.executorService, name);
        return RxProxyBuilder.create(this.executorService, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.executorService), RListMultimapRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final String name) {
        final RedissonListMultimapCache<K, V> listMultimap = new RedissonListMultimapCache<K, V>(this.evictionScheduler, this.executorService, name);
        return RxProxyBuilder.create(this.executorService, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.executorService), RListMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final String name, final Codec codec) {
        final RedissonListMultimapCache<K, V> listMultimap = new RedissonListMultimapCache<K, V>(this.evictionScheduler, codec, this.executorService, name);
        return RxProxyBuilder.create(this.executorService, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.executorService), RListMultimapCacheRx.class);
    }
    
    @Override
    public RAtomicDoubleRx getAtomicDouble(final String name) {
        return RxProxyBuilder.create(this.executorService, new RedissonAtomicDouble(this.executorService, name), RAtomicDoubleRx.class);
    }
    
    @Override
    public <V> RBlockingDequeRx<V> getBlockingDeque(final String name) {
        final RedissonBlockingDeque<V> deque = new RedissonBlockingDeque<V>(this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, deque, new RedissonListRx((BaseRedissonList<Object>)deque), RBlockingDequeRx.class);
    }
    
    @Override
    public <V> RBlockingDequeRx<V> getBlockingDeque(final String name, final Codec codec) {
        final RedissonBlockingDeque<V> deque = new RedissonBlockingDeque<V>(codec, this.executorService, name, null);
        return RxProxyBuilder.create(this.executorService, deque, new RedissonListRx((BaseRedissonList<Object>)deque), RBlockingDequeRx.class);
    }
}
