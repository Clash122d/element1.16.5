// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingDequeReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonAtomicDouble;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicDoubleReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonListMultimapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonListMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetMultimapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonGeo;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RGeoReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchResult;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSearch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSearchReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonKeys;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeysReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonFuction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFunctionReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScript;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScriptReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBitSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBitSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLexSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonAtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicLongReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDequeReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueueReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonShardedTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RShardedTopicReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopicReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetMultimapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonListMultimapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheNativeReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.WriteBehindService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonHyperLogLog;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RHyperLogLogReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonJsonBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBucketReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucketReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonStream;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RStreamReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBatchReactive;

public class RedissonBatchReactive implements RBatchReactive
{
    private final EvictionScheduler evictionScheduler;
    private final CommandReactiveBatchService executorService;
    private final CommandReactiveExecutor commandExecutor;
    
    public RedissonBatchReactive(final EvictionScheduler evictionScheduler, final ConnectionManager connectionManager, final CommandReactiveExecutor commandExecutor, final BatchOptions options) {
        this.evictionScheduler = evictionScheduler;
        this.executorService = new CommandReactiveBatchService(connectionManager, commandExecutor, options);
        this.commandExecutor = commandExecutor;
    }
    
    @Override
    public <K, V> RStreamReactive<K, V> getStream(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonStream(this.executorService, name), RStreamReactive.class);
    }
    
    @Override
    public <K, V> RStreamReactive<K, V> getStream(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonStream(codec, this.executorService, name), RStreamReactive.class);
    }
    
    @Override
    public <V> RBucketReactive<V> getBucket(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonBucket(this.executorService, name), RBucketReactive.class);
    }
    
    @Override
    public <V> RBucketReactive<V> getBucket(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonBucket(codec, this.executorService, name), RBucketReactive.class);
    }
    
    @Override
    public <V> RJsonBucketReactive<V> getJsonBucket(final String name, final JsonCodec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonJsonBucket(codec, this.executorService, name), RJsonBucketReactive.class);
    }
    
    @Override
    public <V> RHyperLogLogReactive<V> getHyperLogLog(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonHyperLogLog(this.executorService, name), RHyperLogLogReactive.class);
    }
    
    @Override
    public <V> RHyperLogLogReactive<V> getHyperLogLog(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonHyperLogLog(codec, this.executorService, name), RHyperLogLogReactive.class);
    }
    
    @Override
    public <V> RListReactive<V> getList(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonList(this.executorService, name, null), new RedissonListReactive(this.executorService, name), RListReactive.class);
    }
    
    @Override
    public <V> RListReactive<V> getList(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonList(codec, this.executorService, name, null), new RedissonListReactive(codec, this.executorService, name), RListReactive.class);
    }
    
    @Override
    public <K, V> RMapReactive<K, V> getMap(final String name) {
        final RMap<K, V> map = new RedissonMap<K, V>(this.executorService, name, null, null, null);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapReactive((RMap<Object, Object>)map, this.executorService), RMapReactive.class);
    }
    
    @Override
    public <K, V> RMapReactive<K, V> getMap(final String name, final Codec codec) {
        final RedissonMap<K, V> map = new RedissonMap<K, V>(codec, this.executorService, name, null, null, null);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapReactive((RMap<Object, Object>)map, this.executorService), RMapReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheReactive<K, V> getMapCache(final String name, final Codec codec) {
        final RMapCache<K, V> map = new RedissonMapCache<K, V>(codec, this.evictionScheduler, this.executorService, name, null, null, null);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheReactive<K, V> getMapCache(final String name) {
        final RMapCache<K, V> map = new RedissonMapCache<K, V>(this.evictionScheduler, this.executorService, name, null, null, null);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final String name) {
        final RMap<K, V> map = new RedissonMapCacheNative<K, V>(this.executorService, name, null, null, null);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final String name, final Codec codec) {
        final RMap<K, V> map = new RedissonMapCacheNative<K, V>(codec, this.executorService, name, null, null, null);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheReactive<K, V> getListMultimapCacheNative(final String name) {
        final RListMultimap<K, V> map = new RedissonListMultimapCacheNative<K, V>(this.executorService, name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)map, this.executorService), RListMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheReactive<K, V> getListMultimapCacheNative(final String name, final Codec codec) {
        final RListMultimap<K, V> map = new RedissonListMultimapCacheNative<K, V>(codec, this.executorService, name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)map, this.executorService), RListMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCacheNative(final String name) {
        final RSetMultimap<K, V> map = new RedissonSetMultimapCacheNative<K, V>(this.executorService, name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)map, this.executorService, null), RSetMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCacheNative(final String name, final Codec codec) {
        final RSetMultimap<K, V> map = new RedissonSetMultimapCacheNative<K, V>(codec, this.executorService, name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)map, this.executorService, null), RSetMultimapCacheReactive.class);
    }
    
    @Override
    public <V> RSetReactive<V> getSet(final String name) {
        final RedissonSet<V> set = new RedissonSet<V>(this.executorService, name, null);
        return ReactiveProxyBuilder.create(this.executorService, set, new RedissonSetReactive((RSet<Object>)set, null), RSetReactive.class);
    }
    
    @Override
    public <V> RSetReactive<V> getSet(final String name, final Codec codec) {
        final RedissonSet<V> set = new RedissonSet<V>(codec, this.executorService, name, null);
        return ReactiveProxyBuilder.create(this.executorService, set, new RedissonSetReactive((RSet<Object>)set, null), RSetReactive.class);
    }
    
    @Override
    public RTopicReactive getTopic(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonTopic(this.executorService, name), RTopicReactive.class);
    }
    
    @Override
    public RTopicReactive getTopic(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonTopic(codec, this.executorService, name), RTopicReactive.class);
    }
    
    @Override
    public RShardedTopicReactive getShardedTopic(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonShardedTopic(this.executorService, name), RShardedTopicReactive.class);
    }
    
    @Override
    public RShardedTopicReactive getShardedTopic(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonShardedTopic(codec, this.executorService, name), RShardedTopicReactive.class);
    }
    
    @Override
    public <V> RQueueReactive<V> getQueue(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonQueue(this.executorService, name, null), new RedissonListReactive(this.executorService, name), RQueueReactive.class);
    }
    
    @Override
    public <V> RQueueReactive<V> getQueue(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonQueue(codec, this.executorService, name, null), new RedissonListReactive(codec, this.executorService, name), RQueueReactive.class);
    }
    
    @Override
    public <V> RBlockingQueueReactive<V> getBlockingQueue(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonBlockingQueue(this.executorService, name, null), new RedissonListReactive(this.executorService, name), RBlockingQueueReactive.class);
    }
    
    @Override
    public <V> RBlockingQueueReactive<V> getBlockingQueue(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonBlockingQueue(codec, this.executorService, name, null), new RedissonListReactive(codec, this.executorService, name), RBlockingQueueReactive.class);
    }
    
    @Override
    public <V> RDequeReactive<V> getDeque(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonDeque(this.executorService, name, null), new RedissonListReactive(this.executorService, name), RDequeReactive.class);
    }
    
    @Override
    public <V> RDequeReactive<V> getDeque(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonDeque(codec, this.executorService, name, null), new RedissonListReactive(codec, this.executorService, name), RDequeReactive.class);
    }
    
    @Override
    public RAtomicLongReactive getAtomicLong(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonAtomicLong(this.executorService, name), RAtomicLongReactive.class);
    }
    
    @Override
    public <V> RSetCacheReactive<V> getSetCache(final String name) {
        final RSetCache<V> set = new RedissonSetCache<V>(this.evictionScheduler, this.executorService, name, null);
        return ReactiveProxyBuilder.create(this.executorService, set, new RedissonSetCacheReactive((RSetCache<Object>)set, null), RSetCacheReactive.class);
    }
    
    @Override
    public <V> RSetCacheReactive<V> getSetCache(final String name, final Codec codec) {
        final RSetCache<V> set = new RedissonSetCache<V>(codec, this.evictionScheduler, this.executorService, name, null);
        return ReactiveProxyBuilder.create(this.executorService, set, new RedissonSetCacheReactive((RSetCache<Object>)set, null), RSetCacheReactive.class);
    }
    
    @Override
    public <V> RScoredSortedSetReactive<V> getScoredSortedSet(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonScoredSortedSet(this.executorService, name, null), new RedissonScoredSortedSetReactive(this.executorService, name), RScoredSortedSetReactive.class);
    }
    
    @Override
    public <V> RScoredSortedSetReactive<V> getScoredSortedSet(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonScoredSortedSet(codec, this.executorService, name, null), new RedissonScoredSortedSetReactive(codec, this.executorService, name), RScoredSortedSetReactive.class);
    }
    
    @Override
    public RLexSortedSetReactive getLexSortedSet(final String name) {
        final RedissonLexSortedSet set = new RedissonLexSortedSet(this.executorService, name, null);
        return ReactiveProxyBuilder.create(this.executorService, set, new RedissonLexSortedSetReactive(set), RLexSortedSetReactive.class);
    }
    
    @Override
    public RBitSetReactive getBitSet(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonBitSet(this.executorService, name), RBitSetReactive.class);
    }
    
    @Override
    public RScriptReactive getScript() {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonScript(this.executorService), RScriptReactive.class);
    }
    
    @Override
    public RScriptReactive getScript(final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonScript(this.executorService, codec), RScriptReactive.class);
    }
    
    @Override
    public RFunctionReactive getFunction() {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonFuction(this.executorService), RFunctionReactive.class);
    }
    
    @Override
    public RFunctionReactive getFunction(final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonFuction(this.executorService, codec), RFunctionReactive.class);
    }
    
    @Override
    public RKeysReactive getKeys() {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonKeys(this.executorService), new RedissonKeysReactive(this.executorService), RKeysReactive.class);
    }
    
    @Override
    public RSearchReactive getSearch() {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonSearch(this.executorService), RSearchReactive.class);
    }
    
    @Override
    public RSearchReactive getSearch(final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonSearch(codec, this.executorService), RSearchReactive.class);
    }
    
    @Override
    public Mono<BatchResult<?>> execute() {
        return this.commandExecutor.reactive(() -> this.executorService.executeAsync());
    }
    
    @Override
    public Mono<Void> discard() {
        return this.commandExecutor.reactive(() -> this.executorService.discardAsync());
    }
    
    @Override
    public <V> RGeoReactive<V> getGeo(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonGeo(this.executorService, name, null), new RedissonScoredSortedSetReactive(this.executorService, name), RGeoReactive.class);
    }
    
    @Override
    public <V> RGeoReactive<V> getGeo(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonGeo(codec, this.executorService, name, null), new RedissonScoredSortedSetReactive(codec, this.executorService, name), RGeoReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapReactive<K, V> getSetMultimap(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonSetMultimap(this.executorService, name), new RedissonSetMultimapReactive(this.executorService, name, null), RSetMultimapReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapReactive<K, V> getSetMultimap(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonSetMultimap(codec, this.executorService, name), new RedissonSetMultimapReactive(codec, this.executorService, name, null), RSetMultimapReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final String name) {
        final RSetMultimap<K, V> map = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, this.executorService, name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)map, this.executorService, null), RSetMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final String name, final Codec codec) {
        final RSetMultimap<K, V> map = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, codec, this.executorService, name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)map, this.executorService, null), RSetMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapReactive<K, V> getListMultimap(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonListMultimap(this.executorService, name), new RedissonListMultimapReactive(this.executorService, name), RListMultimapReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapReactive<K, V> getListMultimap(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonListMultimap(codec, this.executorService, name), new RedissonListMultimapReactive(codec, this.executorService, name), RListMultimapReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapReactive<K, V> getListMultimapCache(final String name) {
        final RListMultimap<K, V> map = new RedissonListMultimapCache<K, V>(this.evictionScheduler, this.executorService, name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)map, this.executorService), RListMultimapReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapReactive<K, V> getListMultimapCache(final String name, final Codec codec) {
        final RListMultimap<K, V> map = new RedissonListMultimapCache<K, V>(this.evictionScheduler, codec, this.executorService, name);
        return ReactiveProxyBuilder.create(this.executorService, map, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)map, this.executorService), RListMultimapReactive.class);
    }
    
    @Override
    public RAtomicDoubleReactive getAtomicDouble(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonAtomicDouble(this.executorService, name), RAtomicDoubleReactive.class);
    }
    
    @Override
    public <V> RBlockingDequeReactive<V> getBlockingDeque(final String name) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonBlockingDeque(this.executorService, name, null), new RedissonListReactive(this.executorService, name), RBlockingDequeReactive.class);
    }
    
    @Override
    public <V> RBlockingDequeReactive<V> getBlockingDeque(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.executorService, new RedissonBlockingDeque(codec, this.executorService, name, null), new RedissonListReactive(codec, this.executorService, name), RBlockingDequeReactive.class);
    }
}
