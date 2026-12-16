// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonTransferQueueReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransferQueueReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonBlockingDequeReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingDequeReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonTransactionReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransactionReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.TransactionOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLocalCachedMapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LocalCachedMapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.LocalCachedMapParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLocalCachedMapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LocalCachedMapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ClusterNode;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Node;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodesGroup;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonKeysReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeysReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonBatchReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBatchReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScriptReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFunctionReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBloomFilterReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBitSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRemoteService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicDoubleReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicLongReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonSetCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTimeSeries;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonTimeSeriesReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTimeSeriesReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDequeReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonBlockingQueueReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRingBufferReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueueReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PatternTopicParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PatternTopicOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPatternTopicReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReliableTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonReliableTopicReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReliableTopicReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopicReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonTopicReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RShardedTopicReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonLexSortedSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonMapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapCacheNativeReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonSetMultimapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCacheNativeReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonListMultimapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonSetMultimapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonListMultimapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonListReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RIdGeneratorReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RHyperLogLogReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBucketsReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.JsonBucketParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.JsonBucketOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RJsonBucketReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.JsonCodec;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeys;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucketsReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucketReactive;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheNative;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheNativeReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapCacheParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonMapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCountDownLatchReactive;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFencedLockReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LockOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonReadWriteLockReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLockReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphoreReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphoreReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBinaryStream;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonBinaryStreamReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBinaryStreamReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRateLimiterReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.CommonParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.CommonOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLockReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.RedissonScoredSortedSetReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RGeoReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.OptionalParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.OptionalOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSearchReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ObjectParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PlainParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.PlainOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.ReactiveProxyBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RStreamReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.CommandReactiveExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonReactiveClient;

public final class RedissonReactive implements RedissonReactiveClient
{
    private final WriteBehindService writeBehindService;
    private final EvictionScheduler evictionScheduler;
    private final CommandReactiveExecutor commandExecutor;
    private final ConnectionManager connectionManager;
    
    RedissonReactive(final ConnectionManager connectionManager, final EvictionScheduler evictionScheduler, final WriteBehindService writeBehindService) {
        this.connectionManager = connectionManager;
        RedissonObjectBuilder objectBuilder = null;
        if (connectionManager.getServiceManager().getCfg().isReferenceEnabled()) {
            objectBuilder = new RedissonObjectBuilder(this);
        }
        this.commandExecutor = CommandReactiveExecutor.create(connectionManager, objectBuilder);
        this.evictionScheduler = evictionScheduler;
        this.writeBehindService = writeBehindService;
    }
    
    public CommandReactiveExecutor getCommandExecutor() {
        return this.commandExecutor;
    }
    
