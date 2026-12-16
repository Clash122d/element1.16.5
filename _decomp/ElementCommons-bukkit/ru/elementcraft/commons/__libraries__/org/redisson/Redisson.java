// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RPriorityDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPriorityBlockingDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPriorityBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPriorityQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ClusterNodesGroup;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Node;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodesGroup;
import ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedissonMasterSlaveNodes;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisMasterSlave;
import ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedissonSentinelMasterSlaveNodes;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSentinelMasterSlave;
import ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedissonClusterNodes;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisCluster;
import ru.elementcraft.commons.__libraries__.org.redisson.redisnode.RedissonSingleNode;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSingle;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.BaseRedisNodes;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisNodes;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RClientSideCaching;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ClientSideCachingOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.LiveObjectParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.LiveObjectOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLiveObjectService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransaction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransaction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TransactionOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeys;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RIdGenerator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBloomFilter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBitSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCountDownLatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicDouble;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDoubleAdder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLongAdder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDeque;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBoundedBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRingBuffer;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransferQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDelayedQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PatternTopicParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PatternTopicOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPatternTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReliableTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RShardedTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRemoteService;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ExecutorParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ExecutorOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScheduledExecutorService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScript;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFunction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFencedLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LockOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapCacheParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.LocalCachedMapParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLocalCachedMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LocalCachedMapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLocalCachedMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LocalCachedMapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RHyperLogLog;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBuckets;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.JsonBucketParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.JsonBucketOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBuckets;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRateLimiter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RGeo;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.CommonParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.CommonOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBinaryStream;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.OptionalParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.OptionalOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSearch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RStream;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ObjectParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PlainParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PlainOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTimeSeries;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonRxClient;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.org.redisson.renewal.LockRenewalScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;

public final class Redisson implements RedissonClient
{
    private final EvictionScheduler evictionScheduler;
    private final WriteBehindService writeBehindService;
    private final ConnectionManager connectionManager;
    private final CommandAsyncExecutor commandExecutor;
    private final ConcurrentMap<Class<?>, Class<?>> liveObjectClassCache;
    private final Config config;
    
    Redisson(final Config config) {
        this.liveObjectClassCache = new ConcurrentHashMap<Class<?>, Class<?>>();
        Version.logVersion();
        this.config = config;
        final Config configCopy = new Config(config);
        this.connectionManager = ConnectionManager.create(configCopy);
        RedissonObjectBuilder objectBuilder = null;
        if (config.isReferenceEnabled()) {
            objectBuilder = new RedissonObjectBuilder(this);
        }
        this.commandExecutor = this.connectionManager.createCommandExecutor(objectBuilder, RedissonObjectBuilder.ReferenceType.DEFAULT);
        this.evictionScheduler = new EvictionScheduler(this.commandExecutor);
        this.writeBehindService = new WriteBehindService(this.commandExecutor);
        this.connectionManager.getServiceManager().register(new LockRenewalScheduler(this.commandExecutor));
    }
    
    public EvictionScheduler getEvictionScheduler() {
        return this.evictionScheduler;
    }
    
    public CommandAsyncExecutor getCommandExecutor() {
        return this.commandExecutor;
    }
    
    public ServiceManager getServiceManager() {
        return this.connectionManager.getServiceManager();
    }
    
    public static RedissonClient create() {
        final Config config = new Config();
        config.useSingleServer().setAddress("redis://127.0.0.1:6379");
        return create(config);
    }
    
    public static RedissonClient create(final Config config) {
        return new Redisson(config);
    }
    
    @Deprecated
    public static RedissonRxClient createRx() {
        final Config config = new Config();
        config.useSingleServer().setAddress("redis://127.0.0.1:6379");
        return createRx(config);
    }
    
    @Deprecated
    public static RedissonRxClient createRx(final Config config) {
        final RedissonClient redisson = create(config);
        return redisson.rxJava();
    }
    
    @Override
    public RedissonRxClient rxJava() {
        return new RedissonRx(this.connectionManager, this.evictionScheduler, this.writeBehindService);
    }
    
    @Deprecated
    public static RedissonReactiveClient createReactive() {
        final Config config = new Config();
        config.useSingleServer().setAddress("redis://127.0.0.1:6379");
        return createReactive(config);
    }
    
    @Deprecated
    public static RedissonReactiveClient createReactive(final Config config) {
        final RedissonClient redisson = create(config);
        return redisson.reactive();
    }
    
    @Override
    public RedissonReactiveClient reactive() {
        return new RedissonReactive(this.connectionManager, this.evictionScheduler, this.writeBehindService);
    }
    
    @Override
    public <V, L> RTimeSeries<V, L> getTimeSeries(final String name) {
        return new RedissonTimeSeries<V, L>(this.evictionScheduler, this.commandExecutor, name);
    }
    
