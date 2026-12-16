// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;

public interface LocalCachedMapOptions<K, V> extends ExMapOptions<LocalCachedMapOptions<K, V>, K, V>
{
    default <K, V> LocalCachedMapOptions<K, V> name(final String name) {
        return new LocalCachedMapParams<K, V>(name);
    }
    
    LocalCachedMapOptions<K, V> cacheSize(final int p0);
    
    LocalCachedMapOptions<K, V> reconnectionStrategy(final ReconnectionStrategy p0);
    
    LocalCachedMapOptions<K, V> syncStrategy(final SyncStrategy p0);
    
    LocalCachedMapOptions<K, V> evictionPolicy(final EvictionPolicy p0);
    
    LocalCachedMapOptions<K, V> timeToLive(final Duration p0);
    
    LocalCachedMapOptions<K, V> maxIdle(final Duration p0);
    
    LocalCachedMapOptions<K, V> storeMode(final StoreMode p0);
    
    LocalCachedMapOptions<K, V> cacheProvider(final CacheProvider p0);
    
    LocalCachedMapOptions<K, V> storeCacheMiss(final boolean p0);
    
    @Deprecated
    LocalCachedMapOptions<K, V> useKeyEventsPattern(final boolean p0);
    
    LocalCachedMapOptions<K, V> expirationEventPolicy(final ExpirationEventPolicy p0);
    
    LocalCachedMapOptions<K, V> useObjectAsCacheKey(final boolean p0);
    
    LocalCachedMapOptions<K, V> useTopicPattern(final boolean p0);
    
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
