// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonTransferQueueRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransferQueueRx;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonBlockingDequeRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingDequeRx;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonTransactionRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransactionRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TransactionOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLocalCachedMapCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LocalCachedMapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.LocalCachedMapParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLocalCachedMapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LocalCachedMapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheNativeRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ClusterNode;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Node;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodesGroup;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonKeysRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeysRx;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonBatchRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBatchRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScriptRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFunctionRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBloomFilterRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBitSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRemoteService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicDoubleRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicLongRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonSetCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTimeSeries;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonTimeSeriesRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTimeSeriesRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDequeRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonBlockingQueueRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRingBufferRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueueRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PatternTopicParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PatternTopicOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPatternTopicRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReliableTopicRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopicRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RShardedTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonTopicRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RShardedTopicRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonLexSortedSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapParams;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonMapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapCacheNativeRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonSetMultimapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCacheNativeRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonListMultimapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapRx;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonListRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RIdGeneratorRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RHyperLogLogRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBucketsRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.JsonBucketParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.JsonBucketOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBucketRx;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucketsRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucketRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapCacheParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonMapCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCountDownLatchRx;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFencedLockRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LockOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonReadWriteLockRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLockRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphoreRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphoreRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBinaryStream;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonBinaryStreamRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBinaryStreamRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRateLimiterRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.CommonParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.CommonOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLockRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RedissonScoredSortedSetRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RGeoRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.OptionalParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.OptionalOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSearchRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ObjectParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PlainParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PlainOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RxProxyBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RStreamRx;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.CommandRxExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonRxClient;

public final class RedissonRx implements RedissonRxClient
{
    private final WriteBehindService writeBehindService;
    private final EvictionScheduler evictionScheduler;
    private final CommandRxExecutor commandExecutor;
    private final ConnectionManager connectionManager;
    
    RedissonRx(final ConnectionManager connectionManager, final EvictionScheduler evictionScheduler, final WriteBehindService writeBehindService) {
        this.connectionManager = connectionManager;
        RedissonObjectBuilder objectBuilder = null;
        if (connectionManager.getServiceManager().getCfg().isReferenceEnabled()) {
            objectBuilder = new RedissonObjectBuilder(this);
        }
        this.commandExecutor = CommandRxExecutor.create(connectionManager, objectBuilder);
        this.evictionScheduler = evictionScheduler;
        this.writeBehindService = writeBehindService;
    }
    
    public CommandRxExecutor getCommandExecutor() {
        return this.commandExecutor;
    }
    