    @Override
    public <V, L> RTimeSeries<V, L> getTimeSeries(final String name, final Codec codec) {
        return new RedissonTimeSeries<V, L>(codec, this.evictionScheduler, this.commandExecutor, name);
    }
    
    @Override
    public <V, L> RTimeSeries<V, L> getTimeSeries(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonTimeSeries<V, L>((Codec)params.getCodec(), this.evictionScheduler, this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <K, V> RStream<K, V> getStream(final String name) {
        return new RedissonStream<K, V>(this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RStream<K, V> getStream(final String name, final Codec codec) {
        return new RedissonStream<K, V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RStream<K, V> getStream(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonStream<K, V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RSearch getSearch() {
        return new RedissonSearch(null, this.commandExecutor);
    }
    
    @Override
    public RSearch getSearch(final Codec codec) {
        return new RedissonSearch(codec, this.commandExecutor);
    }
    
    @Override
    public RSearch getSearch(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        return new RedissonSearch((Codec)params.getCodec(), this.commandExecutor.copy(params));
    }
    
    @Override
    public RBinaryStream getBinaryStream(final String name) {
        return new RedissonBinaryStream(this.commandExecutor, name);
    }
    
    @Override
    public RBinaryStream getBinaryStream(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonBinaryStream(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <V> RGeo<V> getGeo(final String name) {
        return new RedissonGeo<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RGeo<V> getGeo(final String name, final Codec codec) {
        return new RedissonGeo<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RGeo<V> getGeo(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonGeo<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RBucket<V> getBucket(final String name) {
        return new RedissonBucket<V>(this.commandExecutor, name);
    }
    
    @Override
    public RRateLimiter getRateLimiter(final String name) {
        return new RedissonRateLimiter(this.commandExecutor, name);
    }
    
    @Override
    public RRateLimiter getRateLimiter(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonRateLimiter(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <V> RBucket<V> getBucket(final String name, final Codec codec) {
        return new RedissonBucket<V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <V> RBucket<V> getBucket(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonBucket<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RBuckets getBuckets() {
        return new RedissonBuckets(this.commandExecutor);
    }
    
    @Override
    public RBuckets getBuckets(final Codec codec) {
        return new RedissonBuckets(codec, this.commandExecutor);
    }
    
    @Override
    public RBuckets getBuckets(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        return new RedissonBuckets((Codec)params.getCodec(), this.commandExecutor.copy(params));
    }
    
    @Override
    public <V> RJsonBucket<V> getJsonBucket(final String name, final JsonCodec codec) {
        return new RedissonJsonBucket<V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <V> RJsonBucket<V> getJsonBucket(final JsonBucketOptions<V> options) {
        final JsonBucketParams<V> params = (JsonBucketParams)options;
        return new RedissonJsonBucket<V>((JsonCodec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RJsonBuckets getJsonBuckets(final JsonCodec codec) {
        return new RedissonJsonBuckets(codec, this.commandExecutor);
    }
    
    @Override
    public <V> RHyperLogLog<V> getHyperLogLog(final String name) {
        return new RedissonHyperLogLog<V>(this.commandExecutor, name);
    }
    
    @Override
    public <V> RHyperLogLog<V> getHyperLogLog(final String name, final Codec codec) {
        return new RedissonHyperLogLog<V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <V> RHyperLogLog<V> getHyperLogLog(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonHyperLogLog<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <V> RList<V> getList(final String name) {
        return new RedissonList<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RList<V> getList(final String name, final Codec codec) {
        return new RedissonList<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RList<V> getList(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonList<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <K, V> RListMultimap<K, V> getListMultimap(final String name) {
        return new RedissonListMultimap<K, V>(this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RListMultimap<K, V> getListMultimap(final String name, final Codec codec) {
        return new RedissonListMultimap<K, V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RListMultimap<K, V> getListMultimap(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonListMultimap<K, V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <K, V> RLocalCachedMapCache<K, V> getLocalCachedMapCache(final String name, final LocalCachedMapCacheOptions<K, V> options) {
        throw new UnsupportedOperationException("This feature is implemented in the Redisson PRO version. Visit https://redisson.pro");
    }
    
    @Override
    public <K, V> RLocalCachedMapCache<K, V> getLocalCachedMapCache(final String name, final Codec codec, final LocalCachedMapCacheOptions<K, V> options) {
        throw new UnsupportedOperationException("This feature is implemented in the Redisson PRO version. Visit https://redisson.pro");
    }
    
    @Override
    public <K, V> RLocalCachedMap<K, V> getLocalCachedMap(final String name, final LocalCachedMapOptions<K, V> options) {
        return this.getLocalCachedMap(name, null, options);
    }
    
    @Override
    public <K, V> RLocalCachedMap<K, V> getLocalCachedMap(final String name, final Codec codec, final LocalCachedMapOptions<K, V> options) {
        return new RedissonLocalCachedMap<K, V>(codec, this.commandExecutor, name, options, this.evictionScheduler, this, this.writeBehindService);
    }
    
    @Override
    public <K, V> RLocalCachedMap<K, V> getLocalCachedMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.LocalCachedMapOptions<K, V> options) {
        final LocalCachedMapParams<K, V> params = (LocalCachedMapParams)options;
        final LocalCachedMapOptions<K, V> ops = LocalCachedMapOptions.defaults().cacheProvider(LocalCachedMapOptions.CacheProvider.valueOf(params.getCacheProvider().toString())).cacheSize(params.getCacheSize()).storeMode(LocalCachedMapOptions.StoreMode.valueOf(params.getStoreMode().toString())).evictionPolicy(LocalCachedMapOptions.EvictionPolicy.valueOf(params.getEvictionPolicy().toString())).maxIdle(params.getMaxIdleInMillis()).loader(params.getLoader()).loaderAsync(params.getLoaderAsync()).reconnectionStrategy(LocalCachedMapOptions.ReconnectionStrategy.valueOf(params.getReconnectionStrategy().toString())).storeCacheMiss(params.isStoreCacheMiss()).timeToLive(params.getTimeToLiveInMillis()).syncStrategy(LocalCachedMapOptions.SyncStrategy.valueOf(params.getSyncStrategy().toString())).useObjectAsCacheKey(params.isUseObjectAsCacheKey()).useTopicPattern(params.isUseTopicPattern()).expirationEventPolicy(LocalCachedMapOptions.ExpirationEventPolicy.valueOf(params.getExpirationEventPolicy().toString())).writer(params.getWriter()).writerAsync(params.getWriterAsync()).writeBehindDelay(params.getWriteBehindDelay()).writeBehindBatchSize(params.getWriteBehindBatchSize()).writerRetryInterval(Duration.ofMillis(params.getWriteRetryInterval()));
        if (params.getWriteMode() != null) {
            ops.writeMode(MapOptions.WriteMode.valueOf(params.getWriteMode().toString()));
        }
        if (params.getWriteRetryAttempts() > 0) {
            ops.writerRetryAttempts(params.getWriteRetryAttempts());
        }
        return new RedissonLocalCachedMap<K, V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), ops, this.evictionScheduler, this, this.writeBehindService);
    }
    
    @Override
    public <K, V> RMap<K, V> getMap(final String name) {
        return new RedissonMap<K, V>(this.commandExecutor, name, this, null, null);
    }
    
    @Override
    public <K, V> RMap<K, V> getMap(final String name, final MapOptions<K, V> options) {
        return new RedissonMap<K, V>(this.commandExecutor, name, this, options, this.writeBehindService);
    }
    
    @Override
    public <K, V> RMap<K, V> getMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions<K, V> options) {
        final MapParams<K, V> params = (MapParams)options;
        final MapOptions<K, V> ops = MapOptions.defaults().loader(params.getLoader()).loaderAsync(params.getLoaderAsync()).writer(params.getWriter()).writerAsync(params.getWriterAsync()).writeBehindDelay(params.getWriteBehindDelay()).writeBehindBatchSize(params.getWriteBehindBatchSize()).writerRetryInterval(Duration.ofMillis(params.getWriteRetryInterval()));
        if (params.getWriteMode() != null) {
            ops.writeMode(MapOptions.WriteMode.valueOf(params.getWriteMode().toString()));
        }
        if (params.getWriteRetryAttempts() > 0) {
            ops.writerRetryAttempts(params.getWriteRetryAttempts());
        }
        return new RedissonMap<K, V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this, ops, this.writeBehindService);
    }
    
    @Override
    public <K, V> RMapCacheNative<K, V> getMapCacheNative(final String name) {
        return new RedissonMapCacheNative<K, V>(this.commandExecutor, name, this, null, null);
    }
    
    @Override
    public <K, V> RMapCacheNative<K, V> getMapCacheNative(final String name, final Codec codec) {
        return new RedissonMapCacheNative<K, V>(codec, this.commandExecutor, name, this, null, null);
    }
    
    @Override
    public <K, V> RMapCacheNative<K, V> getMapCacheNative(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions<K, V> options) {
        final MapParams<K, V> params = (MapParams)options;
        final MapOptions<K, V> ops = MapOptions.defaults().loader(params.getLoader()).loaderAsync(params.getLoaderAsync()).writer(params.getWriter()).writerAsync(params.getWriterAsync()).writeBehindDelay(params.getWriteBehindDelay()).writeBehindBatchSize(params.getWriteBehindBatchSize()).writerRetryInterval(Duration.ofMillis(params.getWriteRetryInterval()));
        if (params.getWriteMode() != null) {
            ops.writeMode(MapOptions.WriteMode.valueOf(params.getWriteMode().toString()));
        }
        if (params.getWriteRetryAttempts() > 0) {
            ops.writerRetryAttempts(params.getWriteRetryAttempts());
        }
        return new RedissonMapCacheNative<K, V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this, ops, this.writeBehindService);
    }
    
    @Override
    public <K, V> RSetMultimap<K, V> getSetMultimap(final String name) {
        return new RedissonSetMultimap<K, V>(this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RSetMultimapCache<K, V> getSetMultimapCache(final String name) {
        return new RedissonSetMultimapCache<K, V>(this.evictionScheduler, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RSetMultimapCache<K, V> getSetMultimapCache(final String name, final Codec codec) {
        return new RedissonSetMultimapCache<K, V>(this.evictionScheduler, codec, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RSetMultimapCache<K, V> getSetMultimapCache(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonSetMultimapCache<K, V>(this.evictionScheduler, (Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <K, V> RSetMultimapCacheNative<K, V> getSetMultimapCacheNative(final String name) {
        return new RedissonSetMultimapCacheNative<K, V>(this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RSetMultimapCacheNative<K, V> getSetMultimapCacheNative(final String name, final Codec codec) {
        return new RedissonSetMultimapCacheNative<K, V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RSetMultimapCacheNative<K, V> getSetMultimapCacheNative(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonSetMultimapCacheNative<K, V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <K, V> RListMultimapCache<K, V> getListMultimapCache(final String name) {
        return new RedissonListMultimapCache<K, V>(this.evictionScheduler, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RListMultimapCache<K, V> getListMultimapCache(final String name, final Codec codec) {
        return new RedissonListMultimapCache<K, V>(this.evictionScheduler, codec, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RListMultimapCache<K, V> getListMultimapCache(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonListMultimapCache<K, V>(this.evictionScheduler, (Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <K, V> RListMultimapCacheNative<K, V> getListMultimapCacheNative(final String name) {
        return new RedissonListMultimapCacheNative<K, V>(this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RListMultimapCacheNative<K, V> getListMultimapCacheNative(final String name, final Codec codec) {
        return new RedissonListMultimapCacheNative<K, V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RListMultimapCacheNative<K, V> getListMultimapCacheNative(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonListMultimapCacheNative<K, V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <K, V> RSetMultimap<K, V> getSetMultimap(final String name, final Codec codec) {
        return new RedissonSetMultimap<K, V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <K, V> RSetMultimap<K, V> getSetMultimap(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonSetMultimap<K, V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <V> RSetCache<V> getSetCache(final String name) {
        return new RedissonSetCache<V>(this.evictionScheduler, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RSetCache<V> getSetCache(final String name, final Codec codec) {
        return new RedissonSetCache<V>(codec, this.evictionScheduler, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RSetCache<V> getSetCache(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonSetCache<V>((Codec)params.getCodec(), this.evictionScheduler, this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <K, V> RMapCache<K, V> getMapCache(final String name) {
        return new RedissonMapCache<K, V>(this.evictionScheduler, this.commandExecutor, name, this, null, null);
    }
    
    @Override
    public <K, V> RMapCache<K, V> getMapCache(final String name, final MapCacheOptions<K, V> options) {
        return new RedissonMapCache<K, V>(this.evictionScheduler, this.commandExecutor, name, this, options, this.writeBehindService);
    }
    
    @Override
    public <K, V> RMapCache<K, V> getMapCache(final String name, final Codec codec) {
        return new RedissonMapCache<K, V>(codec, this.evictionScheduler, this.commandExecutor, name, this, null, null);
    }
    
    @Override
    public <K, V> RMapCache<K, V> getMapCache(final String name, final Codec codec, final MapCacheOptions<K, V> options) {
        return new RedissonMapCache<K, V>(codec, this.evictionScheduler, this.commandExecutor, name, this, options, this.writeBehindService);
    }
    
    @Override
    public <K, V> RMapCache<K, V> getMapCache(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapCacheOptions<K, V> options) {
        final MapCacheParams<K, V> params = (MapCacheParams)options;
        final MapCacheOptions<K, V> ops = createOptions(params);
        return new RedissonMapCache<K, V>((Codec)params.getCodec(), this.evictionScheduler, this.commandExecutor.copy(params), params.getName(), this, ops, this.writeBehindService);
    }
    
    private static <K, V> MapCacheOptions<K, V> createOptions(final MapCacheParams<K, V> params) {
        final MapCacheOptions<K, V> ops = MapCacheOptions.defaults().loader(params.getLoader()).loaderAsync(params.getLoaderAsync()).writer(params.getWriter()).writerAsync(params.getWriterAsync()).writeBehindDelay(params.getWriteBehindDelay()).writeBehindBatchSize(params.getWriteBehindBatchSize()).writerRetryInterval(Duration.ofMillis(params.getWriteRetryInterval()));
        if (params.getWriteMode() != null) {
            ops.writeMode(MapOptions.WriteMode.valueOf(params.getWriteMode().toString()));
        }
        if (params.getWriteRetryAttempts() > 0) {
            ops.writerRetryAttempts(params.getWriteRetryAttempts());
        }
        if (params.isRemoveEmptyEvictionTask()) {
            ops.removeEmptyEvictionTask();
        }
        return ops;
    }
    
    @Override
    public <K, V> RMap<K, V> getMap(final String name, final Codec codec) {
        return new RedissonMap<K, V>(codec, this.commandExecutor, name, this, null, null);
    }
    
    @Override
    public <K, V> RMap<K, V> getMap(final String name, final Codec codec, final MapOptions<K, V> options) {
        return new RedissonMap<K, V>(codec, this.commandExecutor, name, this, options, this.writeBehindService);
    }
    
    @Override
    public RLock getLock(final String name) {
        return new RedissonLock(this.commandExecutor, name);
    }
    
    @Override
    public RLock getLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonLock(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RLock getSpinLock(final String name) {
        return this.getSpinLock(name, LockOptions.defaults());
    }
    
    @Override
    public RLock getSpinLock(final String name, final LockOptions.BackOff backOff) {
        return new RedissonSpinLock(this.commandExecutor, name, backOff);
    }
    
    @Override
    public RFencedLock getFencedLock(final String name) {
        return new RedissonFencedLock(this.commandExecutor, name);
    }
    
    @Override
    public RFencedLock getFencedLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonFencedLock(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RLock getMultiLock(final RLock... locks) {
        return new RedissonMultiLock(locks);
    }
    
    @Override
    public RLock getMultiLock(final String group, final Collection<Object> values) {
        return new RedissonFasterMultiLock(this.commandExecutor, group, values);
    }
    
    @Override
    public RLock getRedLock(final RLock... locks) {
        return new RedissonRedLock(locks);
    }
    
    @Override
    public RLock getFairLock(final String name) {
        return new RedissonFairLock(this.commandExecutor, name);
    }
    
    @Override
    public RLock getFairLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonFairLock(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RReadWriteLock getReadWriteLock(final String name) {
        return new RedissonReadWriteLock(this.commandExecutor, name);
    }
    
    @Override
    public RReadWriteLock getReadWriteLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonReadWriteLock(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <V> RSet<V> getSet(final String name) {
        return new RedissonSet<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RSet<V> getSet(final String name, final Codec codec) {
        return new RedissonSet<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RSet<V> getSet(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonSet<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public RFunction getFunction() {
        return new RedissonFuction(this.commandExecutor);
    }
    
    @Override
    public RFunction getFunction(final Codec codec) {
        return new RedissonFuction(this.commandExecutor, codec);
    }
    
    @Override
    public RFunction getFunction(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        return new RedissonFuction(this.commandExecutor.copy(params), (Codec)params.getCodec());
    }
    
    @Override
    public RScript getScript() {
        return new RedissonScript(this.commandExecutor);
    }
    
    @Override
    public RScript getScript(final Codec codec) {
        return new RedissonScript(this.commandExecutor, codec);
    }
    
    @Override
    public RScript getScript(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        return new RedissonScript(this.commandExecutor.copy(params), (Codec)params.getCodec());
    }
    
    @Override
    public RScheduledExecutorService getExecutorService(final String name) {
        return this.getExecutorService(name, this.connectionManager.getServiceManager().getCfg().getCodec());
    }
    
    @Override
    public RScheduledExecutorService getExecutorService(final String name, final ExecutorOptions options) {
        return this.getExecutorService(name, this.connectionManager.getServiceManager().getCfg().getCodec(), options);
    }
    
    @Override
    public RScheduledExecutorService getExecutorService(final String name, final Codec codec) {
        return this.getExecutorService(name, codec, ExecutorOptions.defaults());
    }
    
    @Override
    public RScheduledExecutorService getExecutorService(final String name, final Codec codec, final ExecutorOptions options) {
        return new RedissonExecutorService(codec, this.commandExecutor, this, name, options);
    }
    
    @Override
    public RScheduledExecutorService getExecutorService(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.ExecutorOptions options) {
        final ExecutorParams params = (ExecutorParams)options;
        final ExecutorOptions ops = ExecutorOptions.defaults().idGenerator(params.getIdGenerator()).taskRetryInterval(params.getTaskRetryInterval(), TimeUnit.MILLISECONDS);
        return new RedissonExecutorService((Codec)params.getCodec(), this.commandExecutor.copy(params), this, params.getName(), ops);
    }
    
    @Override
    public RRemoteService getRemoteService() {
        return this.getRemoteService("redisson_rs", this.connectionManager.getServiceManager().getCfg().getCodec());
    }
    
    @Override
    public RRemoteService getRemoteService(final String name) {
        return this.getRemoteService(name, this.connectionManager.getServiceManager().getCfg().getCodec());
    }
    
    @Override
    public RRemoteService getRemoteService(final Codec codec) {
        return this.getRemoteService("redisson_rs", codec);
    }
    
    @Override
    public RRemoteService getRemoteService(final String name, final Codec codec) {
        String executorId = this.connectionManager.getServiceManager().getId();
        if (codec != this.connectionManager.getServiceManager().getCfg().getCodec()) {
            executorId = executorId + ":" + name;
        }
        return new RedissonRemoteService(codec, name, this.commandExecutor, executorId);
    }
    
    @Override
    public RRemoteService getRemoteService(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        String executorId = this.connectionManager.getServiceManager().getId();
        if (params.getCodec() != null && params.getCodec() != this.connectionManager.getServiceManager().getCfg().getCodec()) {
            executorId = executorId + ":" + params.getName();
        }
        return new RedissonRemoteService((Codec)params.getCodec(), params.getName(), this.commandExecutor.copy(params), executorId);
    }
    
    @Override
    public <V> RSortedSet<V> getSortedSet(final String name) {
        return new RedissonSortedSet<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RSortedSet<V> getSortedSet(final String name, final Codec codec) {
        return new RedissonSortedSet<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RSortedSet<V> getSortedSet(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonSortedSet<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RScoredSortedSet<V> getScoredSortedSet(final String name) {
        return new RedissonScoredSortedSet<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RScoredSortedSet<V> getScoredSortedSet(final String name, final Codec codec) {
        return new RedissonScoredSortedSet<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RScoredSortedSet<V> getScoredSortedSet(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonScoredSortedSet<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public RLexSortedSet getLexSortedSet(final String name) {
        return new RedissonLexSortedSet(this.commandExecutor, name, this);
    }
    
    @Override
    public RLexSortedSet getLexSortedSet(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonLexSortedSet(this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public RShardedTopic getShardedTopic(final String name) {
        return new RedissonShardedTopic(this.commandExecutor, name);
    }
    
    @Override
    public RShardedTopic getShardedTopic(final String name, final Codec codec) {
        return new RedissonShardedTopic(codec, this.commandExecutor, name);
    }
    
    @Override
    public RShardedTopic getShardedTopic(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonShardedTopic((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RTopic getTopic(final String name) {
        return new RedissonTopic(this.commandExecutor, name);
    }
    
    @Override
    public RTopic getTopic(final String name, final Codec codec) {
        return new RedissonTopic(codec, this.commandExecutor, name);
    }
    
    @Override
    public RTopic getTopic(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonTopic((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RReliableTopic getReliableTopic(final String name) {
        return new RedissonReliableTopic(this.commandExecutor, name, null);
    }
    
    @Override
    public RReliableTopic getReliableTopic(final String name, final Codec codec) {
        return new RedissonReliableTopic(codec, this.commandExecutor, name, null);
    }
    
    @Override
    public RReliableTopic getReliableTopic(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonReliableTopic((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), null);
    }
    
    @Override
    public RPatternTopic getPatternTopic(final String pattern) {
        return new RedissonPatternTopic(this.commandExecutor, pattern);
    }
    
    @Override
    public RPatternTopic getPatternTopic(final String pattern, final Codec codec) {
        return new RedissonPatternTopic(codec, this.commandExecutor, pattern);
    }
    
    @Override
    public RPatternTopic getPatternTopic(final PatternTopicOptions options) {
        final PatternTopicParams params = (PatternTopicParams)options;
        return new RedissonPatternTopic((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getPattern());
    }
    
    @Override
    public <V> RDelayedQueue<V> getDelayedQueue(final RQueue<V> destinationQueue) {
        if (destinationQueue == null) {
            throw new NullPointerException();
        }
        return new RedissonDelayedQueue<V>(destinationQueue.getCodec(), this.commandExecutor, destinationQueue.getName());
    }
    
    @Override
    public <V> RQueue<V> getQueue(final String name) {
        return new RedissonQueue<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RQueue<V> getQueue(final String name, final Codec codec) {
        return new RedissonQueue<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RQueue<V> getQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonQueue<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RTransferQueue<V> getTransferQueue(final String name) {
        final String remoteName = RedissonObject.suffixName(name, "remoteService");
        final RRemoteService service = this.getRemoteService(remoteName);
        return new RedissonTransferQueue<V>(this.commandExecutor, name, service);
    }
    
    @Override
    public <V> RTransferQueue<V> getTransferQueue(final String name, final Codec codec) {
        final String remoteName = RedissonObject.suffixName(name, "remoteService");
        final RRemoteService service = this.getRemoteService(remoteName);
        return new RedissonTransferQueue<V>(codec, this.commandExecutor, name, service);
    }
    
    @Override
    public <V> RTransferQueue<V> getTransferQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final String remoteName = RedissonObject.suffixName(params.getName(), "remoteService");
        final RRemoteService service = this.getRemoteService(remoteName);
        return new RedissonTransferQueue<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), service);
    }
    
    @Override
    public <V> RRingBuffer<V> getRingBuffer(final String name) {
        return new RedissonRingBuffer<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RRingBuffer<V> getRingBuffer(final String name, final Codec codec) {
        return new RedissonRingBuffer<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RRingBuffer<V> getRingBuffer(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonRingBuffer<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RBlockingQueue<V> getBlockingQueue(final String name) {
        return new RedissonBlockingQueue<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RBlockingQueue<V> getBlockingQueue(final String name, final Codec codec) {
        return new RedissonBlockingQueue<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RBlockingQueue<V> getBlockingQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonBlockingQueue<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RBoundedBlockingQueue<V> getBoundedBlockingQueue(final String name) {
        return new RedissonBoundedBlockingQueue<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RBoundedBlockingQueue<V> getBoundedBlockingQueue(final String name, final Codec codec) {
        return new RedissonBoundedBlockingQueue<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RBoundedBlockingQueue<V> getBoundedBlockingQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonBoundedBlockingQueue<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RDeque<V> getDeque(final String name) {
        return new RedissonDeque<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RDeque<V> getDeque(final String name, final Codec codec) {
        return new RedissonDeque<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RDeque<V> getDeque(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonDeque<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RBlockingDeque<V> getBlockingDeque(final String name) {
        return new RedissonBlockingDeque<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RBlockingDeque<V> getBlockingDeque(final String name, final Codec codec) {
        return new RedissonBlockingDeque<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RBlockingDeque<V> getBlockingDeque(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonBlockingDeque<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public RAtomicLong getAtomicLong(final String name) {
        return new RedissonAtomicLong(this.commandExecutor, name);
    }
    
    @Override
    public RAtomicLong getAtomicLong(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonAtomicLong(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RLongAdder getLongAdder(final String name) {
        return new RedissonLongAdder(this.commandExecutor, name, this);
    }
    
    @Override
    public RLongAdder getLongAdder(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonLongAdder(this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public RDoubleAdder getDoubleAdder(final String name) {
        return new RedissonDoubleAdder(this.commandExecutor, name, this);
    }
    
    @Override
    public RDoubleAdder getDoubleAdder(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonDoubleAdder(this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public RAtomicDouble getAtomicDouble(final String name) {
        return new RedissonAtomicDouble(this.commandExecutor, name);
    }
    
    @Override
    public RAtomicDouble getAtomicDouble(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonAtomicDouble(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RCountDownLatch getCountDownLatch(final String name) {
        return new RedissonCountDownLatch(this.commandExecutor, name);
    }
    
    @Override
    public RCountDownLatch getCountDownLatch(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonCountDownLatch(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RBitSet getBitSet(final String name) {
        return new RedissonBitSet(this.commandExecutor, name);
    }
    
    @Override
    public RBitSet getBitSet(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonBitSet(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RSemaphore getSemaphore(final String name) {
        return new RedissonSemaphore(this.commandExecutor, name);
    }
    
    @Override
    public RSemaphore getSemaphore(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonSemaphore(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RPermitExpirableSemaphore getPermitExpirableSemaphore(final String name) {
        return new RedissonPermitExpirableSemaphore(this.commandExecutor, name);
    }
    
    @Override
    public RPermitExpirableSemaphore getPermitExpirableSemaphore(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonPermitExpirableSemaphore(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public <V> RBloomFilter<V> getBloomFilter(final String name) {
        return new RedissonBloomFilter<V>(this.commandExecutor, name);
    }
    
    @Override
    public <V> RBloomFilter<V> getBloomFilter(final String name, final Codec codec) {
        return new RedissonBloomFilter<V>(codec, this.commandExecutor, name);
    }
    
    @Override
    public <V> RBloomFilter<V> getBloomFilter(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonBloomFilter<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RIdGenerator getIdGenerator(final String name) {
        return new RedissonIdGenerator(this.commandExecutor, name);
    }
    
    @Override
    public RIdGenerator getIdGenerator(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return new RedissonIdGenerator(this.commandExecutor.copy(params), params.getName());
    }
    
    @Override
    public RKeys getKeys() {
        return new RedissonKeys(this.commandExecutor);
    }
    
    @Override
    public RKeys getKeys(final KeysOptions options) {
        final KeysParams params = (KeysParams)options;
        return new RedissonKeys(this.commandExecutor.copy(params));
    }
    
    @Override
    public RTransaction createTransaction(final TransactionOptions options) {
        return new RedissonTransaction(this.commandExecutor, options);
    }
    
    @Override
    public RBatch createBatch(final BatchOptions options) {
        return new RedissonBatch(this.evictionScheduler, this.commandExecutor, options);
    }
    
    @Override
    public RBatch createBatch() {
        return this.createBatch(BatchOptions.defaults());
    }
    
    @Override
    public RLiveObjectService getLiveObjectService() {
        return new RedissonLiveObjectService(this.liveObjectClassCache, this.commandExecutor);
    }
    
    @Override
    public RLiveObjectService getLiveObjectService(final LiveObjectOptions options) {
        final LiveObjectParams params = (LiveObjectParams)options;
        return new RedissonLiveObjectService(this.liveObjectClassCache, this.commandExecutor.copy(params));
    }
    
    @Override
    public RClientSideCaching getClientSideCaching(final ClientSideCachingOptions options) {
        if (!this.getServiceManager().isResp3()) {
            throw new IllegalStateException("'protocol' config setting should be set to RESP3 value. " + System.lineSeparator() + System.lineSeparator() + "NOTE: client side caching feature invalidates whole Map per entry change which is ineffective. Use local cached https://redisson.org/docs/data-and-services/collections/#eviction-local-cache-and-data-partitioning or https://redisson.org/docs/data-and-services/collections/#local-cache instead.");
        }
        return new RedissonClientSideCaching(this.commandExecutor, options);
    }
    
    @Override
    public void shutdown() {
        this.writeBehindService.stop();
        this.connectionManager.shutdown();
    }
    
    @Override
    public void shutdown(final long quietPeriod, final long timeout, final TimeUnit unit) {
        this.writeBehindService.stop();
        this.connectionManager.shutdown(quietPeriod, timeout, unit);
    }
    
    @Override
    public Config getConfig() {
        return this.config;
    }
    
    @Override
    public <T extends BaseRedisNodes> T getRedisNodes(final RedisNodes<T> nodes) {
        if (nodes.getClazz() == RedisSingle.class) {
            if (this.config.isSentinelConfig() || this.config.isClusterConfig()) {
                throw new IllegalArgumentException("Can't be used in non Redis single configuration");
            }
            return (T)new RedissonSingleNode(this.connectionManager, this.commandExecutor);
        }
        else if (nodes.getClazz() == RedisCluster.class) {
            if (!this.config.isClusterConfig()) {
                throw new IllegalArgumentException("Can't be used in non Redis Cluster configuration");
            }
            return (T)new RedissonClusterNodes(this.connectionManager, this.commandExecutor);
        }
        else if (nodes.getClazz() == RedisSentinelMasterSlave.class) {
            if (!this.config.isSentinelConfig()) {
                throw new IllegalArgumentException("Can't be used in non Redis Sentinel configuration");
            }
            return (T)new RedissonSentinelMasterSlaveNodes(this.connectionManager, this.commandExecutor);
        }
        else {
            if (nodes.getClazz() != RedisMasterSlave.class) {
                throw new IllegalArgumentException();
            }
            if (this.config.isSentinelConfig() || this.config.isClusterConfig()) {
                throw new IllegalArgumentException("Can't be used in non Redis Master Slave configuration");
            }
            return (T)new RedissonMasterSlaveNodes(this.connectionManager, this.commandExecutor);
        }
    }
    
    @Override
    public NodesGroup<Node> getNodesGroup() {
        return new ru.elementcraft.commons.__libraries__.org.redisson.RedisNodes<Node>(this.connectionManager, this.connectionManager.getServiceManager(), this.commandExecutor);
    }
    
    @Override
    public ClusterNodesGroup getClusterNodesGroup() {
        if (!this.config.isClusterConfig()) {
            throw new IllegalStateException("Redisson is not in cluster mode!");
        }
        return new RedisClusterNodes(this.connectionManager, this.connectionManager.getServiceManager(), this.commandExecutor);
    }
    
    @Override
    public boolean isShutdown() {
        return this.connectionManager.getServiceManager().isShutdown();
    }
    
    @Override
    public boolean isShuttingDown() {
        return this.connectionManager.getServiceManager().isShuttingDown();
    }
    
    @Override
    public <V> RPriorityQueue<V> getPriorityQueue(final String name) {
        return new RedissonPriorityQueue<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RPriorityQueue<V> getPriorityQueue(final String name, final Codec codec) {
        return new RedissonPriorityQueue<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RPriorityQueue<V> getPriorityQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonPriorityQueue<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RPriorityBlockingQueue<V> getPriorityBlockingQueue(final String name) {
        return new RedissonPriorityBlockingQueue<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RPriorityBlockingQueue<V> getPriorityBlockingQueue(final String name, final Codec codec) {
        return new RedissonPriorityBlockingQueue<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RPriorityBlockingQueue<V> getPriorityBlockingQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonPriorityBlockingQueue<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RPriorityBlockingDeque<V> getPriorityBlockingDeque(final String name) {
        return new RedissonPriorityBlockingDeque<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RPriorityBlockingDeque<V> getPriorityBlockingDeque(final String name, final Codec codec) {
        return new RedissonPriorityBlockingDeque<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RPriorityBlockingDeque<V> getPriorityBlockingDeque(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonPriorityBlockingDeque<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public <V> RPriorityDeque<V> getPriorityDeque(final String name) {
        return new RedissonPriorityDeque<V>(this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RPriorityDeque<V> getPriorityDeque(final String name, final Codec codec) {
        return new RedissonPriorityDeque<V>(codec, this.commandExecutor, name, this);
    }
    
    @Override
    public <V> RPriorityDeque<V> getPriorityDeque(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return new RedissonPriorityDeque<V>((Codec)params.getCodec(), this.commandExecutor.copy(params), params.getName(), this);
    }
    
    @Override
    public String getId() {
        return this.connectionManager.getServiceManager().getId();
    }
}
