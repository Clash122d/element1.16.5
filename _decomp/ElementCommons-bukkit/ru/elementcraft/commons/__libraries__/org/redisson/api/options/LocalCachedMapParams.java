// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.WriteMode;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;
import java.time.Duration;

public final class LocalCachedMapParams<K, V> extends BaseMapOptions<LocalCachedMapOptions<K, V>, K, V> implements LocalCachedMapOptions<K, V>
{
    private final String name;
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
    
    LocalCachedMapParams(final String name) {
        this.reconnectionStrategy = ReconnectionStrategy.NONE;
        this.syncStrategy = SyncStrategy.INVALIDATE;
        this.evictionPolicy = EvictionPolicy.NONE;
        this.cacheProvider = CacheProvider.REDISSON;
        this.storeMode = StoreMode.LOCALCACHE_REDIS;
        this.expirationEventPolicy = ExpirationEventPolicy.SUBSCRIBE_WITH_KEYEVENT_PATTERN;
        this.name = name;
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
    
    @Override
    public LocalCachedMapParams<K, V> cacheSize(final int cacheSize) {
        this.cacheSize = cacheSize;
        return this;
    }
    
    public ReconnectionStrategy getReconnectionStrategy() {
        return this.reconnectionStrategy;
    }
    
    public SyncStrategy getSyncStrategy() {
        return this.syncStrategy;
    }
    
    @Override
    public LocalCachedMapParams<K, V> reconnectionStrategy(final ReconnectionStrategy reconnectionStrategy) {
        if (reconnectionStrategy == null) {
            throw new NullPointerException("reconnectionStrategy can't be null");
        }
        this.reconnectionStrategy = reconnectionStrategy;
        return this;
    }
    
    @Override
    public LocalCachedMapParams<K, V> syncStrategy(final SyncStrategy syncStrategy) {
        if (syncStrategy == null) {
            throw new NullPointerException("syncStrategy can't be null");
        }
        this.syncStrategy = syncStrategy;
        return this;
    }
    
    @Override
    public LocalCachedMapParams<K, V> evictionPolicy(final EvictionPolicy evictionPolicy) {
        if (evictionPolicy == null) {
            throw new NullPointerException("evictionPolicy can't be null");
        }
        this.evictionPolicy = evictionPolicy;
        return this;
    }
    
    @Override
    public LocalCachedMapParams<K, V> timeToLive(final Duration ttl) {
        this.timeToLiveInMillis = ttl.toMillis();
        return this;
    }
    
    @Override
    public LocalCachedMapParams<K, V> maxIdle(final Duration idleTime) {
        this.maxIdleInMillis = idleTime.toMillis();
        return this;
    }
    
    public StoreMode getStoreMode() {
        return this.storeMode;
    }
    
    @Override
    public LocalCachedMapParams<K, V> storeMode(final StoreMode storeMode) {
        this.storeMode = storeMode;
        return this;
    }
    
    @Override
    public LocalCachedMapParams<K, V> cacheProvider(final CacheProvider cacheProvider) {
        this.cacheProvider = cacheProvider;
        return this;
    }
    
    public boolean isStoreCacheMiss() {
        return this.storeCacheMiss;
    }
    
    @Override
    public LocalCachedMapParams<K, V> storeCacheMiss(final boolean storeCacheMiss) {
        this.storeCacheMiss = storeCacheMiss;
        return this;
    }
    
    @Override
    public LocalCachedMapParams<K, V> useKeyEventsPattern(final boolean useKeyEventsPattern) {
        if (useKeyEventsPattern) {
            this.expirationEventPolicy = ExpirationEventPolicy.SUBSCRIBE_WITH_KEYEVENT_PATTERN;
        }
        else {
            this.expirationEventPolicy = ExpirationEventPolicy.SUBSCRIBE_WITH_KEYSPACE_CHANNEL;
        }
        return this;
    }
    
    @Override
    public LocalCachedMapOptions<K, V> expirationEventPolicy(final ExpirationEventPolicy expirationEventPolicy) {
        this.expirationEventPolicy = expirationEventPolicy;
        return this;
    }
    
    @Override
    public LocalCachedMapOptions<K, V> useObjectAsCacheKey(final boolean useObjectAsCacheKey) {
        this.useObjectAsCacheKey = useObjectAsCacheKey;
        return this;
    }
    
    @Override
    public LocalCachedMapOptions<K, V> useTopicPattern(final boolean value) {
        this.useTopicPattern = value;
        return this;
    }
    
    public ExpirationEventPolicy getExpirationEventPolicy() {
        return this.expirationEventPolicy;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isUseObjectAsCacheKey() {
        return this.useObjectAsCacheKey;
    }
    
    public boolean isUseTopicPattern() {
        return this.useTopicPattern;
    }
}
