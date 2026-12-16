// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import java.util.concurrent.TimeUnit;

@Deprecated
public class LocalCachedMapOptions<K, V> extends MapOptions<K, V>
{
    private ReconnectionStrategy reconnectionStrategy;
    private SyncStrategy syncStrategy;
    private EvictionPolicy evictionPolicy;
    private int cacheSize;
    private long timeToLiveInMillis;
    private long maxIdleInMillis;
    private CacheProvider cacheProvider;
    private StoreMode storeMode;
    private boolean storeCacheMiss;
    private ExpirationEventPolicy expirationEventPolicy;
    private boolean useObjectAsCacheKey;
    private boolean useTopicPattern;
    
    protected LocalCachedMapOptions() {
    }
    
    protected LocalCachedMapOptions(final LocalCachedMapOptions<K, V> copy) {
        this.reconnectionStrategy = copy.reconnectionStrategy;
        this.syncStrategy = copy.syncStrategy;
        this.evictionPolicy = copy.evictionPolicy;
        this.cacheSize = copy.cacheSize;
        this.timeToLiveInMillis = copy.timeToLiveInMillis;
        this.maxIdleInMillis = copy.maxIdleInMillis;
        this.cacheProvider = copy.cacheProvider;
        this.storeMode = copy.storeMode;
        this.storeCacheMiss = copy.storeCacheMiss;
        this.useObjectAsCacheKey = copy.useObjectAsCacheKey;
    }
    
    public static <K, V> LocalCachedMapOptions<K, V> defaults() {
        return new LocalCachedMapOptions<K, V>().cacheSize(0).timeToLive(0L).maxIdle(0L).evictionPolicy(EvictionPolicy.NONE).reconnectionStrategy(ReconnectionStrategy.NONE).cacheProvider(CacheProvider.REDISSON).storeMode(StoreMode.LOCALCACHE_REDIS).syncStrategy(SyncStrategy.INVALIDATE).storeCacheMiss(false).useObjectAsCacheKey(false).useTopicPattern(false).expirationEventPolicy(ExpirationEventPolicy.SUBSCRIBE_WITH_KEYEVENT_PATTERN);
    }
    
    public CacheProvider getCacheProvider() {
        return this.cacheProvider;
    }
    
    public EvictionPolicy getEvictionPolicy() {
        return this.evictionPolicy;
    }
    
    public int getCacheSize() {
        return this.cacheSize;
    }
    
    public long getTimeToLiveInMillis() {
        return this.timeToLiveInMillis;
    }
    
    public long getMaxIdleInMillis() {
        return this.maxIdleInMillis;
    }
    
    public LocalCachedMapOptions<K, V> cacheSize(final int cacheSize) {
        this.cacheSize = cacheSize;
        return this;
    }
    
    public ReconnectionStrategy getReconnectionStrategy() {
        return this.reconnectionStrategy;
    }
    
    public SyncStrategy getSyncStrategy() {
        return this.syncStrategy;
    }
    
    public LocalCachedMapOptions<K, V> reconnectionStrategy(final ReconnectionStrategy reconnectionStrategy) {
        if (reconnectionStrategy == null) {
            throw new NullPointerException("reconnectionStrategy can't be null");
        }
        this.reconnectionStrategy = reconnectionStrategy;
        return this;
    }
    
    public LocalCachedMapOptions<K, V> syncStrategy(final SyncStrategy syncStrategy) {
        if (syncStrategy == null) {
            throw new NullPointerException("syncStrategy can't be null");
        }
        this.syncStrategy = syncStrategy;
        return this;
    }
    
    public LocalCachedMapOptions<K, V> evictionPolicy(final EvictionPolicy evictionPolicy) {
        if (evictionPolicy == null) {
            throw new NullPointerException("evictionPolicy can't be null");
        }
        this.evictionPolicy = evictionPolicy;
        return this;
    }
    
    public LocalCachedMapOptions<K, V> timeToLive(final long timeToLiveInMillis) {
        this.timeToLiveInMillis = timeToLiveInMillis;
        return this;
    }
    
    public LocalCachedMapOptions<K, V> timeToLive(final long timeToLive, final TimeUnit timeUnit) {
        return this.timeToLive(timeUnit.toMillis(timeToLive));
    }
    
    public LocalCachedMapOptions<K, V> maxIdle(final long maxIdleInMillis) {
        this.maxIdleInMillis = maxIdleInMillis;
        return this;
    }
    
    public LocalCachedMapOptions<K, V> maxIdle(final long maxIdle, final TimeUnit timeUnit) {
        return this.maxIdle(timeUnit.toMillis(maxIdle));
    }
    
    public StoreMode getStoreMode() {
        return this.storeMode;
    }
    
