// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheNative;

public class MapCacheNativeWrapper<K, V> extends RedissonMapCache<K, V>
{
    private final RMapCacheNative<K, V> cache;
    
    public MapCacheNativeWrapper(final RMapCacheNative<K, V> cache, final Redisson redisson) {
        super(null, redisson.getCommandExecutor(), "", null, null, null);
        this.cache = cache;
    }
    
    @Override
    public V getWithTTLOnly(final K key) {
        return this.cache.get(key);
    }
    
    @Override
    public boolean fastPut(final K key, final V value) {
        return this.cache.fastPut(key, value);
    }
    
    @Override
    public RFuture<Boolean> fastPutAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        return this.cache.fastPutAsync(key, value, Duration.ofMillis(ttlUnit.toMillis(ttl)));
    }
    
    @Override
    public boolean fastPut(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        return this.cache.fastPut(key, value, Duration.ofMillis(ttlUnit.toMillis(ttl)));
    }
    
    @Override
    public RFuture<V> putIfAbsentAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        return this.cache.putIfAbsentAsync(key, value, Duration.ofMillis(ttlUnit.toMillis(ttl)));
    }
    
    @Override
    public V putIfAbsent(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        return this.cache.putIfAbsent(key, value, Duration.ofMillis(ttlUnit.toMillis(ttl)));
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.cache.containsKey(key);
    }
    
    @Override
    public void clear() {
        this.cache.clear();
    }
    
    @Override
    public RFuture<Boolean> clearAsync() {
        return this.cache.clearAsync();
    }
    
    @Override
    public long fastRemove(final K... keys) {
        return this.cache.fastRemove(keys);
    }
    
    @Override
    public void destroy() {
        this.cache.destroy();
    }
}
