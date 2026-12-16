// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import java.util.concurrent.TimeUnit;

public class LocalCachedMapCacheOptions<K, V> extends MapCacheOptions<K, V>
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
    private boolean useKeyEventsPattern;
    
    protected LocalCachedMapCacheOptions() {
    }
    
    protected LocalCachedMapCacheOptions(final LocalCachedMapCacheOptions<K, V> copy) {
        this.reconnectionStrategy = copy.reconnectionStrategy;
        this.syncStrategy = copy.syncStrategy;
        this.evictionPolicy = copy.evictionPolicy;
        this.cacheSize = copy.cacheSize;
        this.timeToLiveInMillis = copy.timeToLiveInMillis;
        this.maxIdleInMillis = copy.maxIdleInMillis;
        this.cacheProvider = copy.cacheProvider;
        this.storeMode = copy.storeMode;
        this.storeCacheMiss = copy.storeCacheMiss;
    }
    
    public static <K, V> LocalCachedMapCacheOptions<K, V> defaults() {
        return new LocalCachedMapCacheOptions<K, V>().cacheSize(0).timeToLive(0L).maxIdle(0L).evictionPolicy(EvictionPolicy.NONE).reconnectionStrategy(ReconnectionStrategy.NONE).cacheProvider(CacheProvider.REDISSON).storeMode(StoreMode.LOCALCACHE_REDIS).syncStrategy(SyncStrategy.INVALIDATE).storeCacheMiss(false).useKeyEventsPattern(true);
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
    
    public LocalCachedMapCacheOptions<K, V> cacheSize(final int cacheSize) {
        this.cacheSize = cacheSize;
        return this;
    }
    
    public ReconnectionStrategy getReconnectionStrategy() {
        return this.reconnectionStrategy;
    }
    
    public SyncStrategy getSyncStrategy() {
        return this.syncStrategy;
    }
    
    public LocalCachedMapCacheOptions<K, V> reconnectionStrategy(final ReconnectionStrategy reconnectionStrategy) {
        if (reconnectionStrategy == null) {
            throw new NullPointerException("reconnectionStrategy can't be null");
        }
        this.reconnectionStrategy = reconnectionStrategy;
        return this;
    }
    
    public LocalCachedMapCacheOptions<K, V> syncStrategy(final SyncStrategy syncStrategy) {
        if (syncStrategy == null) {
            throw new NullPointerException("syncStrategy can't be null");
        }
        this.syncStrategy = syncStrategy;
        return this;
    }
    
    public LocalCachedMapCacheOptions<K, V> evictionPolicy(final EvictionPolicy evictionPolicy) {
        if (evictionPolicy == null) {
            throw new NullPointerException("evictionPolicy can't be null");
        }
        this.evictionPolicy = evictionPolicy;
        return this;
    }
    
    public LocalCachedMapCacheOptions<K, V> timeToLive(final long timeToLiveInMillis) {
        this.timeToLiveInMillis = timeToLiveInMillis;
        return this;
    }
    
    public LocalCachedMapCacheOptions<K, V> timeToLive(final long timeToLive, final TimeUnit timeUnit) {
        return this.timeToLive(timeUnit.toMillis(timeToLive));
    }
    
    public LocalCachedMapCacheOptions<K, V> maxIdle(final long maxIdleInMillis) {
        this.maxIdleInMillis = maxIdleInMillis;
        return this;
    }
    
    public LocalCachedMapCacheOptions<K, V> maxIdle(final long maxIdle, final TimeUnit timeUnit) {
        return this.maxIdle(timeUnit.toMillis(maxIdle));
    }
    
    public StoreMode getStoreMode() {
        return this.storeMode;
    }
    
    public LocalCachedMapCacheOptions<K, V> storeMode(final StoreMode storeMode) {
        this.storeMode = storeMode;
        return this;
    }
    
    public LocalCachedMapCacheOptions<K, V> cacheProvider(final CacheProvider cacheProvider) {
        this.cacheProvider = cacheProvider;
        return this;
    }
    
    public boolean isStoreCacheMiss() {
        return this.storeCacheMiss;
    }
    
    public LocalCachedMapCacheOptions<K, V> storeCacheMiss(final boolean storeCacheMiss) {
        this.storeCacheMiss = storeCacheMiss;
        return this;
    }
    
    public boolean isUseKeyEventsPattern() {
        return this.useKeyEventsPattern;
    }
    
    public LocalCachedMapCacheOptions<K, V> useKeyEventsPattern(final boolean useKeyEventsPattern) {
        this.useKeyEventsPattern = useKeyEventsPattern;
        return this;
    }
    
    @Override
    public LocalCachedMapCacheOptions<K, V> writeBehindBatchSize(final int writeBehindBatchSize) {
        return (LocalCachedMapCacheOptions)super.writeBehindBatchSize(writeBehindBatchSize);
    }
    
    @Override
    public LocalCachedMapCacheOptions<K, V> writeBehindDelay(final int writeBehindDelay) {
        return (LocalCachedMapCacheOptions)super.writeBehindDelay(writeBehindDelay);
    }
    
    @Override
    public LocalCachedMapCacheOptions<K, V> writer(final MapWriter<K, V> writer) {
        return (LocalCachedMapCacheOptions)super.writer(writer);
    }
    
    @Override
    public LocalCachedMapCacheOptions<K, V> writerAsync(final MapWriterAsync<K, V> writer) {
        return (LocalCachedMapCacheOptions)super.writerAsync(writer);
    }
    
    @Override
    public LocalCachedMapCacheOptions<K, V> writeMode(final WriteMode writeMode) {
        return (LocalCachedMapCacheOptions)super.writeMode(writeMode);
    }
    
    @Override
    public LocalCachedMapCacheOptions<K, V> loader(final MapLoader<K, V> loader) {
        return (LocalCachedMapCacheOptions)super.loader(loader);
    }
    
    @Override
    public LocalCachedMapCacheOptions<K, V> loaderAsync(final MapLoaderAsync<K, V> loaderAsync) {
        return (LocalCachedMapCacheOptions)super.loaderAsync(loaderAsync);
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
}