    public LocalCachedMapOptions<K, V> storeMode(final StoreMode storeMode) {
        this.storeMode = storeMode;
        return this;
    }
    
    public LocalCachedMapOptions<K, V> cacheProvider(final CacheProvider cacheProvider) {
        this.cacheProvider = cacheProvider;
        return this;
    }
    
    public boolean isStoreCacheMiss() {
        return this.storeCacheMiss;
    }
    
    public boolean isUseObjectAsCacheKey() {
        return this.useObjectAsCacheKey;
    }
    
    public boolean isUseTopicPattern() {
        return this.useTopicPattern;
    }
    
    public LocalCachedMapOptions<K, V> storeCacheMiss(final boolean storeCacheMiss) {
        this.storeCacheMiss = storeCacheMiss;
        return this;
    }
    
    public LocalCachedMapOptions<K, V> useObjectAsCacheKey(final boolean useObjectAsCacheKey) {
        this.useObjectAsCacheKey = useObjectAsCacheKey;
        return this;
    }
    
    public LocalCachedMapOptions<K, V> useTopicPattern(final boolean value) {
        this.useTopicPattern = value;
        return this;
    }
    
    @Deprecated
    public LocalCachedMapOptions<K, V> useKeyEventsPattern(final boolean useKeyEventsPattern) {
        if (useKeyEventsPattern) {
            this.expirationEventPolicy = ExpirationEventPolicy.SUBSCRIBE_WITH_KEYEVENT_PATTERN;
        }
        else {
            this.expirationEventPolicy = ExpirationEventPolicy.SUBSCRIBE_WITH_KEYSPACE_CHANNEL;
        }
        return this;
    }
    
    public LocalCachedMapOptions<K, V> expirationEventPolicy(final ExpirationEventPolicy expirationEventPolicy) {
        this.expirationEventPolicy = expirationEventPolicy;
        return this;
    }
    
    public ExpirationEventPolicy getExpirationEventPolicy() {
        return this.expirationEventPolicy;
    }
    
    @Override
    public LocalCachedMapOptions<K, V> writeBehindBatchSize(final int writeBehindBatchSize) {
        return (LocalCachedMapOptions)super.writeBehindBatchSize(writeBehindBatchSize);
    }
    
    @Override
    public LocalCachedMapOptions<K, V> writeBehindDelay(final int writeBehindDelay) {
        return (LocalCachedMapOptions)super.writeBehindDelay(writeBehindDelay);
    }
    
    @Override
    public LocalCachedMapOptions<K, V> writer(final MapWriter<K, V> writer) {
        return (LocalCachedMapOptions)super.writer(writer);
    }
    
    @Override
    public LocalCachedMapOptions<K, V> writerAsync(final MapWriterAsync<K, V> writer) {
        return (LocalCachedMapOptions)super.writerAsync(writer);
    }
    
    @Override
    public LocalCachedMapOptions<K, V> writeMode(final WriteMode writeMode) {
        return (LocalCachedMapOptions)super.writeMode(writeMode);
    }
    
    @Override
    public LocalCachedMapOptions<K, V> loader(final MapLoader<K, V> loader) {
        return (LocalCachedMapOptions)super.loader(loader);
    }
    
    @Override
    public LocalCachedMapOptions<K, V> loaderAsync(final MapLoaderAsync<K, V> loaderAsync) {
        return (LocalCachedMapOptions)super.loaderAsync(loaderAsync);
    }
    
    @Override
    public LocalCachedMapOptions<K, V> writerRetryAttempts(final int writerRetryAttempts) {
        return (LocalCachedMapOptions)super.writerRetryAttempts(writerRetryAttempts);
    }
    
    @Override
    public LocalCachedMapOptions<K, V> writerRetryInterval(final Duration writerRetryInterval) {
        return (LocalCachedMapOptions)super.writerRetryInterval(writerRetryInterval);
    }
    
    public enum ReconnectionStrategy
    {
        NONE, 
        CLEAR, 
        LOAD;
    }
    
    public enum SyncStrategy
    {
        NONE, 
        INVALIDATE, 
        UPDATE;
    }
    
    public enum EvictionPolicy
    {
        NONE, 
        LRU, 
        LFU, 
        SOFT, 
        WEAK;
    }
    
    public enum CacheProvider
    {
        REDISSON, 
        CAFFEINE;
    }
    
    public enum StoreMode
    {
        LOCALCACHE, 
        LOCALCACHE_REDIS;
    }
    
    public enum ExpirationEventPolicy
    {
        DONT_SUBSCRIBE, 
        SUBSCRIBE_WITH_KEYEVENT_PATTERN, 
        SUBSCRIBE_WITH_KEYSPACE_CHANNEL;
    }
}