    @Override
    public <K, V> RStreamRx<K, V> getStream(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonStream(this.commandExecutor, name), RStreamRx.class);
    }
    
    @Override
    public <K, V> RStreamRx<K, V> getStream(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonStream(codec, this.commandExecutor, name), RStreamRx.class);
    }
    
    @Override
    public <K, V> RStreamRx<K, V> getStream(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        return RxProxyBuilder.create(this.commandExecutor, new RedissonStream((Codec)params.getCodec(), this.commandExecutor.copy((ObjectParams)params), params.getName()), RStreamRx.class);
    }
    
    @Override
    public RSearchRx getSearch() {
        return this.getSearch((Codec)null);
    }
    
    @Override
    public RSearchRx getSearch(final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonSearch(codec, this.commandExecutor), RSearchRx.class);
    }
    
    @Override
    public RSearchRx getSearch(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        return RxProxyBuilder.create(this.commandExecutor, new RedissonSearch((Codec)params.getCodec(), this.commandExecutor.copy((ObjectParams)params)), RSearchRx.class);
    }
    
    @Override
    public <V> RGeoRx<V> getGeo(final String name) {
        final RedissonScoredSortedSet<V> set = new RedissonScoredSortedSet<V>(this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonGeo(this.commandExecutor, name, null), new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)set), RGeoRx.class);
    }
    
    @Override
    public <V> RGeoRx<V> getGeo(final String name, final Codec codec) {
        final RedissonScoredSortedSet<V> set = new RedissonScoredSortedSet<V>(codec, this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonGeo(codec, this.commandExecutor, name, null), new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)set), RGeoRx.class);
    }
    
    @Override
    public <V> RGeoRx<V> getGeo(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonScoredSortedSet<V> set = new RedissonScoredSortedSet<V>((Codec)params.getCodec(), ce, params.getName(), null);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonGeo((Codec)params.getCodec(), ce, params.getName(), null), new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)set), RGeoRx.class);
    }
    
    @Override
    public RLockRx getFairLock(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonFairLock(this.commandExecutor, name), RLockRx.class);
    }
    
    @Override
    public RLockRx getFairLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return RxProxyBuilder.create(this.commandExecutor, new RedissonFairLock(this.commandExecutor.copy((ObjectParams)params), params.getName()), RLockRx.class);
    }
    
    @Override
    public RRateLimiterRx getRateLimiter(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonRateLimiter(this.commandExecutor, name), RRateLimiterRx.class);
    }
    
    @Override
    public RRateLimiterRx getRateLimiter(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        return RxProxyBuilder.create(this.commandExecutor, new RedissonRateLimiter(this.commandExecutor.copy((ObjectParams)params), params.getName()), RRateLimiterRx.class);
    }
    
    @Override
    public RBinaryStreamRx getBinaryStream(final String name) {
        final RedissonBinaryStream stream = new RedissonBinaryStream(this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, stream, new RedissonBinaryStreamRx(this.commandExecutor, stream), RBinaryStreamRx.class);
    }
    
    @Override
    public RBinaryStreamRx getBinaryStream(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonBinaryStream stream = new RedissonBinaryStream(ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, stream, new RedissonBinaryStreamRx(ce, stream), RBinaryStreamRx.class);
    }
    
    @Override
    public RSemaphoreRx getSemaphore(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonSemaphore(this.commandExecutor, name), RSemaphoreRx.class);
    }
    
    @Override
    public RSemaphoreRx getSemaphore(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonSemaphore(ce, params.getName()), RSemaphoreRx.class);
    }
    
    @Override
    public RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonPermitExpirableSemaphore(this.commandExecutor, name), RPermitExpirableSemaphoreRx.class);
    }
    
    @Override
    public RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonPermitExpirableSemaphore(ce, params.getName()), RPermitExpirableSemaphoreRx.class);
    }
    
    @Override
    public RReadWriteLockRx getReadWriteLock(final String name) {
        return new RedissonReadWriteLockRx(this.commandExecutor, name);
    }
    
    @Override
    public RReadWriteLockRx getReadWriteLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return new RedissonReadWriteLockRx(ce, params.getName());
    }
    
    @Override
    public RLockRx getLock(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonLock(this.commandExecutor, name), RLockRx.class);
    }
    
    @Override
    public RLockRx getLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonLock(ce, params.getName()), RLockRx.class);
    }
    
    @Override
    public RLockRx getSpinLock(final String name) {
        return this.getSpinLock(name, LockOptions.defaults());
    }
    
    @Override
    public RLockRx getSpinLock(final String name, final LockOptions.BackOff backOff) {
        final RedissonSpinLock spinLock = new RedissonSpinLock(this.commandExecutor, name, backOff);
        return RxProxyBuilder.create(this.commandExecutor, spinLock, RLockRx.class);
    }
    
    @Override
    public RFencedLockRx getFencedLock(final String name) {
        final RedissonFencedLock lock = new RedissonFencedLock(this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, lock, RFencedLockRx.class);
    }
    
    @Override
    public RFencedLockRx getFencedLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonFencedLock lock = new RedissonFencedLock(ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, lock, RFencedLockRx.class);
    }
    
    @Override
    public RLockRx getMultiLock(final RLockRx... locks) {
        final RLock[] ls = Arrays.stream(locks).map(l -> new RedissonLock(this.commandExecutor, l.getName())).toArray(RLock[]::new);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonMultiLock(ls), RLockRx.class);
    }
    
    @Override
    public RLockRx getMultiLock(final String group, final Collection<Object> values) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonFasterMultiLock(this.commandExecutor, group, values), RLockRx.class);
    }
    
    @Override
    public RLockRx getMultiLock(final RLock... locks) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonMultiLock(locks), RLockRx.class);
    }
    
    @Override
    public RLockRx getRedLock(final RLock... locks) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonRedLock(locks), RLockRx.class);
    }
    
    @Override
    public RCountDownLatchRx getCountDownLatch(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonCountDownLatch(this.commandExecutor, name), RCountDownLatchRx.class);
    }
    
    @Override
    public RCountDownLatchRx getCountDownLatch(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonCountDownLatch(ce, params.getName()), RCountDownLatchRx.class);
    }
    
    @Override
    public <K, V> RMapCacheRx<K, V> getMapCache(final String name, final Codec codec) {
        final RMap<K, V> map = new RedissonMapCache<K, V>(codec, this.evictionScheduler, this.commandExecutor, name, null, null, null);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheRx.class);
    }
    
    @Override
    public <K, V> RMapCacheRx<K, V> getMapCache(final String name) {
        final RedissonMapCache<K, V> map = new RedissonMapCache<K, V>(this.evictionScheduler, this.commandExecutor, name, null, null, null);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheRx.class);
    }
    
    @Override
    public <K, V> RMapCacheRx<K, V> getMapCache(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapCacheOptions<K, V> options) {
        final MapCacheParams<K, V> params = (MapCacheParams)options;
        final MapCacheOptions<K, V> ops = MapCacheOptions.defaults().loader(params.getLoader()).loaderAsync(params.getLoaderAsync()).writer(params.getWriter()).writerAsync(params.getWriterAsync()).writeBehindDelay(params.getWriteBehindDelay()).writeBehindBatchSize(params.getWriteBehindBatchSize()).writerRetryInterval(Duration.ofMillis(params.getWriteRetryInterval()));
        if (params.isRemoveEmptyEvictionTask()) {
            ops.removeEmptyEvictionTask();
        }
        if (params.getWriteMode() != null) {
            ops.writeMode(MapOptions.WriteMode.valueOf(params.getWriteMode().toString()));
        }
        if (params.getWriteRetryAttempts() > 0) {
            ops.writerRetryAttempts(params.getWriteRetryAttempts());
        }
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonMapCache<K, V> map = new RedissonMapCache<K, V>((Codec)params.getCodec(), this.evictionScheduler, ce, params.getName(), null, ops, this.writeBehindService);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheRx((RMap<Object, Object>)map, ce), RMapCacheRx.class);
    }
    
    @Override
    public <V> RBucketRx<V> getBucket(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBucket(this.commandExecutor, name), RBucketRx.class);
    }
    
    @Override
    public <V> RBucketRx<V> getBucket(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBucket(codec, this.commandExecutor, name), RBucketRx.class);
    }
    
    @Override
    public <V> RBucketRx<V> getBucket(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBucket((Codec)params.getCodec(), ce, params.getName()), RBucketRx.class);
    }
    
    @Override
    public RBucketsRx getBuckets() {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBuckets(this.commandExecutor), RBucketsRx.class);
    }
    
    @Override
    public RBucketsRx getBuckets(final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBuckets(codec, this.commandExecutor), RBucketsRx.class);
    }
    
    @Override
    public RBucketsRx getBuckets(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBuckets((Codec)params.getCodec(), ce), RBucketsRx.class);
    }
    
    @Override
    public <V> RJsonBucketRx<V> getJsonBucket(final String name, final JsonCodec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonJsonBucket(codec, this.commandExecutor, name), RJsonBucketRx.class);
    }
    
    @Override
    public <V> RJsonBucketRx<V> getJsonBucket(final JsonBucketOptions<V> options) {
        final JsonBucketParams<V> params = (JsonBucketParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonJsonBucket((JsonCodec)params.getCodec(), ce, params.getName()), RJsonBucketRx.class);
    }
    
    @Override
    public RJsonBucketsRx getJsonBuckets(final JsonCodec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonJsonBuckets(codec, this.commandExecutor), RJsonBucketsRx.class);
    }
    
    @Override
    public <V> RHyperLogLogRx<V> getHyperLogLog(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonHyperLogLog(this.commandExecutor, name), RHyperLogLogRx.class);
    }
    
    @Override
    public <V> RHyperLogLogRx<V> getHyperLogLog(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonHyperLogLog(codec, this.commandExecutor, name), RHyperLogLogRx.class);
    }
    
    @Override
    public <V> RHyperLogLogRx<V> getHyperLogLog(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonHyperLogLog((Codec)params.getCodec(), ce, params.getName()), RHyperLogLogRx.class);
    }
    
    @Override
    public RIdGeneratorRx getIdGenerator(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonIdGenerator(this.commandExecutor, name), RIdGeneratorRx.class);
    }
    
    @Override
    public RIdGeneratorRx getIdGenerator(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonIdGenerator(ce, params.getName()), RIdGeneratorRx.class);
    }
    
    @Override
    public <V> RListRx<V> getList(final String name) {
        final RedissonList<V> list = new RedissonList<V>(this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, list, new RedissonListRx((BaseRedissonList<Object>)list), RListRx.class);
    }
    
    @Override
    public <V> RListRx<V> getList(final String name, final Codec codec) {
        final RedissonList<V> list = new RedissonList<V>(codec, this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, list, new RedissonListRx((BaseRedissonList<Object>)list), RListRx.class);
    }
    
    @Override
    public <V> RListRx<V> getList(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonList<V> list = new RedissonList<V>((Codec)params.getCodec(), ce, params.getName(), null);
        return RxProxyBuilder.create(this.commandExecutor, list, new RedissonListRx((BaseRedissonList<Object>)list), RListRx.class);
    }
    
    @Override
    public <K, V> RListMultimapRx<K, V> getListMultimap(final String name) {
        final RedissonListMultimap<K, V> listMultimap = new RedissonListMultimap<K, V>(this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapRx.class);
    }
    
    @Override
    public <K, V> RListMultimapRx<K, V> getListMultimap(final String name, final Codec codec) {
        final RedissonListMultimap<K, V> listMultimap = new RedissonListMultimap<K, V>(codec, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapRx.class);
    }
    
    @Override
    public <K, V> RListMultimapRx<K, V> getListMultimap(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonListMultimap<K, V> listMultimap = new RedissonListMultimap<K, V>((Codec)params.getCodec(), ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final String name) {
        final RedissonListMultimapCache<K, V> listMultimap = new RedissonListMultimapCache<K, V>(this.evictionScheduler, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final String name, final Codec codec) {
        final RedissonListMultimapCache<K, V> listMultimap = new RedissonListMultimapCache<K, V>(this.evictionScheduler, codec, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheRx<K, V> getListMultimapCache(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonListMultimapCache<K, V> listMultimap = new RedissonListMultimapCache<K, V>(this.evictionScheduler, (Codec)params.getCodec(), ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, ce), RListMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheNativeRx<K, V> getListMultimapCacheNative(final String name) {
        final RedissonListMultimapCacheNative<K, V> listMultimap = new RedissonListMultimapCacheNative<K, V>(this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheNativeRx<K, V> getListMultimapCacheNative(final String name, final Codec codec) {
        final RedissonListMultimapCacheNative<K, V> listMultimap = new RedissonListMultimapCacheNative<K, V>(codec, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheNativeRx<K, V> getListMultimapCacheNative(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonListMultimapCacheNative<K, V> listMultimap = new RedissonListMultimapCacheNative<K, V>((Codec)params.getCodec(), ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapRx((RListMultimap<Object, Object>)listMultimap, ce), RListMultimapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapRx<K, V> getSetMultimap(final String name) {
        final RedissonSetMultimap<K, V> setMultimap = new RedissonSetMultimap<K, V>(this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapRx<K, V> getSetMultimap(final String name, final Codec codec) {
        final RedissonSetMultimap<K, V> setMultimap = new RedissonSetMultimap<K, V>(codec, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapRx<K, V> getSetMultimap(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonSetMultimap<K, V> setMultimap = new RedissonSetMultimap<K, V>((Codec)params.getCodec(), ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, ce, this), RSetMultimapRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final String name) {
        final RedissonSetMultimapCache<K, V> setMultimap = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final String name, final Codec codec) {
        final RedissonSetMultimapCache<K, V> setMultimap = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, codec, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheRx<K, V> getSetMultimapCache(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonSetMultimapCache<K, V> setMultimap = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, (Codec)params.getCodec(), ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, ce, this), RSetMultimapCacheRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheNativeRx<K, V> getSetMultimapCacheNative(final String name) {
        final RedissonSetMultimapCacheNative<K, V> setMultimap = new RedissonSetMultimapCacheNative<K, V>(this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheNativeRx<K, V> getSetMultimapCacheNative(final String name, final Codec codec) {
        final RedissonSetMultimapCacheNative<K, V> setMultimap = new RedissonSetMultimapCacheNative<K, V>(codec, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheNativeRx<K, V> getSetMultimapCacheNative(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonSetMultimapCacheNative<K, V> setMultimap = new RedissonSetMultimapCacheNative<K, V>((Codec)params.getCodec(), ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapRx((RSetMultimap<Object, Object>)setMultimap, ce, this), RSetMultimapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RMapRx<K, V> getMap(final String name) {
        final RedissonMap<K, V> map = new RedissonMap<K, V>(this.commandExecutor, name, null, null, null);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapRx((RMap<Object, Object>)map, this.commandExecutor), RMapRx.class);
    }
    
    @Override
    public <K, V> RMapRx<K, V> getMap(final String name, final Codec codec) {
        final RedissonMap<K, V> map = new RedissonMap<K, V>(codec, this.commandExecutor, name, null, null, null);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapRx((RMap<Object, Object>)map, this.commandExecutor), RMapRx.class);
    }
    
    @Override
    public <K, V> RMapRx<K, V> getMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions<K, V> options) {
        final MapParams<K, V> params = (MapParams)options;
        final MapOptions<K, V> ops = createOptions(params);
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonMap<K, V> map = new RedissonMap<K, V>((Codec)params.getCodec(), ce, params.getName(), null, ops, this.writeBehindService);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapRx((RMap<Object, Object>)map, ce), RMapRx.class);
    }
    
    @Override
    public <V> RSetRx<V> getSet(final String name) {
        final RedissonSet<V> set = new RedissonSet<V>(this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonSetRx((RSet<Object>)set, this), RSetRx.class);
    }
    
    @Override
    public <V> RSetRx<V> getSet(final String name, final Codec codec) {
        final RedissonSet<V> set = new RedissonSet<V>(codec, this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonSetRx((RSet<Object>)set, this), RSetRx.class);
    }
    
    @Override
    public <V> RSetRx<V> getSet(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonSet<V> set = new RedissonSet<V>((Codec)params.getCodec(), ce, params.getName(), null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonSetRx((RSet<Object>)set, this), RSetRx.class);
    }
    
    @Override
    public <V> RScoredSortedSetRx<V> getScoredSortedSet(final String name) {
        final RedissonScoredSortedSet<V> set = new RedissonScoredSortedSet<V>(this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)set), RScoredSortedSetRx.class);
    }
    
    @Override
    public <V> RScoredSortedSetRx<V> getScoredSortedSet(final String name, final Codec codec) {
        final RedissonScoredSortedSet<V> set = new RedissonScoredSortedSet<V>(codec, this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)set), RScoredSortedSetRx.class);
    }
    
    @Override
    public <V> RScoredSortedSetRx<V> getScoredSortedSet(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonScoredSortedSet<V> set = new RedissonScoredSortedSet<V>((Codec)params.getCodec(), ce, params.getName(), null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonScoredSortedSetRx((RScoredSortedSetAsync<Object>)set), RScoredSortedSetRx.class);
    }
    
    @Override
    public RLexSortedSetRx getLexSortedSet(final String name) {
        final RedissonLexSortedSet set = new RedissonLexSortedSet(this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonLexSortedSetRx(set), RLexSortedSetRx.class);
    }
    
    @Override
    public RLexSortedSetRx getLexSortedSet(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonLexSortedSet set = new RedissonLexSortedSet(ce, params.getName(), null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonLexSortedSetRx(set), RLexSortedSetRx.class);
    }
    
    @Override
    public RShardedTopicRx getShardedTopic(final String name) {
        final RShardedTopic topic = new RedissonShardedTopic(this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicRx(topic), RShardedTopicRx.class);
    }
    
    @Override
    public RShardedTopicRx getShardedTopic(final String name, final Codec codec) {
        final RShardedTopic topic = new RedissonShardedTopic(codec, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicRx(topic), RShardedTopicRx.class);
    }
    
    @Override
    public RShardedTopicRx getShardedTopic(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RShardedTopic topic = new RedissonShardedTopic((Codec)params.getCodec(), ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicRx(topic), RShardedTopicRx.class);
    }
    
    @Override
    public RTopicRx getTopic(final String name) {
        final RTopic topic = new RedissonTopic(this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicRx(topic), RTopicRx.class);
    }
    
    @Override
    public RTopicRx getTopic(final String name, final Codec codec) {
        final RTopic topic = new RedissonTopic(codec, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicRx(topic), RTopicRx.class);
    }
    
    @Override
    public RTopicRx getTopic(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RTopic topic = new RedissonTopic((Codec)params.getCodec(), ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicRx(topic), RTopicRx.class);
    }
    
    @Override
    public RReliableTopicRx getReliableTopic(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonReliableTopic(this.commandExecutor, name, null), RReliableTopicRx.class);
    }
    
    @Override
    public RReliableTopicRx getReliableTopic(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonReliableTopic(codec, this.commandExecutor, name, null), RReliableTopicRx.class);
    }
    
    @Override
    public RReliableTopicRx getReliableTopic(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonReliableTopic((Codec)params.getCodec(), ce, params.getName(), null), RReliableTopicRx.class);
    }
    
    @Override
    public RPatternTopicRx getPatternTopic(final String pattern) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonPatternTopic(this.commandExecutor, pattern), RPatternTopicRx.class);
    }
    
    @Override
    public RPatternTopicRx getPatternTopic(final String pattern, final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonPatternTopic(codec, this.commandExecutor, pattern), RPatternTopicRx.class);
    }
    
    @Override
    public RPatternTopicRx getPatternTopic(final PatternTopicOptions options) {
        final PatternTopicParams params = (PatternTopicParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonPatternTopic((Codec)params.getCodec(), ce, params.getPattern()), RPatternTopicRx.class);
    }
    
    @Override
    public <V> RQueueRx<V> getQueue(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonQueue(this.commandExecutor, name, null), new RedissonListRx(new RedissonList<Object>(this.commandExecutor, name, null)), RQueueRx.class);
    }
    
    @Override
    public <V> RQueueRx<V> getQueue(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonQueue(codec, this.commandExecutor, name, null), new RedissonListRx(new RedissonList<Object>(codec, this.commandExecutor, name, null)), RQueueRx.class);
    }
    
    @Override
    public <V> RQueueRx<V> getQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonQueue((Codec)params.getCodec(), ce, params.getName(), null), new RedissonListRx(new RedissonList<Object>((Codec)params.getCodec(), ce, params.getName(), null)), RQueueRx.class);
    }
    
    @Override
    public <V> RRingBufferRx<V> getRingBuffer(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonRingBuffer(this.commandExecutor, name, null), RRingBufferRx.class);
    }
    
    @Override
    public <V> RRingBufferRx<V> getRingBuffer(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonRingBuffer(codec, this.commandExecutor, name, null), RRingBufferRx.class);
    }
    
    @Override
    public <V> RRingBufferRx<V> getRingBuffer(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonRingBuffer((Codec)params.getCodec(), ce, params.getName(), null), RRingBufferRx.class);
    }
    
    @Override
    public <V> RBlockingQueueRx<V> getBlockingQueue(final String name) {
        final RedissonBlockingQueue<V> queue = new RedissonBlockingQueue<V>(this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, queue, new RedissonBlockingQueueRx((RBlockingQueueAsync<Object>)queue), RBlockingQueueRx.class);
    }
    
    @Override
    public <V> RBlockingQueueRx<V> getBlockingQueue(final String name, final Codec codec) {
        final RedissonBlockingQueue<V> queue = new RedissonBlockingQueue<V>(codec, this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, queue, new RedissonBlockingQueueRx((RBlockingQueueAsync<Object>)queue), RBlockingQueueRx.class);
    }
    
    @Override
    public <V> RBlockingQueueRx<V> getBlockingQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonBlockingQueue<V> queue = new RedissonBlockingQueue<V>((Codec)params.getCodec(), ce, params.getName(), null);
        return RxProxyBuilder.create(this.commandExecutor, queue, new RedissonBlockingQueueRx((RBlockingQueueAsync<Object>)queue), RBlockingQueueRx.class);
    }
    
    @Override
    public <V> RDequeRx<V> getDeque(final String name) {
        final RedissonDeque<V> queue = new RedissonDeque<V>(this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, queue, new RedissonListRx((BaseRedissonList<Object>)queue), RDequeRx.class);
    }
    
    @Override
    public <V> RDequeRx<V> getDeque(final String name, final Codec codec) {
        final RedissonDeque<V> queue = new RedissonDeque<V>(codec, this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, queue, new RedissonListRx((BaseRedissonList<Object>)queue), RDequeRx.class);
    }
    
    @Override
    public <V> RDequeRx<V> getDeque(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonDeque<V> queue = new RedissonDeque<V>((Codec)params.getCodec(), ce, params.getName(), null);
        return RxProxyBuilder.create(this.commandExecutor, queue, new RedissonListRx((BaseRedissonList<Object>)queue), RDequeRx.class);
    }
    
    @Override
    public <V, L> RTimeSeriesRx<V, L> getTimeSeries(final String name) {
        final RTimeSeries<V, L> timeSeries = new RedissonTimeSeries<V, L>(this.evictionScheduler, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, timeSeries, new RedissonTimeSeriesRx((RTimeSeries<Object, Object>)timeSeries, this), RTimeSeriesRx.class);
    }
    
    @Override
    public <V, L> RTimeSeriesRx<V, L> getTimeSeries(final String name, final Codec codec) {
        final RTimeSeries<V, L> timeSeries = new RedissonTimeSeries<V, L>(codec, this.evictionScheduler, this.commandExecutor, name);
        return RxProxyBuilder.create(this.commandExecutor, timeSeries, new RedissonTimeSeriesRx((RTimeSeries<Object, Object>)timeSeries, this), RTimeSeriesRx.class);
    }
    
    @Override
    public <V, L> RTimeSeriesRx<V, L> getTimeSeries(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RTimeSeries<V, L> timeSeries = new RedissonTimeSeries<V, L>((Codec)params.getCodec(), this.evictionScheduler, ce, params.getName());
        return RxProxyBuilder.create(this.commandExecutor, timeSeries, new RedissonTimeSeriesRx((RTimeSeries<Object, Object>)timeSeries, this), RTimeSeriesRx.class);
    }
    
    @Override
    public <V> RSetCacheRx<V> getSetCache(final String name) {
        final RSetCache<V> set = new RedissonSetCache<V>(this.evictionScheduler, this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonSetCacheRx((RSetCache<Object>)set, this), RSetCacheRx.class);
    }
    
    @Override
    public <V> RSetCacheRx<V> getSetCache(final String name, final Codec codec) {
        final RSetCache<V> set = new RedissonSetCache<V>(codec, this.evictionScheduler, this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonSetCacheRx((RSetCache<Object>)set, this), RSetCacheRx.class);
    }
    
    @Override
    public <V> RSetCacheRx<V> getSetCache(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RSetCache<V> set = new RedissonSetCache<V>((Codec)params.getCodec(), this.evictionScheduler, ce, params.getName(), null);
        return RxProxyBuilder.create(this.commandExecutor, set, new RedissonSetCacheRx((RSetCache<Object>)set, this), RSetCacheRx.class);
    }
    
    @Override
    public RAtomicLongRx getAtomicLong(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonAtomicLong(this.commandExecutor, name), RAtomicLongRx.class);
    }
    
    @Override
    public RAtomicLongRx getAtomicLong(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonAtomicLong(ce, params.getName()), RAtomicLongRx.class);
    }
    
    @Override
    public RAtomicDoubleRx getAtomicDouble(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonAtomicDouble(this.commandExecutor, name), RAtomicDoubleRx.class);
    }
    
    @Override
    public RAtomicDoubleRx getAtomicDouble(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonAtomicDouble(ce, params.getName()), RAtomicDoubleRx.class);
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
        return new RedissonRemoteService((Codec)params.getCodec(), params.getName(), this.commandExecutor, executorId);
    }
    
    @Override
    public RBitSetRx getBitSet(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBitSet(this.commandExecutor, name), RBitSetRx.class);
    }
    
    @Override
    public RBitSetRx getBitSet(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBitSet(ce, params.getName()), RBitSetRx.class);
    }
    
    @Override
    public <V> RBloomFilterRx<V> getBloomFilter(final String name) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBloomFilter(this.commandExecutor, name), RBloomFilterRx.class);
    }
    
    @Override
    public <V> RBloomFilterRx<V> getBloomFilter(final String name, final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBloomFilter(codec, this.commandExecutor, name), RBloomFilterRx.class);
    }
    
    @Override
    public <V> RBloomFilterRx<V> getBloomFilter(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonBloomFilter((Codec)params.getCodec(), ce, params.getName()), RBloomFilterRx.class);
    }
    
    @Override
    public RFunctionRx getFunction() {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonFuction(this.commandExecutor), RFunctionRx.class);
    }
    
    @Override
    public RFunctionRx getFunction(final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonFuction(this.commandExecutor, codec), RFunctionRx.class);
    }
    
    @Override
    public RFunctionRx getFunction(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonFuction(ce, (Codec)params.getCodec()), RFunctionRx.class);
    }
    
    @Override
    public RScriptRx getScript() {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonScript(this.commandExecutor), RScriptRx.class);
    }
    
    @Override
    public RScriptRx getScript(final Codec codec) {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonScript(this.commandExecutor, codec), RScriptRx.class);
    }
    
    @Override
    public RScriptRx getScript(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonScript(ce, (Codec)params.getCodec()), RScriptRx.class);
    }
    
    @Override
    public RBatchRx createBatch() {
        return this.createBatch(BatchOptions.defaults());
    }
    
    @Override
    public RBatchRx createBatch(final BatchOptions options) {
        return new RedissonBatchRx(this.evictionScheduler, this.connectionManager, this.commandExecutor, options);
    }
    
    @Override
    public RKeysRx getKeys() {
        return RxProxyBuilder.create(this.commandExecutor, new RedissonKeys(this.commandExecutor), new RedissonKeysRx(this.commandExecutor), RKeysRx.class);
    }
    
    @Override
    public RKeysRx getKeys(final KeysOptions options) {
        final KeysParams params = (KeysParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        return RxProxyBuilder.create(this.commandExecutor, new RedissonKeys(ce), new RedissonKeysRx(ce), RKeysRx.class);
    }
    
    @Override
    public Config getConfig() {
        return this.connectionManager.getServiceManager().getCfg();
    }
    
    @Override
    public NodesGroup<Node> getNodesGroup() {
        return new RedisNodes<Node>(this.connectionManager, this.connectionManager.getServiceManager(), this.commandExecutor);
    }
    
    @Override
    public NodesGroup<ClusterNode> getClusterNodesGroup() {
        if (!this.getConfig().isClusterConfig()) {
            throw new IllegalStateException("Redisson not in cluster mode!");
        }
        return new RedisNodes<ClusterNode>(this.connectionManager, this.connectionManager.getServiceManager(), this.commandExecutor);
    }
    
    @Override
    public void shutdown() {
        this.writeBehindService.stop();
        this.connectionManager.shutdown();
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
    public <K, V> RMapCacheRx<K, V> getMapCache(final String name, final Codec codec, final MapCacheOptions<K, V> options) {
        final RedissonMapCache<K, V> map = new RedissonMapCache<K, V>(codec, this.evictionScheduler, this.commandExecutor, name, null, options, this.writeBehindService);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheRx.class);
    }
    
    @Override
    public <K, V> RMapCacheRx<K, V> getMapCache(final String name, final MapCacheOptions<K, V> options) {
        final RMap<K, V> map = new RedissonMapCache<K, V>(this.evictionScheduler, this.commandExecutor, name, null, options, this.writeBehindService);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheRx.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final String name) {
        final RMap<K, V> map = new RedissonMapCacheNative<K, V>(this.commandExecutor, name, null, null, null);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final String name, final Codec codec) {
        final RMap<K, V> map = new RedissonMapCacheNative<K, V>(codec, this.commandExecutor, name, null, null, null);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheRx((RMap<Object, Object>)map, this.commandExecutor), RMapCacheNativeRx.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeRx<K, V> getMapCacheNative(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions<K, V> options) {
        final MapParams<K, V> params = (MapParams)options;
        final MapOptions<K, V> ops = createOptions(params);
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RMap<K, V> map = new RedissonMapCacheNative<K, V>((Codec)params.getCodec(), ce, params.getName(), null, ops, this.writeBehindService);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheRx((RMap<Object, Object>)map, ce), RMapCacheNativeRx.class);
    }
    
    private static <K, V> MapOptions<K, V> createOptions(final MapParams<K, V> params) {
        final MapOptions<K, V> ops = MapOptions.defaults().loader(params.getLoader()).loaderAsync(params.getLoaderAsync()).writer(params.getWriter()).writerAsync(params.getWriterAsync()).writeBehindDelay(params.getWriteBehindDelay()).writeBehindBatchSize(params.getWriteBehindBatchSize()).writerRetryInterval(Duration.ofMillis(params.getWriteRetryInterval()));
        if (params.getWriteMode() != null) {
            ops.writeMode(MapOptions.WriteMode.valueOf(params.getWriteMode().toString()));
        }
        if (params.getWriteRetryAttempts() > 0) {
            ops.writerRetryAttempts(params.getWriteRetryAttempts());
        }
        return ops;
    }
    
    @Override
    public <K, V> RMapRx<K, V> getMap(final String name, final MapOptions<K, V> options) {
        final RMap<K, V> map = new RedissonMap<K, V>(this.commandExecutor, name, null, options, this.writeBehindService);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapRx((RMap<Object, Object>)map, this.commandExecutor), RMapRx.class);
    }
    
    @Override
    public <K, V> RMapRx<K, V> getMap(final String name, final Codec codec, final MapOptions<K, V> options) {
        final RMap<K, V> map = new RedissonMap<K, V>(codec, this.commandExecutor, name, null, options, this.writeBehindService);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapRx((RMap<Object, Object>)map, this.commandExecutor), RMapRx.class);
    }
    
    @Override
    public <K, V> RLocalCachedMapRx<K, V> getLocalCachedMap(final String name, final LocalCachedMapOptions<K, V> options) {
        return this.getLocalCachedMap(name, null, options);
    }
    
    @Override
    public <K, V> RLocalCachedMapRx<K, V> getLocalCachedMap(final String name, final Codec codec, final LocalCachedMapOptions<K, V> options) {
        final RMap<K, V> map = new RedissonLocalCachedMap<K, V>(codec, this.commandExecutor, name, options, this.evictionScheduler, null, this.writeBehindService);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapRx((RMap<Object, Object>)map, this.commandExecutor), RLocalCachedMapRx.class);
    }
    
    @Override
    public <K, V> RLocalCachedMapRx<K, V> getLocalCachedMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.LocalCachedMapOptions<K, V> options) {
        final LocalCachedMapParams<K, V> params = (LocalCachedMapParams)options;
        final LocalCachedMapOptions<K, V> ops = LocalCachedMapOptions.defaults().cacheProvider(LocalCachedMapOptions.CacheProvider.valueOf(params.getCacheProvider().toString())).cacheSize(params.getCacheSize()).storeMode(LocalCachedMapOptions.StoreMode.valueOf(params.getStoreMode().toString())).evictionPolicy(LocalCachedMapOptions.EvictionPolicy.valueOf(params.getEvictionPolicy().toString())).maxIdle(params.getMaxIdleInMillis()).loader(params.getLoader()).loaderAsync(params.getLoaderAsync()).reconnectionStrategy(LocalCachedMapOptions.ReconnectionStrategy.valueOf(params.getReconnectionStrategy().toString())).storeCacheMiss(params.isStoreCacheMiss()).timeToLive(params.getTimeToLiveInMillis()).syncStrategy(LocalCachedMapOptions.SyncStrategy.valueOf(params.getSyncStrategy().toString())).useObjectAsCacheKey(params.isUseObjectAsCacheKey()).useTopicPattern(params.isUseTopicPattern()).expirationEventPolicy(LocalCachedMapOptions.ExpirationEventPolicy.valueOf(params.getExpirationEventPolicy().toString())).writer(params.getWriter()).writerAsync(params.getWriterAsync()).writeBehindDelay(params.getWriteBehindDelay()).writeBehindBatchSize(params.getWriteBehindBatchSize()).writerRetryInterval(Duration.ofMillis(params.getWriteRetryInterval()));
        if (params.getWriteMode() != null) {
            ops.writeMode(MapOptions.WriteMode.valueOf(params.getWriteMode().toString()));
        }
        if (params.getWriteRetryAttempts() > 0) {
            ops.writerRetryAttempts(params.getWriteRetryAttempts());
        }
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RMap<K, V> map = new RedissonLocalCachedMap<K, V>((Codec)params.getCodec(), ce, params.getName(), ops, this.evictionScheduler, null, this.writeBehindService);
        return RxProxyBuilder.create(this.commandExecutor, map, new RedissonMapRx((RMap<Object, Object>)map, ce), RLocalCachedMapRx.class);
    }
    
    @Override
    public <K, V> RLocalCachedMapCacheRx<K, V> getLocalCachedMapCache(final String name, final LocalCachedMapCacheOptions<K, V> options) {
        throw new UnsupportedOperationException("This feature is implemented in the Redisson PRO version. Visit https://redisson.pro");
    }
    
    @Override
    public <K, V> RLocalCachedMapCacheRx<K, V> getLocalCachedMapCache(final String name, final Codec codec, final LocalCachedMapCacheOptions<K, V> options) {
        throw new UnsupportedOperationException("This feature is implemented in the Redisson PRO version. Visit https://redisson.pro");
    }
    
    @Override
    public RTransactionRx createTransaction(final TransactionOptions options) {
        return new RedissonTransactionRx(this.commandExecutor, options);
    }
    
    @Override
    public <V> RBlockingDequeRx<V> getBlockingDeque(final String name) {
        final RedissonBlockingDeque<V> deque = new RedissonBlockingDeque<V>(this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, deque, new RedissonBlockingDequeRx((RedissonBlockingDeque<Object>)deque), RBlockingDequeRx.class);
    }
    
    @Override
    public <V> RBlockingDequeRx<V> getBlockingDeque(final String name, final Codec codec) {
        final RedissonBlockingDeque<V> deque = new RedissonBlockingDeque<V>(codec, this.commandExecutor, name, null);
        return RxProxyBuilder.create(this.commandExecutor, deque, new RedissonBlockingDequeRx((RedissonBlockingDeque<Object>)deque), RBlockingDequeRx.class);
    }
    
    @Override
    public <V> RBlockingDequeRx<V> getBlockingDeque(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonBlockingDeque<V> deque = new RedissonBlockingDeque<V>((Codec)params.getCodec(), ce, params.getName(), null);
        return RxProxyBuilder.create(this.commandExecutor, deque, new RedissonBlockingDequeRx((RedissonBlockingDeque<Object>)deque), RBlockingDequeRx.class);
    }
    
    @Override
    public <V> RTransferQueueRx<V> getTransferQueue(final String name) {
        final String remoteName = RedissonObject.suffixName(name, "remoteService");
        final RRemoteService service = this.getRemoteService(remoteName);
        final RedissonTransferQueue<V> queue = new RedissonTransferQueue<V>(this.commandExecutor, name, service);
        return RxProxyBuilder.create(this.commandExecutor, queue, new RedissonTransferQueueRx((RedissonTransferQueue<Object>)queue), RTransferQueueRx.class);
    }
    
    @Override
    public <V> RTransferQueueRx<V> getTransferQueue(final String name, final Codec codec) {
        final String remoteName = RedissonObject.suffixName(name, "remoteService");
        final RRemoteService service = this.getRemoteService(remoteName);
        final RedissonTransferQueue<V> queue = new RedissonTransferQueue<V>(codec, this.commandExecutor, name, service);
        return RxProxyBuilder.create(this.commandExecutor, queue, new RedissonTransferQueueRx((RedissonTransferQueue<Object>)queue), RTransferQueueRx.class);
    }
    
    @Override
    public <V> RTransferQueueRx<V> getTransferQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final String remoteName = RedissonObject.suffixName(params.getName(), "remoteService");
        final RRemoteService service = this.getRemoteService(remoteName);
        final CommandRxExecutor ce = this.commandExecutor.copy((ObjectParams)params);
        final RedissonTransferQueue<V> queue = new RedissonTransferQueue<V>((Codec)params.getCodec(), ce, params.getName(), service);
        return RxProxyBuilder.create(this.commandExecutor, queue, new RedissonTransferQueueRx((RedissonTransferQueue<Object>)queue), RTransferQueueRx.class);
    }
    
    @Override
    public String getId() {
        return this.commandExecutor.getServiceManager().getId();
    }
}
