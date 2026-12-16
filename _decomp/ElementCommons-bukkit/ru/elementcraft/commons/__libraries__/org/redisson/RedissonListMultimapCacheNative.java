// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCacheNative;

public class RedissonListMultimapCacheNative<K, V> extends RedissonListMultimap<K, V> implements RListMultimapCacheNative<K, V>
{
    private final RedissonMultimapCacheNative<K> baseCache;
    
    public RedissonListMultimapCacheNative(final CommandAsyncExecutor connectionManager, final String name) {
        super(connectionManager, name);
        this.baseCache = new RedissonMultimapCacheNative<K>(connectionManager, this, this.prefix);
    }
    
    public RedissonListMultimapCacheNative(final Codec codec, final CommandAsyncExecutor connectionManager, final String name) {
        super(codec, connectionManager, name);
        this.baseCache = new RedissonMultimapCacheNative<K>(connectionManager, this, this.prefix);
    }
    
    @Override
    public boolean expireKey(final K key, final long timeToLive, final TimeUnit timeUnit) {
        return this.get(this.expireKeyAsync(key, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Boolean> expireKeyAsync(final K key, final long timeToLive, final TimeUnit timeUnit) {
        return this.baseCache.expireKeyAsync(key, timeToLive, timeUnit);
    }
    
    @Override
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return this.baseCache.expireAsync(timeToLive, timeUnit, param);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return this.baseCache.expireAtAsync(timestamp, param);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.baseCache.clearExpireAsync();
    }
}