    @Override
    public <K, V> RStreamReactive<K, V> getStream(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonStream(this.commandExecutor, name), RStreamReactive.class);
    }
    
    @Override
    public <K, V> RStreamReactive<K, V> getStream(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonStream(codec, this.commandExecutor, name), RStreamReactive.class);
    }
    
    @Override
    public <K, V> RStreamReactive<K, V> getStream(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonStream((Codec)params.getCodec(), ca, params.getName()), RStreamReactive.class);
    }
    
    @Override
    public RSearchReactive getSearch() {
        return this.getSearch((Codec)null);
    }
    
    @Override
    public RSearchReactive getSearch(final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonSearch(codec, this.commandExecutor), RSearchReactive.class);
    }
    
    @Override
    public RSearchReactive getSearch(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonSearch((Codec)params.getCodec(), ca), RSearchReactive.class);
    }
    
    @Override
    public <V> RGeoReactive<V> getGeo(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonGeo(this.commandExecutor, name, null), new RedissonScoredSortedSetReactive(this.commandExecutor, name), RGeoReactive.class);
    }
    
    @Override
    public <V> RGeoReactive<V> getGeo(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonGeo(codec, this.commandExecutor, name, null), new RedissonScoredSortedSetReactive(codec, this.commandExecutor, name), RGeoReactive.class);
    }
    
    @Override
    public <V> RGeoReactive<V> getGeo(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonGeo((Codec)params.getCodec(), ca, params.getName(), null), new RedissonScoredSortedSetReactive((Codec)params.getCodec(), ca, params.getName()), RGeoReactive.class);
    }
    
    @Override
    public RLockReactive getFairLock(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonFairLock(this.commandExecutor, name), RLockReactive.class);
    }
    
    @Override
    public RLockReactive getFairLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonFairLock(ca, params.getName()), RLockReactive.class);
    }
    
    @Override
    public RRateLimiterReactive getRateLimiter(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonRateLimiter(this.commandExecutor, name), RRateLimiterReactive.class);
    }
    
    @Override
    public RRateLimiterReactive getRateLimiter(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonRateLimiter(ca, params.getName()), RRateLimiterReactive.class);
    }
    
    @Override
    public RBinaryStreamReactive getBinaryStream(final String name) {
        final RedissonBinaryStream stream = new RedissonBinaryStream(this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, stream, new RedissonBinaryStreamReactive(this.commandExecutor, stream), RBinaryStreamReactive.class);
    }
    
    @Override
    public RBinaryStreamReactive getBinaryStream(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonBinaryStream stream = new RedissonBinaryStream(ca, params.getName());
        return ReactiveProxyBuilder.create(this.commandExecutor, stream, new RedissonBinaryStreamReactive(ca, stream), RBinaryStreamReactive.class);
    }
    
    @Override
    public RSemaphoreReactive getSemaphore(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonSemaphore(this.commandExecutor, name), RSemaphoreReactive.class);
    }
    
    @Override
    public RSemaphoreReactive getSemaphore(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonSemaphore(ca, params.getName()), RSemaphoreReactive.class);
    }
    
    @Override
    public RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonPermitExpirableSemaphore(this.commandExecutor, name), RPermitExpirableSemaphoreReactive.class);
    }
    
    @Override
    public RPermitExpirableSemaphoreReactive getPermitExpirableSemaphore(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonPermitExpirableSemaphore(ca, params.getName()), RPermitExpirableSemaphoreReactive.class);
    }
    
    @Override
    public RReadWriteLockReactive getReadWriteLock(final String name) {
        return new RedissonReadWriteLockReactive(this.commandExecutor, name);
    }
    
    @Override
    public RReadWriteLockReactive getReadWriteLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return new RedissonReadWriteLockReactive(ca, params.getName());
    }
    
    @Override
    public RLockReactive getLock(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonLock(this.commandExecutor, name), RLockReactive.class);
    }
    
    @Override
    public RLockReactive getLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonLock(ca, params.getName()), RLockReactive.class);
    }
    
    @Override
    public RLockReactive getSpinLock(final String name) {
        return this.getSpinLock(name, LockOptions.defaults());
    }
    
    @Override
    public RLockReactive getSpinLock(final String name, final LockOptions.BackOff backOff) {
        final RedissonSpinLock spinLock = new RedissonSpinLock(this.commandExecutor, name, backOff);
        return ReactiveProxyBuilder.create(this.commandExecutor, spinLock, RLockReactive.class);
    }
    
    @Override
    public RFencedLockReactive getFencedLock(final String name) {
        final RedissonFencedLock lock = new RedissonFencedLock(this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, lock, RFencedLockReactive.class);
    }
    
    @Override
    public RFencedLockReactive getFencedLock(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonFencedLock lock = new RedissonFencedLock(ca, params.getName());
        return ReactiveProxyBuilder.create(this.commandExecutor, lock, RFencedLockReactive.class);
    }
    
    @Override
    public RLockReactive getMultiLock(final RLockReactive... locks) {
        final RLock[] ls = Arrays.stream(locks).map(l -> new RedissonLock(this.commandExecutor, l.getName())).toArray(RLock[]::new);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonMultiLock(ls), RLockReactive.class);
    }
    
    @Override
    public RLockReactive getMultiLock(final String group, final Collection<Object> values) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonFasterMultiLock(this.commandExecutor, group, values), RLockReactive.class);
    }
    
    @Override
    public RLockReactive getMultiLock(final RLock... locks) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonMultiLock(locks), RLockReactive.class);
    }
    
    @Override
    public RLockReactive getRedLock(final RLock... locks) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonRedLock(locks), RLockReactive.class);
    }
    
    @Override
    public RCountDownLatchReactive getCountDownLatch(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonCountDownLatch(this.commandExecutor, name), RCountDownLatchReactive.class);
    }
    
    @Override
    public RCountDownLatchReactive getCountDownLatch(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonCountDownLatch(ca, params.getName()), RCountDownLatchReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheReactive<K, V> getMapCache(final String name, final Codec codec) {
        final RMapCache<K, V> map = new RedissonMapCache<K, V>(codec, this.evictionScheduler, this.commandExecutor, name, null, null, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheReactive<K, V> getMapCache(final String name) {
        final RMapCache<K, V> map = new RedissonMapCache<K, V>(this.evictionScheduler, this.commandExecutor, name, null, null, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheReactive<K, V> getMapCache(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapCacheOptions<K, V> options) {
        final MapCacheParams<K, V> params = (MapCacheParams)options;
        final MapCacheOptions<K, V> ops = createOptions(params);
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RMapCache<K, V> map = new RedissonMapCache<K, V>((Codec)params.getCodec(), this.evictionScheduler, ca, params.getName(), null, ops, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, ca), RMapCacheReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final String name) {
        final RMapCacheNative<K, V> map = new RedissonMapCacheNative<K, V>(this.commandExecutor, name, null, null, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final String name, final Codec codec) {
        final RMapCacheNative<K, V> map = new RedissonMapCacheNative<K, V>(codec, this.commandExecutor, name, null, null, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheNativeReactive<K, V> getMapCacheNative(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions<K, V> options) {
        final MapParams<K, V> params = (MapParams)options;
        final MapOptions<K, V> ops = createOptions(params);
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RMapCacheNative<K, V> map = new RedissonMapCacheNative<K, V>((Codec)params.getCodec(), ca, params.getName(), null, ops, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, ca), RMapCacheNativeReactive.class);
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
    public <V> RBucketReactive<V> getBucket(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBucket(this.commandExecutor, name), RBucketReactive.class);
    }
    
    @Override
    public <V> RBucketReactive<V> getBucket(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBucket(codec, this.commandExecutor, name), RBucketReactive.class);
    }
    
    @Override
    public <V> RBucketReactive<V> getBucket(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBucket((Codec)params.getCodec(), ca, params.getName()), RBucketReactive.class);
    }
    
    @Override
    public RBucketsReactive getBuckets() {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBuckets(this.commandExecutor), RBucketsReactive.class);
    }
    
    @Override
    public RBucketsReactive getBuckets(final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBuckets(codec, this.commandExecutor), RBucketsReactive.class);
    }
    
    @Override
    public RBucketsReactive getBuckets(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBuckets((Codec)params.getCodec(), ca), RBucketsReactive.class);
    }
    
    @Override
    public <V> List<RBucketReactive<V>> findBuckets(final String pattern) {
        final RKeys redissonKeys = new RedissonKeys(this.commandExecutor);
        final Iterable<String> keys = redissonKeys.getKeysByPattern(pattern);
        final List<RBucketReactive<V>> buckets = new ArrayList<RBucketReactive<V>>();
        for (final Object key : keys) {
            if (key != null) {
                buckets.add(this.getBucket(key.toString()));
            }
        }
        return buckets;
    }
    
    @Override
    public <V> RJsonBucketReactive<V> getJsonBucket(final String name, final JsonCodec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonJsonBucket(codec, this.commandExecutor, name), RJsonBucketReactive.class);
    }
    
    @Override
    public <V> RJsonBucketReactive<V> getJsonBucket(final JsonBucketOptions<V> options) {
        final JsonBucketParams<V> params = (JsonBucketParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonJsonBucket((JsonCodec)params.getCodec(), ca, params.getName()), RJsonBucketReactive.class);
    }
    
    @Override
    public RJsonBucketsReactive getJsonBuckets(final JsonCodec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonJsonBuckets(codec, this.commandExecutor), RJsonBucketsReactive.class);
    }
    
    @Override
    public <V> RHyperLogLogReactive<V> getHyperLogLog(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonHyperLogLog(this.commandExecutor, name), RHyperLogLogReactive.class);
    }
    
    @Override
    public <V> RHyperLogLogReactive<V> getHyperLogLog(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonHyperLogLog(codec, this.commandExecutor, name), RHyperLogLogReactive.class);
    }
    
    @Override
    public <V> RHyperLogLogReactive<V> getHyperLogLog(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonHyperLogLog((Codec)params.getCodec(), ca, params.getName()), RHyperLogLogReactive.class);
    }
    
    @Override
    public RIdGeneratorReactive getIdGenerator(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonIdGenerator(this.commandExecutor, name), RIdGeneratorReactive.class);
    }
    
    @Override
    public RIdGeneratorReactive getIdGenerator(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonIdGenerator(ca, params.getName()), RIdGeneratorReactive.class);
    }
    
    @Override
    public <V> RListReactive<V> getList(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonList(this.commandExecutor, name, null), new RedissonListReactive(this.commandExecutor, name), RListReactive.class);
    }
    
    @Override
    public <V> RListReactive<V> getList(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonList(codec, this.commandExecutor, name, null), new RedissonListReactive(codec, this.commandExecutor, name), RListReactive.class);
    }
    
    @Override
    public <V> RListReactive<V> getList(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonList((Codec)params.getCodec(), ca, params.getName(), null), new RedissonListReactive((Codec)params.getCodec(), ca, params.getName()), RListReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapReactive<K, V> getListMultimap(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonListMultimap(this.commandExecutor, name), new RedissonListMultimapReactive(this.commandExecutor, name), RListMultimapReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapReactive<K, V> getListMultimap(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonListMultimap(codec, this.commandExecutor, name), new RedissonListMultimapReactive(codec, this.commandExecutor, name), RListMultimapReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapReactive<K, V> getListMultimap(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonListMultimap((Codec)params.getCodec(), ca, params.getName()), new RedissonListMultimapReactive((Codec)params.getCodec(), ca, params.getName()), RListMultimapReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapReactive<K, V> getSetMultimap(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonSetMultimap(this.commandExecutor, name), new RedissonSetMultimapReactive(this.commandExecutor, name, this), RSetMultimapReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapReactive<K, V> getSetMultimap(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonSetMultimap(codec, this.commandExecutor, name), new RedissonSetMultimapReactive(codec, this.commandExecutor, name, this), RSetMultimapReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapReactive<K, V> getSetMultimap(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonSetMultimap((Codec)params.getCodec(), ca, params.getName()), new RedissonSetMultimapReactive((Codec)params.getCodec(), ca, params.getName(), this), RSetMultimapReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheReactive<K, V> getListMultimapCache(final String name) {
        final RedissonListMultimapCache<K, V> listMultimap = new RedissonListMultimapCache<K, V>(this.evictionScheduler, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheReactive<K, V> getListMultimapCache(final String name, final Codec codec) {
        final RedissonListMultimapCache<K, V> listMultimap = new RedissonListMultimapCache<K, V>(this.evictionScheduler, codec, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheReactive<K, V> getListMultimapCache(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonListMultimapCache<K, V> listMultimap = new RedissonListMultimapCache<K, V>(this.evictionScheduler, (Codec)params.getCodec(), ca, params.getName());
        return ReactiveProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)listMultimap, ca), RListMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheNativeReactive<K, V> getListMultimapCacheNative(final String name) {
        final RedissonListMultimapCacheNative<K, V> listMultimap = new RedissonListMultimapCacheNative<K, V>(this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheNativeReactive<K, V> getListMultimapCacheNative(final String name, final Codec codec) {
        final RedissonListMultimapCacheNative<K, V> listMultimap = new RedissonListMultimapCacheNative<K, V>(codec, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)listMultimap, this.commandExecutor), RListMultimapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RListMultimapCacheNativeReactive<K, V> getListMultimapCacheNative(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonListMultimapCacheNative<K, V> listMultimap = new RedissonListMultimapCacheNative<K, V>((Codec)params.getCodec(), ca, params.getName());
        return ReactiveProxyBuilder.create(this.commandExecutor, listMultimap, new RedissonListMultimapCacheReactive((RListMultimap<Object, Object>)listMultimap, ca), RListMultimapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final String name) {
        final RedissonSetMultimapCache<K, V> setMultimap = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final String name, final Codec codec) {
        final RedissonSetMultimapCache<K, V> setMultimap = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, codec, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheReactive<K, V> getSetMultimapCache(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonSetMultimapCache<K, V> setMultimap = new RedissonSetMultimapCache<K, V>(this.evictionScheduler, (Codec)params.getCodec(), ca, params.getName());
        return ReactiveProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)setMultimap, ca, this), RSetMultimapCacheReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheNativeReactive<K, V> getSetMultimapCacheNative(final String name) {
        final RedissonSetMultimapCacheNative<K, V> setMultimap = new RedissonSetMultimapCacheNative<K, V>(this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheNativeReactive<K, V> getSetMultimapCacheNative(final String name, final Codec codec) {
        final RedissonSetMultimapCacheNative<K, V> setMultimap = new RedissonSetMultimapCacheNative<K, V>(codec, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)setMultimap, this.commandExecutor, this), RSetMultimapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RSetMultimapCacheNativeReactive<K, V> getSetMultimapCacheNative(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonSetMultimapCacheNative<K, V> setMultimap = new RedissonSetMultimapCacheNative<K, V>((Codec)params.getCodec(), ca, params.getName());
        return ReactiveProxyBuilder.create(this.commandExecutor, setMultimap, new RedissonSetMultimapCacheReactive((RSetMultimap<Object, Object>)setMultimap, ca, this), RSetMultimapCacheNativeReactive.class);
    }
    
    @Override
    public <K, V> RMapReactive<K, V> getMap(final String name) {
        final RedissonMap<K, V> map = new RedissonMap<K, V>(this.commandExecutor, name, null, null, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapReactive((RMap<Object, Object>)map, this.commandExecutor), RMapReactive.class);
    }
    
    @Override
    public <K, V> RMapReactive<K, V> getMap(final String name, final Codec codec) {
        final RedissonMap<K, V> map = new RedissonMap<K, V>(codec, this.commandExecutor, name, null, null, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapReactive((RMap<Object, Object>)map, this.commandExecutor), RMapReactive.class);
    }
    
    @Override
    public <K, V> RMapReactive<K, V> getMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.MapOptions<K, V> options) {
        final MapParams<K, V> params = (MapParams)options;
        final MapOptions<K, V> ops = createOptions(params);
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonMap<K, V> map = new RedissonMap<K, V>((Codec)params.getCodec(), ca, params.getName(), null, ops, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapReactive((RMap<Object, Object>)map, ca), RMapReactive.class);
    }
    
    @Override
    public <V> RSetReactive<V> getSet(final String name) {
        final RedissonSet<V> set = new RedissonSet<V>(this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonSetReactive((RSet<Object>)set, this), RSetReactive.class);
    }
    
    @Override
    public <V> RSetReactive<V> getSet(final String name, final Codec codec) {
        final RedissonSet<V> set = new RedissonSet<V>(codec, this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonSetReactive((RSet<Object>)set, this), RSetReactive.class);
    }
    
    @Override
    public <V> RSetReactive<V> getSet(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonSet<V> set = new RedissonSet<V>((Codec)params.getCodec(), ca, params.getName(), null);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonSetReactive((RSet<Object>)set, this), RSetReactive.class);
    }
    
    @Override
    public <V> RScoredSortedSetReactive<V> getScoredSortedSet(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonScoredSortedSet(this.commandExecutor, name, null), new RedissonScoredSortedSetReactive(this.commandExecutor, name), RScoredSortedSetReactive.class);
    }
    
    @Override
    public <V> RScoredSortedSetReactive<V> getScoredSortedSet(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonScoredSortedSet(codec, this.commandExecutor, name, null), new RedissonScoredSortedSetReactive(codec, this.commandExecutor, name), RScoredSortedSetReactive.class);
    }
    
    @Override
    public <V> RScoredSortedSetReactive<V> getScoredSortedSet(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonScoredSortedSet((Codec)params.getCodec(), ca, params.getName(), null), new RedissonScoredSortedSetReactive((Codec)params.getCodec(), ca, params.getName()), RScoredSortedSetReactive.class);
    }
    
    @Override
    public RLexSortedSetReactive getLexSortedSet(final String name) {
        final RedissonLexSortedSet set = new RedissonLexSortedSet(this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonLexSortedSetReactive(set), RLexSortedSetReactive.class);
    }
    
    @Override
    public RLexSortedSetReactive getLexSortedSet(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonLexSortedSet set = new RedissonLexSortedSet(ca, params.getName(), null);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonLexSortedSetReactive(set), RLexSortedSetReactive.class);
    }
    
    @Override
    public RShardedTopicReactive getShardedTopic(final String name) {
        final RedissonShardedTopic topic = new RedissonShardedTopic(this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicReactive(topic), RShardedTopicReactive.class);
    }
    
    @Override
    public RShardedTopicReactive getShardedTopic(final String name, final Codec codec) {
        final RedissonShardedTopic topic = new RedissonShardedTopic(codec, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicReactive(topic), RShardedTopicReactive.class);
    }
    
    @Override
    public RShardedTopicReactive getShardedTopic(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonShardedTopic topic = new RedissonShardedTopic((Codec)params.getCodec(), ca, params.getName());
        return ReactiveProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicReactive(topic), RShardedTopicReactive.class);
    }
    
    @Override
    public RTopicReactive getTopic(final String name) {
        final RedissonTopic topic = new RedissonTopic(this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicReactive(topic), RTopicReactive.class);
    }
    
    @Override
    public RTopicReactive getTopic(final String name, final Codec codec) {
        final RedissonTopic topic = new RedissonTopic(codec, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicReactive(topic), RTopicReactive.class);
    }
    
    @Override
    public RTopicReactive getTopic(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonTopic topic = new RedissonTopic((Codec)params.getCodec(), ca, params.getName());
        return ReactiveProxyBuilder.create(this.commandExecutor, topic, new RedissonTopicReactive(topic), RTopicReactive.class);
    }
    
    @Override
    public RReliableTopicReactive getReliableTopic(final String name) {
        final RedissonReliableTopic topic = new RedissonReliableTopic(this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, topic, new RedissonReliableTopicReactive(topic), RReliableTopicReactive.class);
    }
    
    @Override
    public RReliableTopicReactive getReliableTopic(final String name, final Codec codec) {
        final RedissonReliableTopic topic = new RedissonReliableTopic(codec, this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, topic, new RedissonReliableTopicReactive(topic), RReliableTopicReactive.class);
    }
    
    @Override
    public RReliableTopicReactive getReliableTopic(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonReliableTopic topic = new RedissonReliableTopic((Codec)params.getCodec(), ca, params.getName(), null);
        return ReactiveProxyBuilder.create(this.commandExecutor, topic, new RedissonReliableTopicReactive(topic), RReliableTopicReactive.class);
    }
    
    @Override
    public RPatternTopicReactive getPatternTopic(final String pattern) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonPatternTopic(this.commandExecutor, pattern), RPatternTopicReactive.class);
    }
    
    @Override
    public RPatternTopicReactive getPatternTopic(final String pattern, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonPatternTopic(codec, this.commandExecutor, pattern), RPatternTopicReactive.class);
    }
    
    @Override
    public RPatternTopicReactive getPatternTopic(final PatternTopicOptions options) {
        final PatternTopicParams params = (PatternTopicParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonPatternTopic((Codec)params.getCodec(), ca, params.getPattern()), RPatternTopicReactive.class);
    }
    
    @Override
    public <V> RQueueReactive<V> getQueue(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonQueue(this.commandExecutor, name, null), new RedissonListReactive(this.commandExecutor, name), RQueueReactive.class);
    }
    
    @Override
    public <V> RQueueReactive<V> getQueue(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonQueue(codec, this.commandExecutor, name, null), new RedissonListReactive(codec, this.commandExecutor, name), RQueueReactive.class);
    }
    
    @Override
    public <V> RQueueReactive<V> getQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonQueue((Codec)params.getCodec(), ca, params.getName(), null), new RedissonListReactive((Codec)params.getCodec(), ca, params.getName()), RQueueReactive.class);
    }
    
    @Override
    public <V> RRingBufferReactive<V> getRingBuffer(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonRingBuffer(this.commandExecutor, name, null), RRingBufferReactive.class);
    }
    
    @Override
    public <V> RRingBufferReactive<V> getRingBuffer(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonRingBuffer(codec, this.commandExecutor, name, null), RRingBufferReactive.class);
    }
    
    @Override
    public <V> RRingBufferReactive<V> getRingBuffer(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonRingBuffer((Codec)params.getCodec(), ca, params.getName(), null), RRingBufferReactive.class);
    }
    
    @Override
    public <V> RBlockingQueueReactive<V> getBlockingQueue(final String name) {
        final RedissonBlockingQueue<V> queue = new RedissonBlockingQueue<V>(this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, queue, new RedissonBlockingQueueReactive((RBlockingQueue<Object>)queue), RBlockingQueueReactive.class);
    }
    
    @Override
    public <V> RBlockingQueueReactive<V> getBlockingQueue(final String name, final Codec codec) {
        final RedissonBlockingQueue<V> queue = new RedissonBlockingQueue<V>(codec, this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, queue, new RedissonBlockingQueueReactive((RBlockingQueue<Object>)queue), RBlockingQueueReactive.class);
    }
    
    @Override
    public <V> RBlockingQueueReactive<V> getBlockingQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonBlockingQueue<V> queue = new RedissonBlockingQueue<V>((Codec)params.getCodec(), ca, params.getName(), null);
        return ReactiveProxyBuilder.create(this.commandExecutor, queue, new RedissonBlockingQueueReactive((RBlockingQueue<Object>)queue), RBlockingQueueReactive.class);
    }
    
    @Override
    public <V> RDequeReactive<V> getDeque(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonDeque(this.commandExecutor, name, null), new RedissonListReactive(this.commandExecutor, name), RDequeReactive.class);
    }
    
    @Override
    public <V> RDequeReactive<V> getDeque(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonDeque(codec, this.commandExecutor, name, null), new RedissonListReactive(codec, this.commandExecutor, name), RDequeReactive.class);
    }
    
    @Override
    public <V> RDequeReactive<V> getDeque(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonDeque((Codec)params.getCodec(), ca, params.getName(), null), new RedissonListReactive((Codec)params.getCodec(), ca, params.getName()), RDequeReactive.class);
    }
    
    @Override
    public <V, L> RTimeSeriesReactive<V, L> getTimeSeries(final String name) {
        final RTimeSeries<V, L> timeSeries = new RedissonTimeSeries<V, L>(this.evictionScheduler, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, timeSeries, new RedissonTimeSeriesReactive((RTimeSeries<Object, Object>)timeSeries, this), RTimeSeriesReactive.class);
    }
    
    @Override
    public <V, L> RTimeSeriesReactive<V, L> getTimeSeries(final String name, final Codec codec) {
        final RTimeSeries<V, L> timeSeries = new RedissonTimeSeries<V, L>(codec, this.evictionScheduler, this.commandExecutor, name);
        return ReactiveProxyBuilder.create(this.commandExecutor, timeSeries, new RedissonTimeSeriesReactive((RTimeSeries<Object, Object>)timeSeries, this), RTimeSeriesReactive.class);
    }
    
    @Override
    public <V, L> RTimeSeriesReactive<V, L> getTimeSeries(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RTimeSeries<V, L> timeSeries = new RedissonTimeSeries<V, L>((Codec)params.getCodec(), this.evictionScheduler, ca, params.getName());
        return ReactiveProxyBuilder.create(this.commandExecutor, timeSeries, new RedissonTimeSeriesReactive((RTimeSeries<Object, Object>)timeSeries, this), RTimeSeriesReactive.class);
    }
    
    @Override
    public <V> RSetCacheReactive<V> getSetCache(final String name) {
        final RSetCache<V> set = new RedissonSetCache<V>(this.evictionScheduler, this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonSetCacheReactive((RSetCache<Object>)set, this), RSetCacheReactive.class);
    }
    
    @Override
    public <V> RSetCacheReactive<V> getSetCache(final String name, final Codec codec) {
        final RSetCache<V> set = new RedissonSetCache<V>(codec, this.evictionScheduler, this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonSetCacheReactive((RSetCache<Object>)set, this), RSetCacheReactive.class);
    }
    
    @Override
    public <V> RSetCacheReactive<V> getSetCache(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RSetCache<V> set = new RedissonSetCache<V>((Codec)params.getCodec(), this.evictionScheduler, ca, params.getName(), null);
        return ReactiveProxyBuilder.create(this.commandExecutor, set, new RedissonSetCacheReactive((RSetCache<Object>)set, this), RSetCacheReactive.class);
    }
    
    @Override
    public RAtomicLongReactive getAtomicLong(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonAtomicLong(this.commandExecutor, name), RAtomicLongReactive.class);
    }
    
    @Override
    public RAtomicLongReactive getAtomicLong(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonAtomicLong(ca, params.getName()), RAtomicLongReactive.class);
    }
    
    @Override
    public RAtomicDoubleReactive getAtomicDouble(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonAtomicDouble(this.commandExecutor, name), RAtomicDoubleReactive.class);
    }
    
    @Override
    public RAtomicDoubleReactive getAtomicDouble(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonAtomicDouble(ca, params.getName()), RAtomicDoubleReactive.class);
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
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        String executorId = this.connectionManager.getServiceManager().getId();
        if (params.getCodec() != null && params.getCodec() != this.connectionManager.getServiceManager().getCfg().getCodec()) {
            executorId = executorId + ":" + params.getName();
        }
        return new RedissonRemoteService((Codec)params.getCodec(), params.getName(), ca, executorId);
    }
    
    @Override
    public RBitSetReactive getBitSet(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBitSet(this.commandExecutor, name), RBitSetReactive.class);
    }
    
    @Override
    public RBitSetReactive getBitSet(final CommonOptions options) {
        final CommonParams params = (CommonParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBitSet(ca, params.getName()), RBitSetReactive.class);
    }
    
    @Override
    public <V> RBloomFilterReactive<V> getBloomFilter(final String name) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBloomFilter(this.commandExecutor, name), RBloomFilterReactive.class);
    }
    
    @Override
    public <V> RBloomFilterReactive<V> getBloomFilter(final String name, final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBloomFilter(codec, this.commandExecutor, name), RBloomFilterReactive.class);
    }
    
    @Override
    public <V> RBloomFilterReactive<V> getBloomFilter(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonBloomFilter((Codec)params.getCodec(), ca, params.getName()), RBloomFilterReactive.class);
    }
    
    @Override
    public RFunctionReactive getFunction() {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonFuction(this.commandExecutor), RFunctionReactive.class);
    }
    
    @Override
    public RFunctionReactive getFunction(final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonFuction(this.commandExecutor, codec), RFunctionReactive.class);
    }
    
    @Override
    public RFunctionReactive getFunction(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonFuction(ca, (Codec)params.getCodec()), RFunctionReactive.class);
    }
    
    @Override
    public RScriptReactive getScript() {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonScript(this.commandExecutor), RScriptReactive.class);
    }
    
    @Override
    public RScriptReactive getScript(final Codec codec) {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonScript(this.commandExecutor, codec), RScriptReactive.class);
    }
    
    @Override
    public RScriptReactive getScript(final OptionalOptions options) {
        final OptionalParams params = (OptionalParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonScript(ca, (Codec)params.getCodec()), RScriptReactive.class);
    }
    
    @Override
    public RBatchReactive createBatch(final BatchOptions options) {
        return new RedissonBatchReactive(this.evictionScheduler, this.connectionManager, this.commandExecutor, options);
    }
    
    @Override
    public RBatchReactive createBatch() {
        return this.createBatch(BatchOptions.defaults());
    }
    
    @Override
    public RKeysReactive getKeys() {
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonKeys(this.commandExecutor), new RedissonKeysReactive(this.commandExecutor), RKeysReactive.class);
    }
    
    @Override
    public RKeysReactive getKeys(final KeysOptions options) {
        final KeysParams params = (KeysParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        return ReactiveProxyBuilder.create(this.commandExecutor, new RedissonKeys(ca), new RedissonKeysReactive(ca), RKeysReactive.class);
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
    public <K, V> RMapCacheReactive<K, V> getMapCache(final String name, final Codec codec, final MapCacheOptions<K, V> options) {
        final RMapCache<K, V> map = new RedissonMapCache<K, V>(codec, this.evictionScheduler, this.commandExecutor, name, null, options, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheReactive.class);
    }
    
    @Override
    public <K, V> RMapCacheReactive<K, V> getMapCache(final String name, final MapCacheOptions<K, V> options) {
        final RMapCache<K, V> map = new RedissonMapCache<K, V>(this.evictionScheduler, this.commandExecutor, name, null, options, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapCacheReactive((RMap<Object, Object>)map, this.commandExecutor), RMapCacheReactive.class);
    }
    
    @Override
    public <K, V> RMapReactive<K, V> getMap(final String name, final MapOptions<K, V> options) {
        final RMap<K, V> map = new RedissonMap<K, V>(this.commandExecutor, name, null, options, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapReactive((RMap<Object, Object>)map, this.commandExecutor), RMapReactive.class);
    }
    
    @Override
    public <K, V> RMapReactive<K, V> getMap(final String name, final Codec codec, final MapOptions<K, V> options) {
        final RMap<K, V> map = new RedissonMap<K, V>(codec, this.commandExecutor, name, null, options, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapReactive((RMap<Object, Object>)map, this.commandExecutor), RMapReactive.class);
    }
    
    @Override
    public <K, V> RLocalCachedMapReactive<K, V> getLocalCachedMap(final String name, final LocalCachedMapOptions<K, V> options) {
        return this.getLocalCachedMap(name, null, options);
    }
    
    @Override
    public <K, V> RLocalCachedMapReactive<K, V> getLocalCachedMap(final String name, final Codec codec, final LocalCachedMapOptions<K, V> options) {
        final RMap<K, V> map = new RedissonLocalCachedMap<K, V>(codec, this.commandExecutor, name, options, this.evictionScheduler, null, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapReactive((RMap<Object, Object>)map, this.commandExecutor), RLocalCachedMapReactive.class);
    }
    
    @Override
    public <K, V> RLocalCachedMapReactive<K, V> getLocalCachedMap(final ru.elementcraft.commons.__libraries__.org.redisson.api.options.LocalCachedMapOptions<K, V> options) {
        final LocalCachedMapParams<K, V> params = (LocalCachedMapParams)options;
        final LocalCachedMapOptions<K, V> ops = LocalCachedMapOptions.defaults().cacheProvider(LocalCachedMapOptions.CacheProvider.valueOf(params.getCacheProvider().toString())).cacheSize(params.getCacheSize()).storeMode(LocalCachedMapOptions.StoreMode.valueOf(params.getStoreMode().toString())).evictionPolicy(LocalCachedMapOptions.EvictionPolicy.valueOf(params.getEvictionPolicy().toString())).maxIdle(params.getMaxIdleInMillis()).loader(params.getLoader()).loaderAsync(params.getLoaderAsync()).reconnectionStrategy(LocalCachedMapOptions.ReconnectionStrategy.valueOf(params.getReconnectionStrategy().toString())).storeCacheMiss(params.isStoreCacheMiss()).timeToLive(params.getTimeToLiveInMillis()).syncStrategy(LocalCachedMapOptions.SyncStrategy.valueOf(params.getSyncStrategy().toString())).useObjectAsCacheKey(params.isUseObjectAsCacheKey()).useTopicPattern(params.isUseTopicPattern()).expirationEventPolicy(LocalCachedMapOptions.ExpirationEventPolicy.valueOf(params.getExpirationEventPolicy().toString())).writer(params.getWriter()).writerAsync(params.getWriterAsync()).writeBehindDelay(params.getWriteBehindDelay()).writeBehindBatchSize(params.getWriteBehindBatchSize()).writerRetryInterval(Duration.ofMillis(params.getWriteRetryInterval()));
        if (params.getWriteMode() != null) {
            ops.writeMode(MapOptions.WriteMode.valueOf(params.getWriteMode().toString()));
        }
        if (params.getWriteRetryAttempts() > 0) {
            ops.writerRetryAttempts(params.getWriteRetryAttempts());
        }
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RMap<K, V> map = new RedissonLocalCachedMap<K, V>((Codec)params.getCodec(), ca, params.getName(), ops, this.evictionScheduler, null, this.writeBehindService);
        return ReactiveProxyBuilder.create(this.commandExecutor, map, new RedissonMapReactive((RMap<Object, Object>)map, ca), RLocalCachedMapReactive.class);
    }
    
    @Override
    public <K, V> RLocalCachedMapCacheReactive<K, V> getLocalCachedMapCache(final String name, final LocalCachedMapCacheOptions<K, V> options) {
        throw new UnsupportedOperationException("This feature is implemented in the Redisson PRO version. Visit https://redisson.pro");
    }
    
    @Override
    public <K, V> RLocalCachedMapCacheReactive<K, V> getLocalCachedMapCache(final String name, final Codec codec, final LocalCachedMapCacheOptions<K, V> options) {
        throw new UnsupportedOperationException("This feature is implemented in the Redisson PRO version. Visit https://redisson.pro");
    }
    
    @Override
    public RTransactionReactive createTransaction(final TransactionOptions options) {
        return new RedissonTransactionReactive(this.commandExecutor, options);
    }
    
    @Override
    public <V> RBlockingDequeReactive<V> getBlockingDeque(final String name) {
        final RedissonBlockingDeque<V> deque = new RedissonBlockingDeque<V>(this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, deque, new RedissonBlockingDequeReactive((RedissonBlockingDeque<Object>)deque), RBlockingDequeReactive.class);
    }
    
    @Override
    public <V> RBlockingDequeReactive<V> getBlockingDeque(final String name, final Codec codec) {
        final RedissonBlockingDeque<V> deque = new RedissonBlockingDeque<V>(codec, this.commandExecutor, name, null);
        return ReactiveProxyBuilder.create(this.commandExecutor, deque, new RedissonBlockingDequeReactive((RedissonBlockingDeque<Object>)deque), RBlockingDequeReactive.class);
    }
    
    @Override
    public <V> RBlockingDequeReactive<V> getBlockingDeque(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final RedissonBlockingDeque<V> deque = new RedissonBlockingDeque<V>((Codec)params.getCodec(), ca, params.getName(), null);
        return ReactiveProxyBuilder.create(this.commandExecutor, deque, new RedissonBlockingDequeReactive((RedissonBlockingDeque<Object>)deque), RBlockingDequeReactive.class);
    }
    
    @Override
    public <V> RTransferQueueReactive<V> getTransferQueue(final String name) {
        final String remoteName = RedissonObject.suffixName(name, "remoteService");
        final RRemoteService service = this.getRemoteService(remoteName);
        final RedissonTransferQueue<V> queue = new RedissonTransferQueue<V>(this.commandExecutor, name, service);
        return ReactiveProxyBuilder.create(this.commandExecutor, queue, new RedissonTransferQueueReactive((RedissonTransferQueue<Object>)queue), RTransferQueueReactive.class);
    }
    
    @Override
    public <V> RTransferQueueReactive<V> getTransferQueue(final String name, final Codec codec) {
        final String remoteName = RedissonObject.suffixName(name, "remoteService");
        final RRemoteService service = this.getRemoteService(remoteName);
        final RedissonTransferQueue<V> queue = new RedissonTransferQueue<V>(codec, this.commandExecutor, name, service);
        return ReactiveProxyBuilder.create(this.commandExecutor, queue, new RedissonTransferQueueReactive((RedissonTransferQueue<Object>)queue), RTransferQueueReactive.class);
    }
    
    @Override
    public <V> RTransferQueueReactive<V> getTransferQueue(final PlainOptions options) {
        final PlainParams params = (PlainParams)options;
        final CommandReactiveExecutor ca = this.commandExecutor.copy((ObjectParams)params);
        final String remoteName = RedissonObject.suffixName(params.getName(), "remoteService");
        final RRemoteService service = this.getRemoteService(remoteName);
        final RedissonTransferQueue<V> queue = new RedissonTransferQueue<V>((Codec)params.getCodec(), ca, params.getName(), service);
        return ReactiveProxyBuilder.create(this.commandExecutor, queue, new RedissonTransferQueueReactive((RedissonTransferQueue<Object>)queue), RTransferQueueReactive.class);
    }
    
    @Override
    public String getId() {
        return this.commandExecutor.getServiceManager().getId();
    }
}
