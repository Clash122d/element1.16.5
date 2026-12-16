// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RListMultimapCache;

public class RedissonListMultimapCache<K, V> extends RedissonListMultimap<K, V> implements RListMultimapCache<K, V>
{
    private final RedissonMultimapCache<K> baseCache;
    
    public RedissonListMultimapCache(final EvictionScheduler evictionScheduler, final CommandAsyncExecutor connectionManager, final String name) {
        super(connectionManager, name);
        this.baseCache = new RedissonMultimapCache<K>(connectionManager, evictionScheduler, this, this.getTimeoutSetName(), this.prefix);
    }
    
    public RedissonListMultimapCache(final EvictionScheduler evictionScheduler, final Codec codec, final CommandAsyncExecutor connectionManager, final String name) {
        super(codec, connectionManager, name);
        this.baseCache = new RedissonMultimapCache<K>(connectionManager, evictionScheduler, this, this.getTimeoutSetName(), this.prefix);
    }
    
    @Override
    public RFuture<Boolean> containsKeyAsync(final Object key) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final String valuesName = this.getValuesName(keyHash);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value ~= false then local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate <= tonumber(ARGV[1]) then return 0;end; return redis.call('llen', ARGV[3]) > 0 and 1 or 0;end;return 0; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName()), System.currentTimeMillis(), keyState, valuesName);
    }
    
    String getTimeoutSetName() {
        return RedissonObject.suffixName(this.getRawName(), "redisson_list_multimap_ttl");
    }
    
    @Override
    public RFuture<Boolean> containsValueAsync(final Object value) {
        final ByteBuf valueState = this.encodeMapValue(value);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local keys = redis.call('hgetall', KEYS[1]); for i, v in ipairs(keys) do if i % 2 == 0 then local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], keys[i-1]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate > tonumber(ARGV[2]) then local name = ARGV[3] .. v; local items = redis.call('lrange', name, 0, -1) for i=1,#items do if items[i] == ARGV[1] then return 1; end; end; end; end;end; return 0; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName()), valueState, System.currentTimeMillis(), this.prefix);
    }
    
    @Override
    public RFuture<Boolean> containsEntryAsync(final Object key, final Object value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final ByteBuf valueState = this.encodeMapValue(value);
        final String valuesName = this.getValuesName(keyHash);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate > tonumber(ARGV[1]) then local items = redis.call('lrange', KEYS[1], 0, -1); for i = 1, #items do if items[i] == ARGV[3] then return 1; end; end; end; return 0; ", Arrays.asList(valuesName, this.getTimeoutSetName()), System.currentTimeMillis(), keyState, valueState);
    }
    
    @Override
    public RList<V> get(final K key) {
        final String keyHash = this.keyHash(key);
        final String valuesName = this.getValuesName(keyHash);
        return new RedissonListMultimapValues<V>(this.codec, this.commandExecutor, valuesName, this.getTimeoutSetName(), key);
    }
    
    @Override
    public RFuture<Collection<V>> getAllAsync(final K key) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final String valuesName = this.getValuesName(keyHash);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate > tonumber(ARGV[1]) then return redis.call('lrange', KEYS[1], 0, -1); end; return {}; ", Arrays.asList(valuesName, this.getTimeoutSetName()), System.currentTimeMillis(), keyState);
    }
    
    @Override
    public RFuture<Collection<V>> removeAllAsync(final Object key) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String keyHash = this.hash(keyState);
        final String valuesName = this.getValuesName(keyHash);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "redis.call('hdel', KEYS[1], ARGV[1]); local members = redis.call('lrange', KEYS[2], 0, -1); redis.call('del', KEYS[2]); redis.call('zrem', KEYS[3], ARGV[1]); return members; ", Arrays.asList(this.getRawName(), valuesName, this.getTimeoutSetName()), keyState);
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
    public RFuture<Long> sizeInMemoryAsync() {
        return this.baseCache.sizeInMemoryAsync();
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.baseCache.deleteAsync();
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
    
    @Override
    public void destroy() {
        this.baseCache.destroy();
    }
}
