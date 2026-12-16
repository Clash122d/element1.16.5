// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapCacheScanResultReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.EntryExpiredListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.EntryUpdatedListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.EntryCreatedListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.EntryEvent;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.EntryRemovedListener;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.MapCacheEventCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.event.MapEntryListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapCacheKeyScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListMultiDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapCacheKeyScanResultDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.HashSet;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.IntegerCodec;
import io.netty.buffer.ByteBuf;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.NumberConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapValueDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.MapGetAllDecoder;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.Executor;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import java.util.concurrent.TimeUnit;
import java.util.Objects;
import java.util.function.Function;
import java.time.Duration;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.EvictionMode;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapCacheOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.BaseEventCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapCacheScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;

public class RedissonMapCache<K, V> extends RedissonMap<K, V> implements RMapCache<K, V>
{
    private final EvictionScheduler evictionScheduler;
    protected String publishCommand;
    private String timeoutSetName;
    private String idleSetName;
    private String lastAccessTimeSetName;
    private String optionsName;
    private static final RedisCommand<MapCacheScanResult<Object, Object>> SCAN;
    private volatile BaseEventCodec.OSType osType;
    private volatile Codec topicCodec;
    
    public RedissonMapCache(final EvictionScheduler evictionScheduler, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson, final MapCacheOptions<K, V> options, final WriteBehindService writeBehindService) {
        super(commandExecutor, name, redisson, options, writeBehindService);
        this.timeoutSetName = this.getTimeoutSetName(this.getRawName());
        this.idleSetName = this.getIdleSetName(this.getRawName());
        this.lastAccessTimeSetName = this.getLastAccessTimeSetName(this.getRawName());
        this.optionsName = this.getOptionsName(this.getRawName());
        if (evictionScheduler != null) {
            evictionScheduler.schedule(this.getRawName(), this.timeoutSetName, this.idleSetName, this.getExpiredChannelName(), this.lastAccessTimeSetName, options, commandExecutor.getConnectionManager().getSubscribeService().getPublishCommand());
        }
        this.evictionScheduler = evictionScheduler;
        this.publishCommand = commandExecutor.getConnectionManager().getSubscribeService().getPublishCommand();
    }
    
    public RedissonMapCache(final Codec codec, final EvictionScheduler evictionScheduler, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson, final MapCacheOptions<K, V> options, final WriteBehindService writeBehindService) {
        super(codec, commandExecutor, name, redisson, options, writeBehindService);
        this.timeoutSetName = this.getTimeoutSetName(this.getRawName());
        this.idleSetName = this.getIdleSetName(this.getRawName());
        this.lastAccessTimeSetName = this.getLastAccessTimeSetName(this.getRawName());
        this.optionsName = this.getOptionsName(this.getRawName());
        if (evictionScheduler != null) {
            evictionScheduler.schedule(this.getRawName(), this.timeoutSetName, this.idleSetName, this.getExpiredChannelName(), this.lastAccessTimeSetName, options, commandExecutor.getConnectionManager().getSubscribeService().getPublishCommand());
        }
        this.evictionScheduler = evictionScheduler;
        this.publishCommand = commandExecutor.getConnectionManager().getSubscribeService().getPublishCommand();
    }
    
    @Override
    public boolean trySetMaxSize(final int maxSize) {
        return this.get(this.trySetMaxSizeAsync(maxSize));
    }
    
    @Override
    public boolean trySetMaxSize(final int maxSize, final EvictionMode mode) {
        return this.get(this.trySetMaxSizeAsync(maxSize, mode));
    }
    
    @Override
    public RFuture<Boolean> trySetMaxSizeAsync(final int maxSize) {
        return this.trySetMaxSizeAsync(maxSize, EvictionMode.LRU);
    }
    
    @Override
    public RFuture<Boolean> trySetMaxSizeAsync(final int maxSize, final EvictionMode mode) {
        if (maxSize < 0) {
            throw new IllegalArgumentException("maxSize should be greater than zero");
        }
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "redis.call('hsetnx', KEYS[1], 'max-size', ARGV[1]);return redis.call('hsetnx', KEYS[1], 'mode', ARGV[2]);", (List<Object>)Collections.singletonList(this.optionsName), maxSize, mode);
    }
    
    @Override
    public V computeIfAbsent(final K key, final Duration ttl, final Function<? super K, ? extends V> mappingFunction) {
        this.checkNotBatch();
        this.checkKey(key);
        Objects.requireNonNull(mappingFunction);
        V value = this.get(key);
        if (value != null) {
            return value;
        }
        final RLock lock = this.getLock(key);
        lock.lock();
        try {
            value = this.get(key);
            if (value != null) {
                return value;
            }
            final V newValue = (V)mappingFunction.apply(key);
            if (newValue == null) {
                return null;
            }
            final V r = this.putIfAbsent(key, newValue, ttl.toMillis(), TimeUnit.MILLISECONDS);
            if (r != null) {
                return r;
            }
            return newValue;
        }
        finally {
            lock.unlock();
        }
    }
    
    @Override
    public RFuture<V> computeIfAbsentAsync(final K key, final Duration ttl, final Function<? super K, ? extends V> mappingFunction) {
        this.checkNotBatch();
        this.checkKey(key);
        Objects.requireNonNull(mappingFunction);
        final RLock lock = this.getLock(key);
        final long threadId = Thread.currentThread().getId();
        final CompletionStage<V> f = lock.lockAsync(threadId).thenCompose(r -> {
            final RFuture<V> oldValueFuture = this.getAsync((K)key, threadId);
            return oldValueFuture.thenCompose(oldValue -> {
                if (oldValue != null) {
                    return CompletableFuture.completedFuture(oldValue);
                }
                else {
                    return CompletableFuture.supplyAsync(() -> mappingFunction.apply(key), this.getServiceManager().getExecutor()).thenCompose(newValue -> {
                        if (newValue != null) {
                            return (CompletionStage<Object>)(CompletionStage<Object>)this.putIfAbsentAsync(key, newValue, ttl.toMillis(), TimeUnit.MILLISECONDS).thenApply(rr -> {
                                if (rr != null) {
                                    return rr;
                                }
                                else {
                                    return newValue;
                                }
                            });
                        }
                        else {
                            return (CompletionStage<Object>)(CompletionStage<Object>)CompletableFuture.completedFuture((Object)null);
                        }
                    });
                }
            }).whenComplete((c, e) -> lock.unlockAsync(threadId));
        });
        return new CompletableFutureWrapper<V>(f);
    }
    
    @Override
    public void setMaxSize(final int maxSize) {
        this.get(this.setMaxSizeAsync(maxSize));
    }
    
    @Override
    public void setMaxSize(final int maxSize, final EvictionMode mode) {
        this.get(this.setMaxSizeAsync(maxSize, mode));
    }
    
    @Override
    public RFuture<Void> setMaxSizeAsync(final int maxSize) {
        return this.setMaxSizeAsync(maxSize, EvictionMode.LRU);
    }
    
    @Override
    public RFuture<Void> setMaxSizeAsync(final int maxSize, final EvictionMode mode) {
        if (maxSize < 0) {
            throw new IllegalArgumentException("maxSize should be greater than zero");
        }
        final List<Object> params = new ArrayList<Object>(3);
        params.add(this.optionsName);
        params.add("max-size");
        params.add(maxSize);
        params.add("mode");
        params.add(mode);
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.HMSET, params.toArray());
    }
    
    @Override
    protected RFuture<Boolean> containsKeyOperationAsync(final String name, final Object key) {
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[2]); local expireDate = 92233720368547758; if value ~= false then     local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size'));     if maxSize ~= nil and maxSize ~= 0 then         local mode = redis.call('hget', KEYS[5], 'mode');         if mode == false or mode == 'LRU' then                redis.call('zadd', KEYS[4], tonumber(ARGV[1]), ARGV[2]);         else                redis.call('zincrby', KEYS[4], 1, ARGV[2]);         end;     end;    local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]);     if expireDateScore ~= false then         expireDate = tonumber(expireDateScore)     end;     local t, val = struct.unpack('dLc0', value);     if t ~= 0 then         local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]);         if expireIdle ~= false then             if tonumber(expireIdle) > tonumber(ARGV[1]) then                 redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), ARGV[2]);             end ;            expireDate = math.min(expireDate, tonumber(expireIdle))         end;     end;     if expireDate <= tonumber(ARGV[1]) then         return 0;     end;     return 1;end;return 0; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getLastAccessTimeSetName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key));
    }
    
    @Override
    public RFuture<Boolean> containsValueAsync(final Object value) {
        this.checkValue(value);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local s = redis.call('hgetall', KEYS[1]); for i, v in ipairs(s) do     if i % 2 == 0 then         local t, val = struct.unpack('dLc0', v);         if ARGV[2] == val then             local key = s[i - 1];             local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size'));             if maxSize ~= nil and maxSize ~= 0 then                 local mode = redis.call('hget', KEYS[5], 'mode');                 if mode == false or mode == 'LRU' then                     redis.call('zadd', KEYS[4], tonumber(ARGV[1]), key);                 else                     redis.call('zincrby', KEYS[4], 1, key);                 end;             end;             local expireDate = 92233720368547758;             local expireDateScore = redis.call('zscore', KEYS[2], key);             if expireDateScore ~= false then                 expireDate = tonumber(expireDateScore)             end;             if t ~= 0 then                 local expireIdle = redis.call('zscore', KEYS[3], key);                 if expireIdle ~= false then                     if tonumber(expireIdle) > tonumber(ARGV[1]) then                         redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), key);                     end;                     expireDate = math.min(expireDate, tonumber(expireIdle))                 end;             end;             if expireDate <= tonumber(ARGV[1]) then                 return 0;             end;             return 1;         end;    end;end;return 0;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), System.currentTimeMillis(), this.encodeMapValue(value));
    }
    
    @Override
    public RFuture<Map<K, V>> getAllOperationAsync(final Set<K> keys) {
        final List<Object> args = new ArrayList<Object>(keys.size() + 1);
        final List<Object> plainKeys = new ArrayList<Object>(keys);
        args.add(System.currentTimeMillis());
        this.encodeMapKeys(args, keys);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", new MapValueDecoder<Object>((MultiDecoder<Object>)new MapGetAllDecoder(plainKeys, 0))), "local expireHead = redis.call('zrange', KEYS[2], 0, 0, 'withscores'); local currentTime = tonumber(table.remove(ARGV, 1)); local hasExpire = #expireHead == 2 and tonumber(expireHead[2]) <= currentTime; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size'));local map = {}; for i = 1, #ARGV, 1 do     local value = redis.call('hget', KEYS[1], ARGV[i]);     map[i] = false;    if value ~= false then         local key = ARGV[i];         local t, val = struct.unpack('dLc0', value);         map[i] = val;         if maxSize ~= nil and maxSize ~= 0 then                 local mode = redis.call('hget', KEYS[5], 'mode');                 if mode == false or mode == 'LRU' then                     redis.call('zadd', KEYS[4], currentTime, key);                 else                     redis.call('zincrby', KEYS[4], 1, key);                 end;         end;         if hasExpire then             local expireDate = redis.call('zscore', KEYS[2], key);             if expireDate ~= false and tonumber(expireDate) <= currentTime then                 map[i] = false;             end;         end;         if t ~= 0 then             local expireIdle = redis.call('zscore', KEYS[3], key);             if expireIdle ~= false then                 if tonumber(expireIdle) > currentTime then                     redis.call('zadd', KEYS[3], t + currentTime, key);                 else                     map[i] = false;                 end;             end;         end;     end; end; return map;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), args.toArray());
    }
    
    @Override
    public V putIfAbsent(final K key, final V value, final long ttl, final TimeUnit ttlUnit) {
        return this.get((RFuture<V>)this.putIfAbsentAsync(key, (V)value, ttl, ttlUnit));
    }
    
    @Override
    public RFuture<V> putIfAbsentAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit) {
        return this.putIfAbsentAsync(key, value, ttl, ttlUnit, 0L, null);
    }
    
    @Override
    public V putIfAbsent(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        return this.get((RFuture<V>)this.putIfAbsentAsync(key, (V)value, ttl, ttlUnit, maxIdleTime, maxIdleUnit));
    }
    
    @Override
    public RFuture<V> putIfAbsentAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        this.checkKey(key);
        this.checkValue(value);
        if (ttl < 0L) {
            throw new IllegalArgumentException("ttl can't be negative");
        }
        if (maxIdleTime < 0L) {
            throw new IllegalArgumentException("maxIdleTime can't be negative");
        }
        if (ttl == 0L && maxIdleTime == 0L) {
            return this.putIfAbsentAsync(key, value);
        }
        if (ttl > 0L && ttlUnit == null) {
            throw new NullPointerException("ttlUnit param can't be null");
        }
        if (maxIdleTime > 0L && maxIdleUnit == null) {
            throw new NullPointerException("maxIdleUnit param can't be null");
        }
        long ttlTimeout = 0L;
        if (ttl > 0L) {
            ttlTimeout = System.currentTimeMillis() + ttlUnit.toMillis(ttl);
        }
        long maxIdleTimeout = 0L;
        long maxIdleDelta = 0L;
        if (maxIdleTime > 0L) {
            maxIdleDelta = maxIdleUnit.toMillis(maxIdleTime);
            maxIdleTimeout = System.currentTimeMillis() + maxIdleDelta;
        }
        final String name = this.getRawName(key);
        final RFuture<V> future = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local insertable = false; local value = redis.call('hget', KEYS[1], ARGV[5]); if value == false then insertable = true; else local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[5]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[5]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate <= tonumber(ARGV[1]) then insertable = true; end; end; if insertable == true then if tonumber(ARGV[2]) > 0 then redis.call('zadd', KEYS[2], ARGV[2], ARGV[5]); else redis.call('zrem', KEYS[2], ARGV[5]); end; if tonumber(ARGV[3]) > 0 then redis.call('zadd', KEYS[3], ARGV[3], ARGV[5]); else redis.call('zrem', KEYS[3], ARGV[5]); end; local maxSize = tonumber(redis.call('hget', KEYS[7], 'max-size')); local hasListeners = redis.call('hget', KEYS[7], 'has-listeners'); if maxSize ~= nil and maxSize ~= 0 then     local currentTime = tonumber(ARGV[1]);     local lastAccessTimeSetName = KEYS[5]; local mode = redis.call('hget', KEYS[7], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[5]); end;     local cacheSize = tonumber(redis.call('hlen', KEYS[1]));     if cacheSize >= maxSize then         local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize);         for index, lruItem in ipairs(lruItems) do             if lruItem and lruItem ~= ARGV[5] then                 local lruItemValue = redis.call('hget', KEYS[1], lruItem);                 redis.call('hdel', KEYS[1], lruItem);                 redis.call('zrem', KEYS[2], lruItem);                 redis.call('zrem', KEYS[3], lruItem);                 redis.call('zrem', lastAccessTimeSetName, lruItem);                 if lruItemValue ~= false and hasListeners ~= false then                 local removedChannelName = KEYS[6]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                    local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                redis.call(ARGV[7], removedChannelName, msg); end;             end;         end;     end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[5]); end; end; local val = struct.pack('dLc0', tonumber(ARGV[4]), string.len(ARGV[6]), ARGV[6]); redis.call('hset', KEYS[1], ARGV[5], val); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[5]), ARGV[5], string.len(ARGV[6]), ARGV[6]); redis.call(ARGV[7], KEYS[4], msg); end; return nil; else local t, val = struct.unpack('dLc0', value); redis.call('zadd', KEYS[3], t + ARGV[1], ARGV[5]); return val; end; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getCreatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), ttlTimeout, maxIdleTimeout, maxIdleDelta, this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
        if (this.hasNoWriter()) {
            return future;
        }
        final MapWriterTask.Add task = new MapWriterTask.Add(key, value);
        return this.mapWriterFuture(future, (MapWriterTask)task, r -> r == null);
    }
    
    @Override
    protected RFuture<Boolean> removeOperationAsync(final Object key, final Object value) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value == false then return 0; end; local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate <= tonumber(ARGV[1]) then return 0; end; local hasListeners = redis.call('hget', KEYS[6], 'has-listeners'); if val == ARGV[3] then redis.call('zrem', KEYS[2], ARGV[2]); redis.call('zrem', KEYS[3], ARGV[2]); local maxSize = tonumber(redis.call('hget', KEYS[6], 'max-size')); if maxSize ~= nil and maxSize ~= 0 then    redis.call('zrem', KEYS[5], ARGV[2]); end; redis.call('hdel', KEYS[1], ARGV[2]); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(val), val); redis.call(ARGV[4], KEYS[4], msg); end; return 1; else return 0; end", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getRemovedChannelName(name), this.getLastAccessTimeSetName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
    }
    
    @Override
    public RFuture<V> getOperationAsync(final K key) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value == false then return nil; end; local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]); if expireIdle ~= false then if tonumber(expireIdle) > tonumber(ARGV[1]) then redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), ARGV[2]); end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate <= tonumber(ARGV[1]) then return nil; end; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size')); if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[5], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], tonumber(ARGV[1]), ARGV[2]); else redis.call('zincrby', KEYS[4], 1, ARGV[2]); end; end; return val; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getLastAccessTimeSetName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key));
    }
    
    @Override
    public V put(final K key, final V value, final long ttl, final TimeUnit unit) {
        return this.get((RFuture<V>)this.putAsync(key, (V)value, ttl, unit));
    }
    
    @Override
    protected RFuture<V> putOperationAsync(final K key, final V value) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local v = redis.call('hget', KEYS[1], ARGV[2]);local exists = false;if v ~= false then    local t, val = struct.unpack('dLc0', v);    local expireDate = 92233720368547758;    local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]);    if expireDateScore ~= false then        expireDate = tonumber(expireDateScore)    end;    if t ~= 0 then        local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]);        if expireIdle ~= false then            expireDate = math.min(expireDate, tonumber(expireIdle))        end;    end;    if expireDate > tonumber(ARGV[1]) then        exists = true;    end;end;redis.call('zrem', KEYS[2], ARGV[2]); redis.call('zrem', KEYS[3], ARGV[2]); local value = struct.pack('dLc0', 0, string.len(ARGV[3]), ARGV[3]);redis.call('hset', KEYS[1], ARGV[2], value);local currentTime = tonumber(ARGV[1]);local lastAccessTimeSetName = KEYS[6];local maxSize = tonumber(redis.call('hget', KEYS[8], 'max-size'));local mode = redis.call('hget', KEYS[8], 'mode'); local hasListeners = redis.call('hget', KEYS[8], 'has-listeners'); if exists == false then    if maxSize ~= nil and maxSize ~= 0 then if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); end;         local cacheSize = tonumber(redis.call('hlen', KEYS[1]));        if cacheSize > maxSize then            local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize - 1);            for index, lruItem in ipairs(lruItems) do                if lruItem and lruItem ~= ARGV[2] then                    local lruItemValue = redis.call('hget', KEYS[1], lruItem);                    redis.call('hdel', KEYS[1], lruItem);                    redis.call('zrem', KEYS[2], lruItem);                    redis.call('zrem', KEYS[3], lruItem);                    redis.call('zrem', lastAccessTimeSetName, lruItem);                    if lruItemValue ~= false and hasListeners ~= false then                     local removedChannelName = KEYS[7];local ttl, obj = struct.unpack('dLc0', lruItemValue);                    local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                    redis.call(ARGV[4], removedChannelName, msg);end;                 end;            end        end;if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end;     end;if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]);redis.call(ARGV[4], KEYS[4], msg);end;     return nil;else    if maxSize ~= nil and maxSize ~= 0 then if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); else redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end;     end;end;local t, val = struct.unpack('dLc0', v);if hasListeners ~= false then local msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3], string.len(val), val);redis.call(ARGV[4], KEYS[5], msg);end; return val;", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getCreatedChannelName(name), this.getUpdatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
    }
    
    @Override
    protected RFuture<V> putIfExistsOperationAsync(final K key, final V value) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value == false then return nil;end; local maxSize = tonumber(redis.call('hget', KEYS[7], 'max-size'));local lastAccessTimeSetName = KEYS[5]; local currentTime = tonumber(ARGV[1]); local t, val;if value ~= false then t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > tonumber(ARGV[1]) then if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[7], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); else redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end; end; else return nil; end; end; local newValue = struct.pack('dLc0', 0, string.len(ARGV[3]), ARGV[3]); redis.call('hset', KEYS[1], ARGV[2], newValue); local hasListeners = redis.call('hget', KEYS[7], 'has-listeners'); if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[7], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); end;     local cacheSize = tonumber(redis.call('hlen', KEYS[1]));     if cacheSize > maxSize then         local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize - 1);         for index, lruItem in ipairs(lruItems) do             if lruItem and lruItem ~= ARGV[2] then                 local lruItemValue = redis.call('hget', KEYS[1], lruItem);                 redis.call('hdel', KEYS[1], lruItem);                 redis.call('zrem', KEYS[2], lruItem);                 redis.call('zrem', KEYS[3], lruItem);                 redis.call('zrem', lastAccessTimeSetName, lruItem);                 if lruItemValue ~= false and hasListeners ~= false then                 local removedChannelName = KEYS[6]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                redis.call(ARGV[4], removedChannelName, msg); end;             end;         end;     end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end; end; if hasListeners ~= false then local msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3], string.len(val), val); redis.call(ARGV[4], KEYS[4], msg); end; return val;", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getUpdatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
    }
    
    @Override
    protected RFuture<V> putIfAbsentOperationAsync(final K key, final V value) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[2]); local maxSize = tonumber(redis.call('hget', KEYS[7], 'max-size'));local lastAccessTimeSetName = KEYS[5]; local currentTime = tonumber(ARGV[1]); if value ~= false then local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > tonumber(ARGV[1]) then if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[7], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); else redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end; end; return val; end; end; local value = struct.pack('dLc0', 0, string.len(ARGV[3]), ARGV[3]); redis.call('hset', KEYS[1], ARGV[2], value); local hasListeners = redis.call('hget', KEYS[7], 'has-listeners'); if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[7], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); end;     local cacheSize = tonumber(redis.call('hlen', KEYS[1]));     if cacheSize > maxSize then         local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize - 1);         for index, lruItem in ipairs(lruItems) do             if lruItem and lruItem ~= ARGV[2] then                 local lruItemValue = redis.call('hget', KEYS[1], lruItem);                 redis.call('hdel', KEYS[1], lruItem);                 redis.call('zrem', KEYS[2], lruItem);                 redis.call('zrem', KEYS[3], lruItem);                 redis.call('zrem', lastAccessTimeSetName, lruItem);                 if lruItemValue ~= false and hasListeners ~= false then                 local removedChannelName = KEYS[6]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                redis.call(ARGV[4], removedChannelName, msg); end;             end;         end;     end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end; end; if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call(ARGV[4], KEYS[4], msg); end; return nil;", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getCreatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> map, final long ttl, final TimeUnit ttlUnit) {
        this.get(this.putAllAsync(map, ttl, ttlUnit));
    }
    
    @Override
    public RFuture<Void> putAllAsync(final Map<? extends K, ? extends V> map, final long ttl, final TimeUnit ttlUnit) {
        if (map.isEmpty()) {
            return new CompletableFutureWrapper<Void>((Void)null);
        }
        final RFuture<Void> future = this.putAllOperationAsync(map, ttl, ttlUnit);
        if (this.hasNoWriter()) {
            return future;
        }
        final MapWriterTask listener = new MapWriterTask.Add(map);
        return this.mapWriterFuture(future, listener);
    }
    
    @Override
    public V addAndGet(final K key, final Number value) {
        return this.get(this.addAndGetAsync(key, value));
    }
    
    @Override
    protected RFuture<V> addAndGetOperationAsync(final K key, final Number value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, StringCodec.INSTANCE, new RedisCommand<Object>("EVAL", new NumberConvertor(value.getClass())), "local value = redis.call('hget', KEYS[1], ARGV[2]); local expireDate = 92233720368547758; local t = 0; local val = 0; if value ~= false then t, val = struct.unpack('dLc0', value); local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]); if expireIdle ~= false then if tonumber(expireIdle) > tonumber(ARGV[1]) then redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), ARGV[2]); end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; end; local hasListeners = redis.call('hget', KEYS[8], 'has-listeners'); local newValue; if value ~= false and expireDate > tonumber(ARGV[1]) then redis.call('hset', KEYS[1], 'temp_val__redisson', val); newValue = redis.call('hincrbyfloat', KEYS[1], 'temp_val__redisson', ARGV[3]); redis.call('hdel', KEYS[1], 'temp_val__redisson'); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(newValue), newValue, string.len(val), val); redis.call(ARGV[4], KEYS[5], msg); end;else newValue = ARGV[3]; if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call(ARGV[4], KEYS[4], msg); end;end; local newValuePack = struct.pack('dLc0', t, string.len(newValue), newValue); redis.call('hset', KEYS[1], ARGV[2], newValuePack); local maxSize = tonumber(redis.call('hget', KEYS[8], 'max-size')); if maxSize ~= nil and maxSize ~= 0 then     local currentTime = tonumber(ARGV[1]);     local lastAccessTimeSetName = KEYS[6]; local mode = redis.call('hget', KEYS[8], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); end;     local cacheSize = tonumber(redis.call('hlen', KEYS[1]));     if cacheSize > maxSize then         local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize - 1);         for index, lruItem in ipairs(lruItems) do             if lruItem and lruItem ~= ARGV[2] then                 local lruItemValue = redis.call('hget', KEYS[1], lruItem);                 redis.call('hdel', KEYS[1], lruItem);                 redis.call('zrem', KEYS[2], lruItem);                 redis.call('zrem', KEYS[3], lruItem);                 redis.call('zrem', lastAccessTimeSetName, lruItem);                 if lruItemValue ~= false and hasListeners ~= false then                 local removedChannelName = KEYS[7]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                redis.call(ARGV[4], removedChannelName, msg); end;             end;         end;     end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end; end; return newValue;", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getCreatedChannelName(name), this.getUpdatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), keyState, new BigDecimal(value.toString()).toPlainString(), this.publishCommand);
    }
    
    @Override
    public boolean fastPut(final K key, final V value, final long ttl, final TimeUnit ttlUnit) {
        return this.get(this.fastPutAsync(key, value, ttl, ttlUnit));
    }
    
    @Override
    public RFuture<Boolean> fastPutAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit) {
        return this.fastPutAsync(key, value, ttl, ttlUnit, 0L, null);
    }
    
    @Override
    public boolean fastPut(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        return this.get(this.fastPutAsync(key, value, ttl, ttlUnit, maxIdleTime, maxIdleUnit));
    }
    
    @Override
    public RFuture<Boolean> fastPutAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        this.checkKey(key);
        this.checkValue(value);
        if (ttl < 0L) {
            throw new IllegalArgumentException("ttl can't be negative");
        }
        if (maxIdleTime < 0L) {
            throw new IllegalArgumentException("maxIdleTime can't be negative");
        }
        if (ttl == 0L && maxIdleTime == 0L) {
            return this.fastPutAsync(key, value);
        }
        if (ttl > 0L && ttlUnit == null) {
            throw new NullPointerException("ttlUnit param can't be null");
        }
        if (maxIdleTime > 0L && maxIdleUnit == null) {
            throw new NullPointerException("maxIdleUnit param can't be null");
        }
        final RFuture<Boolean> future = this.fastPutOperationAsync(key, value, ttl, ttlUnit, maxIdleTime, maxIdleUnit);
        if (this.hasNoWriter()) {
            return future;
        }
        return this.mapWriterFuture(future, new MapWriterTask.Add(key, value));
    }
    
    protected RFuture<Boolean> fastPutOperationAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        final long currentTime = System.currentTimeMillis();
        long ttlTimeout = 0L;
        if (ttl > 0L) {
            ttlTimeout = currentTime + ttlUnit.toMillis(ttl);
        }
        long maxIdleTimeout = 0L;
        long maxIdleDelta = 0L;
        if (maxIdleTime > 0L) {
            maxIdleDelta = maxIdleUnit.toMillis(maxIdleTime);
            maxIdleTimeout = currentTime + maxIdleDelta;
        }
        final String name = this.getRawName(key);
        final RFuture<Boolean> future = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local insertable = false; local value = redis.call('hget', KEYS[1], ARGV[5]); local t, val;if value == false then insertable = true; else t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[5]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[5]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate <= tonumber(ARGV[1]) then insertable = true; end; end; if tonumber(ARGV[2]) > 0 then redis.call('zadd', KEYS[2], ARGV[2], ARGV[5]); else redis.call('zrem', KEYS[2], ARGV[5]); end; if tonumber(ARGV[3]) > 0 then redis.call('zadd', KEYS[3], ARGV[3], ARGV[5]); else redis.call('zrem', KEYS[3], ARGV[5]); end; local hasListeners = redis.call('hget', KEYS[8], 'has-listeners'); local maxSize = tonumber(redis.call('hget', KEYS[8], 'max-size')); local mode = redis.call('hget', KEYS[8], 'mode'); if maxSize ~= nil and maxSize ~= 0 then     local currentTime = tonumber(ARGV[1]);     local lastAccessTimeSetName = KEYS[6]; if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[5]); end;     local cacheSize = tonumber(redis.call('hlen', KEYS[1]));     if cacheSize >= maxSize then         local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize);         for index, lruItem in ipairs(lruItems) do             if lruItem and lruItem ~= ARGV[5] then                 local lruItemValue = redis.call('hget', KEYS[1], lruItem);                 redis.call('hdel', KEYS[1], lruItem);                 redis.call('zrem', KEYS[2], lruItem);                 redis.call('zrem', KEYS[3], lruItem);                 redis.call('zrem', lastAccessTimeSetName, lruItem);                 if lruItemValue ~= false and hasListeners ~= false then                 local removedChannelName = KEYS[7]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                redis.call(ARGV[7], removedChannelName, msg); end;             end;         end;     end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[5]); end; end; local value = struct.pack('dLc0', ARGV[4], string.len(ARGV[6]), ARGV[6]); redis.call('hset', KEYS[1], ARGV[5], value); if insertable == true then if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[5]), ARGV[5], string.len(ARGV[6]), ARGV[6]); redis.call(ARGV[7], KEYS[4], msg); end; return 1;else if hasListeners ~= false then local msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[5]), ARGV[5], string.len(ARGV[6]), ARGV[6], string.len(val), val); redis.call(ARGV[7], KEYS[5], msg); end; return 0;end;", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getCreatedChannelName(name), this.getUpdatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), ttlTimeout, maxIdleTimeout, maxIdleDelta, this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
        return future;
    }
    
    @Override
    public boolean updateEntryExpiration(final K key, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        return this.get(this.updateEntryExpirationAsync(key, ttl, ttlUnit, maxIdleTime, maxIdleUnit));
    }
    
    @Override
    public RFuture<Boolean> updateEntryExpirationAsync(final K key, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        Duration ttld = null;
        if (ttl > 0L) {
            ttld = Duration.ofMillis(ttlUnit.toMillis(ttl));
        }
        Duration idled = null;
        if (maxIdleTime > 0L) {
            idled = Duration.ofMillis(maxIdleUnit.toMillis(maxIdleTime));
        }
        return this.expireEntryAsync(key, ttld, idled);
    }
    
    @Override
    public boolean expireEntry(final K key, final Duration ttl, final Duration maxIdleTime) {
        return this.get(this.expireEntryAsync(key, ttl, maxIdleTime));
    }
    
    @Override
    public RFuture<Boolean> expireEntryAsync(final K key, final Duration ttl, final Duration maxIdleTime) {
        this.checkKey(key);
        final long currentTime = System.currentTimeMillis();
        long ttlTimeout = 0L;
        if (ttl != null && !ttl.isZero()) {
            ttlTimeout = currentTime + ttl.toMillis();
        }
        long maxIdleTimeout = 0L;
        long maxIdleDelta = 0L;
        if (maxIdleTime != null && !maxIdleTime.isZero()) {
            maxIdleDelta = maxIdleTime.toMillis();
            maxIdleTimeout = currentTime + maxIdleDelta;
        }
        final String name = this.getRawName(key);
        final RFuture<Boolean> future = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[5]); local t, val;if value == false then return 0; else t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[5]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[5]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate <= tonumber(ARGV[1]) then return 0; end; end; if tonumber(ARGV[2]) > 0 then redis.call('zadd', KEYS[2], ARGV[2], ARGV[5]); else redis.call('zrem', KEYS[2], ARGV[5]); end; if tonumber(ARGV[3]) > 0 then redis.call('zadd', KEYS[3], ARGV[3], ARGV[5]); else redis.call('zrem', KEYS[3], ARGV[5]); end; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size')); local mode = redis.call('hget', KEYS[5], 'mode'); if maxSize ~= nil and maxSize ~= 0 then local currentTime = tonumber(ARGV[1]); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], currentTime, ARGV[5]); end; if mode == 'LFU' then redis.call('zincrby', KEYS[4], 1, ARGV[5]); end; end; local value = struct.pack('dLc0', ARGV[4], string.len(val), val); redis.call('hset', KEYS[1], ARGV[5], value); return 1;", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getLastAccessTimeSetName(name), this.getOptionsName(name)), System.currentTimeMillis(), ttlTimeout, maxIdleTimeout, maxIdleDelta, this.encodeMapKey(key));
        return future;
    }
    
    @Override
    public boolean expireEntryIfNotSet(final K key, final Duration ttl, final Duration maxIdleTime) {
        return this.get(this.expireEntryIfNotSetAsync(key, ttl, maxIdleTime));
    }
    
    public RFuture<Boolean> expireEntryIfNotSetAsync(final K key, final Duration ttl, final Duration maxIdleTime) {
        this.checkKey(key);
        final long currentTime = System.currentTimeMillis();
        long ttlTimeout = 0L;
        if (ttl != null && !ttl.isZero()) {
            ttlTimeout = currentTime + ttl.toMillis();
        }
        long maxIdleTimeout = 0L;
        long maxIdleDelta = 0L;
        if (maxIdleTime != null && !maxIdleTime.isZero()) {
            maxIdleDelta = maxIdleTime.toMillis();
            maxIdleTimeout = currentTime + maxIdleDelta;
        }
        final String name = this.getRawName(key);
        final RFuture<Boolean> future = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[5]); local t, val;if value == false then return 0; else t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[5]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[5]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate ~= 92233720368547758 then return 0; end; end; if tonumber(ARGV[2]) > 0 then redis.call('zadd', KEYS[2], ARGV[2], ARGV[5]); else redis.call('zrem', KEYS[2], ARGV[5]); end; if tonumber(ARGV[3]) > 0 then redis.call('zadd', KEYS[3], ARGV[3], ARGV[5]); else redis.call('zrem', KEYS[3], ARGV[5]); end; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size')); local mode = redis.call('hget', KEYS[5], 'mode'); if maxSize ~= nil and maxSize ~= 0 then local currentTime = tonumber(ARGV[1]); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], currentTime, ARGV[5]); end; if mode == 'LFU' then redis.call('zincrby', KEYS[4], 1, ARGV[5]); end; end; local value = struct.pack('dLc0', ARGV[4], string.len(val), val); redis.call('hset', KEYS[1], ARGV[5], value); return 1;", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getLastAccessTimeSetName(name), this.getOptionsName(name)), System.currentTimeMillis(), ttlTimeout, maxIdleTimeout, maxIdleDelta, this.encodeMapKey(key));
        return future;
    }
    
    @Override
    public int expireEntriesIfNotSet(final Set<K> keys, final Duration ttl, final Duration maxIdleTime) {
        return this.get(this.expireEntriesIfNotSetAsync(keys, ttl, maxIdleTime));
    }
    
    public RFuture<Integer> expireEntriesIfNotSetAsync(final Set<K> keys, final Duration ttl, final Duration maxIdleTime) {
        for (final K key : keys) {
            this.checkKey(key);
        }
        final long currentTime = System.currentTimeMillis();
        long ttlTimeout = 0L;
        if (ttl != null && !ttl.isZero()) {
            ttlTimeout = currentTime + ttl.toMillis();
        }
        long maxIdleTimeout = 0L;
        long maxIdleDelta = 0L;
        if (maxIdleTime != null && !maxIdleTime.isZero()) {
            maxIdleDelta = maxIdleTime.toMillis();
            maxIdleTimeout = currentTime + maxIdleDelta;
        }
        final List<Object> args = new ArrayList<Object>(keys.size() + 3);
        args.add(System.currentTimeMillis());
        args.add(ttlTimeout);
        args.add(maxIdleTimeout);
        args.add(maxIdleDelta);
        this.encodeMapKeys(args, keys);
        final RFuture<Integer> future = this.commandExecutor.evalWriteAsync(this.getRawName(), IntegerCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local counter = 0;for i = 5, #ARGV, 1 do local value = redis.call('hget', KEYS[1], ARGV[i]); local t, val;if value == false then else t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[i]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[i]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate ~= 92233720368547758 then value = false; end; end; if value ~= false then if tonumber(ARGV[2]) > 0 then redis.call('zadd', KEYS[2], ARGV[2], ARGV[i]); else redis.call('zrem', KEYS[2], ARGV[i]); end; if tonumber(ARGV[3]) > 0 then redis.call('zadd', KEYS[3], ARGV[3], ARGV[i]); else redis.call('zrem', KEYS[3], ARGV[i]); end; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size')); local mode = redis.call('hget', KEYS[5], 'mode'); if maxSize ~= nil and maxSize ~= 0 then local currentTime = tonumber(ARGV[1]); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], currentTime, ARGV[i]); end; if mode == 'LFU' then redis.call('zincrby', KEYS[4], 1, ARGV[i]); end; end; counter = counter + 1; local value = struct.pack('dLc0', ARGV[4], string.len(val), val); redis.call('hset', KEYS[1], ARGV[i], value); end;end;return counter;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), args.toArray());
        return future;
    }
    
    @Override
    public int expireEntries(final Set<K> keys, final Duration ttl, final Duration maxIdleTime) {
        return this.get(this.expireEntriesAsync(keys, ttl, maxIdleTime));
    }
    
    @Override
    public RFuture<Integer> expireEntriesAsync(final Set<K> keys, final Duration ttl, final Duration maxIdleTime) {
        for (final K key : keys) {
            this.checkKey(key);
        }
        final long currentTime = System.currentTimeMillis();
        long ttlTimeout = 0L;
        if (ttl != null && !ttl.isZero()) {
            ttlTimeout = currentTime + ttl.toMillis();
        }
        long maxIdleTimeout = 0L;
        long maxIdleDelta = 0L;
        if (maxIdleTime != null && !maxIdleTime.isZero()) {
            maxIdleDelta = maxIdleTime.toMillis();
            maxIdleTimeout = currentTime + maxIdleDelta;
        }
        final List<Object> args = new ArrayList<Object>(keys.size() + 3);
        args.add(System.currentTimeMillis());
        args.add(ttlTimeout);
        args.add(maxIdleTimeout);
        args.add(maxIdleDelta);
        this.encodeMapKeys(args, keys);
        final RFuture<Integer> future = this.commandExecutor.evalWriteAsync(this.getRawName(), IntegerCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local counter = 0;for i = 5, #ARGV, 1 do local value = redis.call('hget', KEYS[1], ARGV[i]); local t, val;if value == false then else t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[i]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[i]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate <= tonumber(ARGV[1]) then value = false; end; end; if value ~= false then if tonumber(ARGV[2]) > 0 then redis.call('zadd', KEYS[2], ARGV[2], ARGV[i]); else redis.call('zrem', KEYS[2], ARGV[i]); end; if tonumber(ARGV[3]) > 0 then redis.call('zadd', KEYS[3], ARGV[3], ARGV[i]); else redis.call('zrem', KEYS[3], ARGV[i]); end; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size')); local mode = redis.call('hget', KEYS[5], 'mode'); if maxSize ~= nil and maxSize ~= 0 then local currentTime = tonumber(ARGV[1]); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], currentTime, ARGV[i]); end; if mode == 'LFU' then redis.call('zincrby', KEYS[4], 1, ARGV[i]); end; end; counter = counter + 1; local value = struct.pack('dLc0', ARGV[4], string.len(val), val); redis.call('hset', KEYS[1], ARGV[i], value); end;end;return counter;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), args.toArray());
        return future;
    }
    
    @Override
    public RFuture<V> putAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit) {
        return this.putAsync(key, value, ttl, ttlUnit, 0L, null);
    }
    
    @Override
    public V put(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        return this.get((RFuture<V>)this.putAsync(key, (V)value, ttl, ttlUnit, maxIdleTime, maxIdleUnit));
    }
    
    @Override
    public RFuture<V> putAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        this.checkKey(key);
        this.checkValue(value);
        if (ttl < 0L) {
            throw new IllegalArgumentException("ttl can't be negative");
        }
        if (maxIdleTime < 0L) {
            throw new IllegalArgumentException("maxIdleTime can't be negative");
        }
        if (ttl == 0L && maxIdleTime == 0L) {
            return this.putAsync(key, value);
        }
        if (ttl > 0L && ttlUnit == null) {
            throw new NullPointerException("ttlUnit param can't be null");
        }
        if (maxIdleTime > 0L && maxIdleUnit == null) {
            throw new NullPointerException("maxIdleUnit param can't be null");
        }
        long ttlTimeout = 0L;
        long ttlTimeoutDelta = 0L;
        if (ttl > 0L) {
            ttlTimeoutDelta = ttlUnit.toMillis(ttl);
            ttlTimeout = System.currentTimeMillis() + ttlTimeoutDelta;
        }
        long maxIdleTimeout = 0L;
        long maxIdleDelta = 0L;
        if (maxIdleTime > 0L) {
            maxIdleDelta = maxIdleUnit.toMillis(maxIdleTime);
            maxIdleTimeout = System.currentTimeMillis() + maxIdleDelta;
        }
        final RFuture<V> future = this.putOperationAsync(key, value, ttlTimeout, maxIdleTimeout, maxIdleDelta, ttlTimeoutDelta);
        if (this.hasNoWriter()) {
            return future;
        }
        final MapWriterTask.Add listener = new MapWriterTask.Add(key, value);
        return this.mapWriterFuture(future, listener);
    }
    
    protected RFuture<V> putOperationAsync(final K key, final V value, final long ttlTimeout, final long maxIdleTimeout, final long maxIdleDelta, final long ttlTimeoutDelta) {
        final String name = this.getRawName(key);
        final RFuture<V> future = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local insertable = false; local v = redis.call('hget', KEYS[1], ARGV[5]); if v == false then insertable = true; else local t, val = struct.unpack('dLc0', v); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[5]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[5]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate <= tonumber(ARGV[1]) then insertable = true; end; end; if tonumber(ARGV[2]) > 0 then redis.call('zadd', KEYS[2], ARGV[2], ARGV[5]); else redis.call('zrem', KEYS[2], ARGV[5]); end; if tonumber(ARGV[3]) > 0 then redis.call('zadd', KEYS[3], ARGV[3], ARGV[5]); else redis.call('zrem', KEYS[3], ARGV[5]); end; local hasListeners = redis.call('hget', KEYS[8], 'has-listeners'); local maxSize = tonumber(redis.call('hget', KEYS[8], 'max-size')); if maxSize ~= nil and maxSize ~= 0 then     local currentTime = tonumber(ARGV[1]);     local lastAccessTimeSetName = KEYS[6];         local mode = redis.call('hget', KEYS[8], 'mode');         if mode == false or mode == 'LRU' then             redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[5]);         end;     local cacheSize = tonumber(redis.call('hlen', KEYS[1]));     if cacheSize >= maxSize then         local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize);         for index, lruItem in ipairs(lruItems) do             if lruItem and lruItem ~= ARGV[5] then                 local lruItemValue = redis.call('hget', KEYS[1], lruItem);                 redis.call('hdel', KEYS[1], lruItem);                 redis.call('zrem', KEYS[2], lruItem);                 redis.call('zrem', KEYS[3], lruItem);                 redis.call('zrem', lastAccessTimeSetName, lruItem); if lruItemValue ~= false and hasListeners ~= false then                  local removedChannelName = KEYS[7]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                redis.call(ARGV[7], removedChannelName, msg); end;             end;         end;     end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[5]); end; end; local value = struct.pack('dLc0', ARGV[4], string.len(ARGV[6]), ARGV[6]); redis.call('hset', KEYS[1], ARGV[5], value); if insertable == true then if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[5]), ARGV[5], string.len(ARGV[6]), ARGV[6]); redis.call(ARGV[7], KEYS[4], msg); end;return nil;end; local t, val = struct.unpack('dLc0', v); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[5]), ARGV[5], string.len(ARGV[6]), ARGV[6], string.len(val), val); redis.call(ARGV[7], KEYS[5], msg); end;return val", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getCreatedChannelName(name), this.getUpdatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), ttlTimeout, maxIdleTimeout, maxIdleDelta, this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
        return future;
    }
    
    @Override
    public V getWithTTLOnly(final K key) {
        return this.get(this.getWithTTLOnlyAsync(key));
    }
    
    private RFuture<V> getWithTTLOnlyOperationAsync(final K key) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalReadAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value == false then return nil; end; local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if expireDate <= tonumber(ARGV[1]) then return nil; end; return val; ", Arrays.asList(name, this.getTimeoutSetName(name)), System.currentTimeMillis(), this.encodeMapKey(key));
    }
    
    @Override
    public RFuture<V> getWithTTLOnlyAsync(final K key) {
        this.checkKey(key);
        final RFuture<V> future = this.getWithTTLOnlyOperationAsync(key);
        if (this.hasNoLoader()) {
            return future;
        }
        final CompletionStage<V> f = future.thenCompose(res -> {
            if (res == null) {
                return this.loadValue((K)key, false);
            }
            else {
                return CompletableFuture.completedFuture(res);
            }
        });
        return new CompletableFutureWrapper<V>(f);
    }
    
    @Override
    public Map<K, V> getAllWithTTLOnly(final Set<K> keys) {
        return this.get(this.getAllWithTTLOnlyAsync(keys));
    }
    
    @Override
    public RFuture<Map<K, V>> getAllWithTTLOnlyAsync(final Set<K> keys) {
        if (keys.isEmpty()) {
            return new CompletableFutureWrapper<Map<K, V>>(Collections.emptyMap());
        }
        final RFuture<Map<K, V>> future = this.getAllWithTTLOnlyOperationAsync(keys);
        if (this.hasNoLoader()) {
            return future;
        }
        final long threadId = Thread.currentThread().getId();
        final CompletionStage<Map<K, V>> f = future.thenCompose(res -> {
            if (!res.keySet().containsAll(keys)) {
                final Set<K> newKeys = new HashSet<K>(keys);
                newKeys.removeAll(res.keySet());
                final CompletionStage<Map<K, V>> ff = this.loadAllMapAsync(newKeys.spliterator(), false, 1, threadId);
                return (CompletionStage<Map<K, V>>)(CompletionStage<Map<K, V>>)ff.thenApply(map -> {
                    res.putAll(map);
                    return res;
                });
            }
            else {
                return (CompletionStage<Map<K, V>>)(CompletionStage<Map<K, V>>)CompletableFuture.completedFuture(res);
            }
        });
        return new CompletableFutureWrapper<Map<K, V>>(f);
    }
    
    protected RFuture<Map<K, V>> getAllWithTTLOnlyOperationAsync(final Set<K> keys) {
        final List<Object> args = new ArrayList<Object>(keys.size() + 1);
        final List<Object> plainKeys = new ArrayList<Object>(keys);
        args.add(System.currentTimeMillis());
        this.encodeMapKeys(args, keys);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", new MapValueDecoder<Object>((MultiDecoder<Object>)new MapGetAllDecoder(plainKeys, 0))), "local expireHead = redis.call('zrange', KEYS[2], 0, 0, 'withscores'); local currentTime = tonumber(table.remove(ARGV, 1)); local hasExpire = #expireHead == 2 and tonumber(expireHead[2]) <= currentTime; local map = {}; local values = redis.call('hmget', KEYS[1], unpack(ARGV));for i = 1, #values, 1 do     local value = values[i];     map[i] = false;    if value ~= false then         local key = ARGV[i];         local t, val = struct.unpack('dLc0', value);         map[i] = val;         if hasExpire then             local expireDate = redis.call('zscore', KEYS[2], key);             if expireDate ~= false and tonumber(expireDate) <= currentTime then                 map[i] = false;             end;         end;     end; end; return map;", Arrays.asList(this.getRawName(), this.timeoutSetName), args.toArray());
    }
    
    @Override
    public long remainTimeToLive(final K key) {
        return this.get(this.remainTimeToLiveAsync(key));
    }
    
    @Override
    public RFuture<Long> remainTimeToLiveAsync(final K key) {
        this.checkKey(key);
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_LONG, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value == false then return -2; end; local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate == 92233720368547758 then return -1; end;if expireDate > tonumber(ARGV[1]) then return expireDate - ARGV[1]; else return -2; end; return val; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name)), System.currentTimeMillis(), this.encodeMapKey(key));
    }
    
    String getTimeoutSetName(final String name) {
        return RedissonObject.prefixName("redisson__timeout__set", name);
    }
    
    String getLastAccessTimeSetName(final String name) {
        return RedissonObject.prefixName("redisson__map_cache__last_access__set", name);
    }
    
    String getIdleSetName(final String name) {
        return RedissonObject.prefixName("redisson__idle__set", name);
    }
    
    String getOptionsName(final String name) {
        return RedissonObject.suffixName(name, "redisson_options");
    }
    
    String getCreatedChannelName(final String name) {
        return RedissonObject.prefixName("redisson_map_cache_created", name);
    }
    
    String getCreatedChannelName() {
        return RedissonObject.prefixName("redisson_map_cache_created", this.getRawName());
    }
    
    String getUpdatedChannelName() {
        return RedissonObject.prefixName("redisson_map_cache_updated", this.getRawName());
    }
    
    String getUpdatedChannelName(final String name) {
        return RedissonObject.prefixName("redisson_map_cache_updated", name);
    }
    
    String getExpiredChannelName(final String name) {
        return RedissonObject.prefixName("redisson_map_cache_expired", name);
    }
    
    String getExpiredChannelName() {
        return RedissonObject.prefixName("redisson_map_cache_expired", this.getRawName());
    }
    
    String getRemovedChannelName() {
        return RedissonObject.prefixName("redisson_map_cache_removed", this.getRawName());
    }
    
    String getRemovedChannelName(final String name) {
        return RedissonObject.prefixName("redisson_map_cache_removed", name);
    }
    
    @Override
    protected RFuture<V> removeOperationAsync(final K key) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value == false then return nil; end; local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate <= tonumber(ARGV[1]) then return nil; end; redis.call('zrem', KEYS[2], ARGV[2]); redis.call('zrem', KEYS[3], ARGV[2]); redis.call('zrem', KEYS[5], ARGV[2]); redis.call('hdel', KEYS[1], ARGV[2]); local hasListeners = redis.call('hget', KEYS[6], 'has-listeners'); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(val), val); redis.call(ARGV[3], KEYS[4], msg); end; return val; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getRemovedChannelName(name), this.getLastAccessTimeSetName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.publishCommand);
    }
    
    @Override
    protected RFuture<List<Long>> fastRemoveOperationBatchAsync(final K... keys) {
        final List<Object> args = new ArrayList<Object>(keys.length);
        args.add(this.publishCommand);
        this.encodeMapKeys(args, Arrays.asList(keys));
        final RFuture<List<Long>> future = this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LIST, "local publishCommand = table.remove(ARGV, 1); local maxSize = tonumber(redis.call('hget', KEYS[6], 'max-size')); if maxSize ~= nil and maxSize ~= 0 then     redis.call('zrem', KEYS[5], unpack(ARGV)); end; redis.call('zrem', KEYS[3], unpack(ARGV)); redis.call('zrem', KEYS[2], unpack(ARGV)); local hasListeners = redis.call('hget', KEYS[6], 'has-listeners'); if hasListeners ~= false then for i, key in ipairs(ARGV) do local v = redis.call('hget', KEYS[1], key); if v ~= false then local t, val = struct.unpack('dLc0', v); local msg = struct.pack('Lc0Lc0', string.len(key), key, string.len(val), val); redis.call(publishCommand, KEYS[4], msg); end; end; end; local result = {}; for i = 1, #ARGV, 1 do local val = redis.call('hdel', KEYS[1], ARGV[i]); table.insert(result, val); end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.getRemovedChannelName(), this.lastAccessTimeSetName, this.optionsName), args.toArray());
        return future;
    }
    
    @Override
    protected RFuture<Long> fastRemoveOperationAsync(final K... keys) {
        final List<Object> params = new ArrayList<Object>(keys.length);
        params.add(this.publishCommand);
        this.encodeMapKeys(params, Arrays.asList(keys));
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LONG, "local publishCommand = table.remove(ARGV, 1); local maxSize = tonumber(redis.call('hget', KEYS[6], 'max-size')); for i=1, #ARGV, 5000 do if maxSize ~= nil and maxSize ~= 0 then redis.call('zrem', KEYS[5], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; redis.call('zrem', KEYS[3], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) redis.call('zrem', KEYS[2], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; local hasListeners = redis.call('hget', KEYS[6], 'has-listeners'); if hasListeners ~= false then for i, key in ipairs(ARGV) do local v = redis.call('hget', KEYS[1], key); if v ~= false then local t, val = struct.unpack('dLc0', v); local msg = struct.pack('Lc0Lc0', string.len(key), key, string.len(val), val); redis.call(publishCommand, KEYS[4], msg); end; end; end; local n = 0;for i=1, #ARGV, 5000 do n = n + redis.call('hdel', KEYS[1], unpack(ARGV, i, math.min(i+4999, table.getn(ARGV)))) end; return n; ", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.getRemovedChannelName(), this.lastAccessTimeSetName, this.optionsName), params.toArray());
    }
    
    @Override
    public RFuture<ScanResult<Object>> scanKeyIteratorAsync(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        final List<Object> params = new ArrayList<Object>();
        params.add(System.currentTimeMillis());
        params.add(startPos);
        if (pattern != null) {
            params.add(pattern);
        }
        params.add(count);
        final RedisCommand<MapCacheKeyScanResult<Object>> evalScan = new RedisCommand<MapCacheKeyScanResult<Object>>("EVAL", (MultiDecoder<MapCacheKeyScanResult<Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new MapCacheKeyScanResultDecoder(), new ObjectDecoder(this.codec.getMapKeyDecoder()) }));
        final RFuture<MapCacheKeyScanResult<Object>> future = this.commandExecutor.evalReadAsync(client, name, this.codec, evalScan, "local result = {}; local idleKeys = {}; local res; if (#ARGV == 4) then  res = redis.call('hscan', KEYS[1], ARGV[2], 'match', ARGV[3], 'count', ARGV[4]); else  res = redis.call('hscan', KEYS[1], ARGV[2], 'count', ARGV[3]); end;local currentTime = tonumber(ARGV[1]); for i, value in ipairs(res[2]) do if i % 2 == 0 then local key = res[2][i-1]; local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], key); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; local t, val = struct.unpack('dLc0', value); if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], key); if expireIdle ~= false then if tonumber(expireIdle) > currentTime and expireDate > currentTime then table.insert(idleKeys, key); end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > currentTime then table.insert(result, key); end; end; end;return {res[1], result, idleKeys};", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name)), params.toArray());
        final CompletionStage<MapCacheKeyScanResult<Object>> f = future.thenApply(res -> {
            if (res.getIdleKeys().isEmpty()) {
                return res;
            }
            else {
                final List<Object> args = new ArrayList<Object>(res.getIdleKeys().size() + 1);
                args.add(System.currentTimeMillis());
                this.encodeMapKeys(args, res.getIdleKeys());
                final CommandAsyncExecutor commandExecutor = this.commandExecutor;
                final Codec codec = this.codec;
                new(ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand.class)();
                new MapValueDecoder(new MapGetAllDecoder(args, 1));
                final MapValueDecoder replayMultiDecoder;
                final String name2;
                new RedisCommand(name2, replayMultiDecoder);
                final RedisCommand<Object> redisCommand;
                commandExecutor.evalWriteAsync(name, codec, redisCommand, "local currentTime = tonumber(table.remove(ARGV, 1)); local map = redis.call('hmget', KEYS[1], unpack(ARGV)); for i = #map, 1, -1 do local value = map[i]; if value ~= false then local key = ARGV[i]; local t, val = struct.unpack('dLc0', value); if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[2], key); if expireIdle ~= false then if tonumber(expireIdle) > currentTime then redis.call('zadd', KEYS[2], t + currentTime, key); end; end; end; end; end; ", Arrays.asList(name, this.getIdleSetName(name)), args.toArray());
                return res;
            }
        });
        return new CompletableFutureWrapper<ScanResult<Object>>((CompletionStage<ScanResult<Object>>)f);
    }
    
    @Override
    public RFuture<ScanResult<Map.Entry<Object, Object>>> scanIteratorAsync(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        final List<Object> params = new ArrayList<Object>();
        params.add(System.currentTimeMillis());
        params.add(startPos);
        if (pattern != null) {
            params.add(pattern);
        }
        params.add(count);
        final RFuture<MapCacheScanResult<Object, Object>> future = this.commandExecutor.evalReadAsync(client, name, this.codec, RedissonMapCache.SCAN, "local result = {}; local idleKeys = {}; local res; if (#ARGV == 4) then  res = redis.call('hscan', KEYS[1], ARGV[2], 'match', ARGV[3], 'count', ARGV[4]); else  res = redis.call('hscan', KEYS[1], ARGV[2], 'count', ARGV[3]); end;local currentTime = tonumber(ARGV[1]); for i, value in ipairs(res[2]) do if i % 2 == 0 then local key = res[2][i-1]; local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], key); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; local t, val = struct.unpack('dLc0', value); if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], key); if expireIdle ~= false then if tonumber(expireIdle) > currentTime and expireDate > currentTime then table.insert(idleKeys, key); end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > currentTime then table.insert(result, key); table.insert(result, val); end; end; end;return {res[1], result, idleKeys};", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name)), params.toArray());
        final CompletionStage<MapCacheScanResult<Object, Object>> f = future.thenApply(res -> {
            if (res.getIdleKeys().isEmpty()) {
                return res;
            }
            else {
                final List<Object> args = new ArrayList<Object>(res.getIdleKeys().size() + 1);
                args.add(System.currentTimeMillis());
                this.encodeMapKeys(args, res.getIdleKeys());
                final CommandAsyncExecutor commandExecutor = this.commandExecutor;
                final Codec codec = this.codec;
                new(ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand.class)();
                new MapValueDecoder(new MapGetAllDecoder(args, 1));
                final MapValueDecoder replayMultiDecoder;
                final String name2;
                new RedisCommand(name2, replayMultiDecoder);
                final RedisCommand<Object> redisCommand;
                commandExecutor.evalWriteAsync(name, codec, redisCommand, "local currentTime = tonumber(table.remove(ARGV, 1)); local map = redis.call('hmget', KEYS[1], unpack(ARGV)); for i = #map, 1, -1 do local value = map[i]; if value ~= false then local key = ARGV[i]; local t, val = struct.unpack('dLc0', value); if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[2], key); if expireIdle ~= false then if tonumber(expireIdle) > currentTime then redis.call('zadd', KEYS[2], t + currentTime, key); end; end; end; end; end; ", Arrays.asList(name, this.getIdleSetName(name)), args.toArray());
                return res;
            }
        });
        return new CompletableFutureWrapper<ScanResult<Map.Entry<Object, Object>>>((CompletionStage<ScanResult<Map.Entry<Object, Object>>>)f);
    }
    
    @Override
    protected RFuture<Boolean> fastPutOperationAsync(final K key, final V value) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local insertable = false; local v = redis.call('hget', KEYS[1], ARGV[2]); if v == false then insertable = true; else local t, val = struct.unpack('dLc0', v); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]); if expireIdle ~= false then expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate <= tonumber(ARGV[1]) then redis.call('zrem', KEYS[2], ARGV[2]); redis.call('zrem', KEYS[3], ARGV[2]); insertable = true; end; end; local val = struct.pack('dLc0', 0, string.len(ARGV[3]), ARGV[3]); redis.call('hset', KEYS[1], ARGV[2], val); local hasListeners = redis.call('hget', KEYS[8], 'has-listeners'); local maxSize = tonumber(redis.call('hget', KEYS[8], 'max-size'));if maxSize ~= nil and maxSize ~= 0 then     local currentTime = tonumber(ARGV[1]);     local lastAccessTimeSetName = KEYS[6]; local mode = redis.call('hget', KEYS[8], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); end;     local cacheSize = tonumber(redis.call('hlen', KEYS[1]));     if cacheSize > maxSize then         local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize - 1);         for index, lruItem in ipairs(lruItems) do             if lruItem and lruItem ~= ARGV[2] then                 local lruItemValue = redis.call('hget', KEYS[1], lruItem);                 redis.call('hdel', KEYS[1], lruItem);                 redis.call('zrem', KEYS[2], lruItem);                 redis.call('zrem', KEYS[3], lruItem);                 redis.call('zrem', lastAccessTimeSetName, lruItem);  if lruItemValue ~= false and hasListeners ~= false then                 local removedChannelName = KEYS[7]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                redis.call(ARGV[4], removedChannelName, msg); end;             end;         end;     end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end; end; if insertable == true then if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call(ARGV[4], KEYS[4], msg); end; return 1;else if hasListeners ~= false then local t, val = struct.unpack('dLc0', v); local msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3], string.len(val), val); redis.call(ARGV[4], KEYS[5], msg); end; return 0;end;", Arrays.asList(this.getRawName(key), this.getTimeoutSetName(name), this.getIdleSetName(name), this.getCreatedChannelName(name), this.getUpdatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
    }
    
    @Override
    protected RFuture<Boolean> fastPutIfExistsOperationAsync(final K key, final V value) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[2]); local lastAccessTimeSetName = KEYS[5]; local maxSize = tonumber(redis.call('hget', KEYS[7], 'max-size')); local hasListeners = redis.call('hget', KEYS[7], 'has-listeners'); local currentTime = tonumber(ARGV[1]); if value ~= false then local val = struct.pack('dLc0', 0, string.len(ARGV[3]), ARGV[3]); redis.call('hset', KEYS[1], ARGV[2], val); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call(ARGV[4], KEYS[4], msg); end; if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[7], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); end;     local cacheSize = tonumber(redis.call('hlen', KEYS[1]));     if cacheSize > maxSize then         local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize - 1);         for index, lruItem in ipairs(lruItems) do             if lruItem and lruItem ~= ARGV[2] then                 local lruItemValue = redis.call('hget', KEYS[1], lruItem);                 redis.call('hdel', KEYS[1], lruItem);                 redis.call('zrem', KEYS[2], lruItem);                 redis.call('zrem', KEYS[3], lruItem);                 redis.call('zrem', lastAccessTimeSetName, lruItem);  if lruItemValue ~= false and hasListeners ~= false then                 local removedChannelName = KEYS[6]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                redis.call(ARGV[4], removedChannelName, msg); end;             end;         end;     end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end; end; return 1; end; return 0; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getUpdatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
    }
    
    @Override
    protected RFuture<Boolean> fastPutIfAbsentOperationAsync(final K key, final V value) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[2]); local lastAccessTimeSetName = KEYS[5]; local maxSize = tonumber(redis.call('hget', KEYS[7], 'max-size')); local hasListeners = redis.call('hget', KEYS[7], 'has-listeners'); local currentTime = tonumber(ARGV[1]); if value == false then local val = struct.pack('dLc0', 0, string.len(ARGV[3]), ARGV[3]); redis.call('hset', KEYS[1], ARGV[2], val); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call(ARGV[4], KEYS[4], msg); end; if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[7], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); end;     local cacheSize = tonumber(redis.call('hlen', KEYS[1]));     if cacheSize > maxSize then         local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize - 1);         for index, lruItem in ipairs(lruItems) do             if lruItem and lruItem ~= ARGV[2] then                 local lruItemValue = redis.call('hget', KEYS[1], lruItem);                 redis.call('hdel', KEYS[1], lruItem);                 redis.call('zrem', KEYS[2], lruItem);                 redis.call('zrem', KEYS[3], lruItem);                 redis.call('zrem', lastAccessTimeSetName, lruItem);  if lruItemValue ~= false and hasListeners ~= false then                 local removedChannelName = KEYS[6]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                redis.call(ARGV[4], removedChannelName, msg); end;             end;         end;     end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end; end; return 1; end; if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[7], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[2]); else redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[2]); end; end; local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]); if expireIdle ~= false then if tonumber(expireIdle) > tonumber(ARGV[1]) then redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), ARGV[2]); end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > tonumber(ARGV[1]) then return 0; end; redis.call('zrem', KEYS[2], ARGV[2]); redis.call('zrem', KEYS[3], ARGV[2]); local val = struct.pack('dLc0', 0, string.len(ARGV[3]), ARGV[3]); redis.call('hset', KEYS[1], ARGV[2], val); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call(ARGV[4], KEYS[4], msg); end; return 1; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getCreatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
    }
    
    @Override
    public boolean fastPutIfAbsent(final K key, final V value, final long ttl, final TimeUnit ttlUnit) {
        return this.fastPutIfAbsent(key, value, ttl, ttlUnit, 0L, null);
    }
    
    @Override
    public boolean fastPutIfAbsent(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        return this.get(this.fastPutIfAbsentAsync(key, value, ttl, ttlUnit, maxIdleTime, maxIdleUnit));
    }
    
    @Override
    public RFuture<Boolean> fastPutIfAbsentAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        this.checkKey(key);
        this.checkValue(value);
        if (ttl < 0L) {
            throw new IllegalArgumentException("ttl can't be negative");
        }
        if (maxIdleTime < 0L) {
            throw new IllegalArgumentException("maxIdleTime can't be negative");
        }
        if (ttl == 0L && maxIdleTime == 0L) {
            return this.fastPutIfAbsentAsync(key, value);
        }
        if (ttl > 0L && ttlUnit == null) {
            throw new NullPointerException("ttlUnit param can't be null");
        }
        if (maxIdleTime > 0L && maxIdleUnit == null) {
            throw new NullPointerException("maxIdleUnit param can't be null");
        }
        long ttlTimeout = 0L;
        if (ttl > 0L) {
            ttlTimeout = System.currentTimeMillis() + ttlUnit.toMillis(ttl);
        }
        long maxIdleTimeout = 0L;
        long maxIdleDelta = 0L;
        if (maxIdleTime > 0L) {
            maxIdleDelta = maxIdleUnit.toMillis(maxIdleTime);
            maxIdleTimeout = System.currentTimeMillis() + maxIdleDelta;
        }
        final String name = this.getRawName(key);
        final RFuture<Boolean> future = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local insertable = false; local value = redis.call('hget', KEYS[1], ARGV[5]); if value == false then     insertable = true; else     if insertable == false then         local t, val = struct.unpack('dLc0', value);         local expireDate = 92233720368547758;         local expireDateScore = redis.call('zscore', KEYS[2], ARGV[5]);         if expireDateScore ~= false then             expireDate = tonumber(expireDateScore)         end;         if t ~= 0 then             local expireIdle = redis.call('zscore', KEYS[3], ARGV[5]);             if expireIdle ~= false then                 expireDate = math.min(expireDate, tonumber(expireIdle))             end;         end;         if expireDate <= tonumber(ARGV[1]) then             insertable = true;         end;     end; end; if insertable == true then     if tonumber(ARGV[2]) > 0 then         redis.call('zadd', KEYS[2], ARGV[2], ARGV[5]);     else         redis.call('zrem', KEYS[2], ARGV[5]);     end;     if tonumber(ARGV[3]) > 0 then         redis.call('zadd', KEYS[3], ARGV[3], ARGV[5]);     else         redis.call('zrem', KEYS[3], ARGV[5]);     end; local hasListeners = redis.call('hget', KEYS[7], 'has-listeners');     local maxSize = tonumber(redis.call('hget', KEYS[7], 'max-size'));     if maxSize ~= nil and maxSize ~= 0 then         local currentTime = tonumber(ARGV[1]);         local lastAccessTimeSetName = KEYS[5]; local mode = redis.call('hget', KEYS[7], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, ARGV[5]); end;         local cacheSize = tonumber(redis.call('hlen', KEYS[1]));         if cacheSize >= maxSize then             local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize);             for index, lruItem in ipairs(lruItems) do                 if lruItem and lruItem ~= ARGV[5] then                     local lruItemValue = redis.call('hget', KEYS[1], lruItem);                     redis.call('hdel', KEYS[1], lruItem);                     redis.call('zrem', KEYS[2], lruItem);                     redis.call('zrem', KEYS[3], lruItem);                     redis.call('zrem', lastAccessTimeSetName, lruItem);  if lruItemValue ~= false and hasListeners ~= false then                     local removedChannelName = KEYS[6]; local ttl, obj = struct.unpack('dLc0', lruItemValue);                    local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                    redis.call(ARGV[7], removedChannelName, msg); end;                 end;             end;         end; if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, ARGV[5]); end;     end;     local val = struct.pack('dLc0', ARGV[4], string.len(ARGV[6]), ARGV[6]);     redis.call('hset', KEYS[1], ARGV[5], val); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(ARGV[5]), ARGV[5], string.len(ARGV[6]), ARGV[6]); redis.call(ARGV[7], KEYS[4], msg); end;     return 1; else     return 0; end; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getCreatedChannelName(name), this.getLastAccessTimeSetName(name), this.getRemovedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), ttlTimeout, maxIdleTimeout, maxIdleDelta, this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
        if (this.hasNoWriter()) {
            return future;
        }
        final MapWriterTask.Add listener = new MapWriterTask.Add(key, value);
        return this.mapWriterFuture(future, listener, Function.identity());
    }
    
    @Override
    protected RFuture<Boolean> replaceOperationAsync(final K key, final V oldValue, final V newValue) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local v = redis.call('hget', KEYS[1], ARGV[2]); if v == false then     return 0; end; local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then     expireDate = tonumber(expireDateScore) end; local t, val = struct.unpack('dLc0', v); if t ~= 0 then     local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]);     if tonumber(expireIdle) > tonumber(ARGV[1]) then         redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), ARGV[2]);     end ;    if expireIdle ~= false then         expireDate = math.min(expireDate, tonumber(expireIdle))     end; end; if expireDate > tonumber(ARGV[1]) and val == ARGV[3] then local hasListeners = redis.call('hget', KEYS[5], 'has-listeners'); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[4]), ARGV[4], string.len(ARGV[3]), ARGV[3]); redis.call(ARGV[5], KEYS[4], msg); end;     local value = struct.pack('dLc0', t, string.len(ARGV[4]), ARGV[4]);     redis.call('hset', KEYS[1], ARGV[2], value);     return 1; end; return 0; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getUpdatedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(oldValue), this.encodeMapValue(newValue), this.publishCommand);
    }
    
    @Override
    protected RFuture<Boolean> fastReplaceOperationAsync(final K key, final V value) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value == false then     return 0; end; local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then     expireDate = tonumber(expireDateScore) end; if t ~= 0 then     local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]);     if tonumber(expireIdle) > tonumber(ARGV[1]) then         redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), ARGV[2]);     end ;    if expireIdle ~= false then         expireDate = math.min(expireDate, tonumber(expireIdle))     end; end; if expireDate <= tonumber(ARGV[1]) then     return 0; end; local value = struct.pack('dLc0', t, string.len(ARGV[3]), ARGV[3]); redis.call('hset', KEYS[1], ARGV[2], value); local hasListeners = redis.call('hget', KEYS[5], 'has-listeners'); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3], string.len(val), val); redis.call(ARGV[4], KEYS[4], msg); end; return 1; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getUpdatedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
    }
    
    @Override
    protected RFuture<V> replaceOperationAsync(final K key, final V value) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value == false then     return nil; end; local t, val = struct.unpack('dLc0', value); local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false then     expireDate = tonumber(expireDateScore) end; if t ~= 0 then     local expireIdle = redis.call('zscore', KEYS[3], ARGV[2]);     if tonumber(expireIdle) > tonumber(ARGV[1]) then         redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), ARGV[2]);     end ;    if expireIdle ~= false then         expireDate = math.min(expireDate, tonumber(expireIdle))     end; end; if expireDate <= tonumber(ARGV[1]) then     return nil; end; local hasListeners = redis.call('hget', KEYS[5], 'has-listeners'); local value = struct.pack('dLc0', t, string.len(ARGV[3]), ARGV[3]); redis.call('hset', KEYS[1], ARGV[2], value); if hasListeners ~= false then local msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3], string.len(val), val); redis.call(ARGV[4], KEYS[4], msg); end; return val; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getIdleSetName(name), this.getUpdatedChannelName(name), this.getOptionsName(name)), System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), this.publishCommand);
    }
    
    @Override
    protected RFuture<Void> putAllOperationAsync(final Map<? extends K, ? extends V> map) {
        final List<Object> params = new ArrayList<Object>(map.size() * 2 + 1);
        params.add(System.currentTimeMillis());
        params.add(this.publishCommand);
        this.encodeMapKeys(params, map);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local currentTime = tonumber(table.remove(ARGV, 1)); local publishCommand = table.remove(ARGV, 1); local maxSize = tonumber(redis.call('hget', KEYS[8], 'max-size'));local mode = redis.call('hget', KEYS[8], 'mode'); for i, value in ipairs(ARGV) do if i % 2 == 0 then local key = ARGV[i-1];local v = redis.call('hget', KEYS[1], key);local exists = false;if v ~= false then    local t, val = struct.unpack('dLc0', v);    local expireDate = 92233720368547758;    local expireDateScore = redis.call('zscore', KEYS[2], key);    if expireDateScore ~= false then        expireDate = tonumber(expireDateScore)    end;    if t ~= 0 then        local expireIdle = redis.call('zscore', KEYS[3], key);        if expireIdle ~= false then            expireDate = math.min(expireDate, tonumber(expireIdle))        end;    end;    if expireDate > tonumber(currentTime) then        exists = true;    end;end;local newvalue = struct.pack('dLc0', 0, string.len(value), value);redis.call('hset', KEYS[1], key, newvalue);local hasListeners = redis.call('hget', KEYS[8], 'has-listeners'); local lastAccessTimeSetName = KEYS[6];if exists == false then    if maxSize ~= nil and maxSize ~= 0 then if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, key); end;         local cacheSize = tonumber(redis.call('hlen', KEYS[1]));        if cacheSize > maxSize then            local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize - 1);            for index, lruItem in ipairs(lruItems) do                if lruItem and lruItem ~= key then                    local lruItemValue = redis.call('hget', KEYS[1], lruItem);                    redis.call('hdel', KEYS[1], lruItem);                    redis.call('zrem', KEYS[2], lruItem);                    redis.call('zrem', KEYS[3], lruItem);                    redis.call('zrem', lastAccessTimeSetName, lruItem); if lruItemValue ~= false and hasListeners ~= false then                     local removedChannelName = KEYS[7];local ttl, obj = struct.unpack('dLc0', lruItemValue);                    local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                    redis.call(publishCommand, removedChannelName, msg);end;                 end;            end        end;if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, key); end;     end;if hasListeners ~= false then     local msg = struct.pack('Lc0Lc0', string.len(key), key, string.len(value), value);    redis.call(publishCommand, KEYS[4], msg);end;else if hasListeners ~= false then local t, val = struct.unpack('dLc0', v);local msg = struct.pack('Lc0Lc0Lc0', string.len(key), key, string.len(value), value, string.len(val), val);redis.call(publishCommand, KEYS[5], msg);end;     if maxSize ~= nil and maxSize ~= 0 then if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, key); else redis.call('zincrby', lastAccessTimeSetName, 1, key); end;     end;end;end;end;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.getCreatedChannelName(), this.getUpdatedChannelName(), this.lastAccessTimeSetName, this.getRemovedChannelName(), this.optionsName), params.toArray());
    }
    
    private RFuture<Void> putAllOperationAsync(final Map<? extends K, ? extends V> map, final long ttl, final TimeUnit ttlUnit) {
        final List<Object> params = new ArrayList<Object>(map.size() * 2 + 2);
        params.add(System.currentTimeMillis());
        long ttlTimeout = 0L;
        if (ttl > 0L) {
            ttlTimeout = System.currentTimeMillis() + ttlUnit.toMillis(ttl);
        }
        params.add(ttlTimeout);
        params.add(this.publishCommand);
        this.encodeMapKeys(params, map);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local currentTime = tonumber(table.remove(ARGV, 1)); local ttl = table.remove(ARGV, 1); local publishCommand = table.remove(ARGV, 1); local ttlNumber = tonumber(ttl); local maxSize = tonumber(redis.call('hget', KEYS[8], 'max-size'));local mode = redis.call('hget', KEYS[8], 'mode'); for i, value in ipairs(ARGV) do if i % 2 == 0 then local key = ARGV[i-1];local v = redis.call('hget', KEYS[1], key);local exists = false;if v ~= false then    local t, val = struct.unpack('dLc0', v);    local expireDate = 92233720368547758;    local expireDateScore = redis.call('zscore', KEYS[2], key);    if expireDateScore ~= false then        expireDate = tonumber(expireDateScore)    end;    if t ~= 0 then        local expireIdle = redis.call('zscore', KEYS[3], key);        if expireIdle ~= false then            expireDate = math.min(expireDate, tonumber(expireIdle))        end;    end;    if expireDate > tonumber(currentTime) then        exists = true;    end;end;if ttlNumber > 0 then     redis.call('zadd', KEYS[2], ttl, key); else     redis.call('zrem', KEYS[2], key); end; local newvalue = struct.pack('dLc0', 0, string.len(value), value);redis.call('hset', KEYS[1], key, newvalue);local hasListeners = redis.call('hget', KEYS[8], 'has-listeners'); local lastAccessTimeSetName = KEYS[6];if exists == false then    if maxSize ~= nil and maxSize ~= 0 then if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, key); end;         local cacheSize = tonumber(redis.call('hlen', KEYS[1]));        if cacheSize > maxSize then            local lruItems = redis.call('zrange', lastAccessTimeSetName, 0, cacheSize - maxSize - 1);            for index, lruItem in ipairs(lruItems) do                if lruItem and lruItem ~= key then                    local lruItemValue = redis.call('hget', KEYS[1], lruItem);                    redis.call('hdel', KEYS[1], lruItem);                    redis.call('zrem', KEYS[2], lruItem);                    redis.call('zrem', KEYS[3], lruItem);                    redis.call('zrem', lastAccessTimeSetName, lruItem); if lruItemValue ~= false and hasListeners ~= false then                     local removedChannelName = KEYS[7];local ttl, obj = struct.unpack('dLc0', lruItemValue);                    local msg = struct.pack('Lc0Lc0', string.len(lruItem), lruItem, string.len(obj), obj);                    redis.call(publishCommand, removedChannelName, msg);end;                 end;            end        end;if mode == 'LFU' then redis.call('zincrby', lastAccessTimeSetName, 1, key); end;     end;if hasListeners ~= false then local msg = struct.pack('Lc0Lc0', string.len(key), key, string.len(value), value);redis.call(publishCommand, KEYS[4], msg);end; else if hasListeners ~= false then local t, val = struct.unpack('dLc0', v);local msg = struct.pack('Lc0Lc0Lc0', string.len(key), key, string.len(value), value, string.len(val), val);redis.call(publishCommand, KEYS[5], msg);end;     if maxSize ~= nil and maxSize ~= 0 then if mode == false or mode == 'LRU' then redis.call('zadd', lastAccessTimeSetName, currentTime, key); else redis.call('zincrby', lastAccessTimeSetName, 1, key); end;     end;end;end;end;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.getCreatedChannelName(), this.getUpdatedChannelName(), this.lastAccessTimeSetName, this.getRemovedChannelName(), this.optionsName), params.toArray());
    }
    
    @Override
    public int addListener(final MapEntryListener listener) {
        return this.get(this.addListenerAsync(listener));
    }
    
    protected RTopic getTopic(final String name) {
        if (this.getSubscribeService().isShardingSupported()) {
            return RedissonShardedTopic.createRaw(this.topicCodec, this.commandExecutor, name);
        }
        return RedissonTopic.createRaw(this.topicCodec, this.commandExecutor, name);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final MapEntryListener listener) {
        Objects.requireNonNull(listener);
        CompletionStage<Void> osTypeFuture = (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        if (this.osType == null) {
            final RFuture<Map<String, String>> serverFuture = this.commandExecutor.readAsync((String)null, StringCodec.INSTANCE, RedisCommands.INFO_SERVER, new Object[0]);
            osTypeFuture = serverFuture.thenAccept(res -> {
                final String os = res.get("os");
                if (os == null || os.contains("Windows")) {
                    this.osType = BaseEventCodec.OSType.WINDOWS;
                }
                else if (os.contains("NONSTOP")) {
                    this.osType = BaseEventCodec.OSType.HPNONSTOP;
                }
                this.topicCodec = new MapCacheEventCodec(this.codec, this.osType);
                return;
            }).thenCompose(r -> this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.HSET_VOID, this.optionsName, "has-listeners", 1));
        }
        CompletionStage<Integer> f = osTypeFuture.thenCompose(osType -> {
            if (listener instanceof EntryRemovedListener) {
                final RTopic topic = this.getTopic(this.getRemovedChannelName());
                return (CompletionStage<Integer>)topic.addListenerAsync(List.class, new MessageListener<List<Object>>() {
                    final /* synthetic */ MapEntryListener val$listener;
                    
                    @Override
                    public void onMessage(final CharSequence channel, final List<Object> msg) {
                        final EntryEvent<K, V> event = new EntryEvent<K, V>(RedissonMapCache.this, EntryEvent.Type.REMOVED, (K)msg.get(0), (V)msg.get(1), null);
                        ((EntryRemovedListener)this.val$listener).onRemoved(event);
                    }
                });
            }
            else if (listener instanceof EntryCreatedListener) {
                final RTopic topic2 = this.getTopic(this.getCreatedChannelName());
                return (CompletionStage<Integer>)topic2.addListenerAsync(List.class, new MessageListener<List<Object>>() {
                    final /* synthetic */ MapEntryListener val$listener;
                    
                    @Override
                    public void onMessage(final CharSequence channel, final List<Object> msg) {
                        final EntryEvent<K, V> event = new EntryEvent<K, V>(RedissonMapCache.this, EntryEvent.Type.CREATED, (K)msg.get(0), (V)msg.get(1), null);
                        ((EntryCreatedListener)this.val$listener).onCreated(event);
                    }
                });
            }
            else if (listener instanceof EntryUpdatedListener) {
                final RTopic topic3 = this.getTopic(this.getUpdatedChannelName());
                return (CompletionStage<Integer>)topic3.addListenerAsync(List.class, new MessageListener<List<Object>>() {
                    final /* synthetic */ MapEntryListener val$listener;
                    
                    @Override
                    public void onMessage(final CharSequence channel, final List<Object> msg) {
                        final EntryEvent<K, V> event = new EntryEvent<K, V>(RedissonMapCache.this, EntryEvent.Type.UPDATED, (K)msg.get(0), (V)msg.get(1), (V)msg.get(2));
                        ((EntryUpdatedListener)this.val$listener).onUpdated(event);
                    }
                });
            }
            else if (listener instanceof EntryExpiredListener) {
                final RTopic topic4 = this.getTopic(this.getExpiredChannelName());
                return (CompletionStage<Integer>)topic4.addListenerAsync(List.class, new MessageListener<List<Object>>() {
                    final /* synthetic */ MapEntryListener val$listener;
                    
                    @Override
                    public void onMessage(final CharSequence channel, final List<Object> msg) {
                        final EntryEvent<K, V> event = new EntryEvent<K, V>(RedissonMapCache.this, EntryEvent.Type.EXPIRED, (K)msg.get(0), (V)msg.get(1), null);
                        ((EntryExpiredListener)this.val$listener).onExpired(event);
                    }
                });
            }
            else {
                final CompletableFuture completableFuture;
                final CompletableFuture<Integer> res2 = completableFuture = new CompletableFuture();
                new IllegalArgumentException("Wrong listener type " + listener.getClass());
                final IllegalArgumentException ex;
                completableFuture.completeExceptionally(ex);
                return (CompletionStage<Integer>)(CompletionStage<Integer>)res2;
            }
        });
        f = f.thenApply(id -> {
            if (listener instanceof EntryRemovedListener) {
                this.addListenerId(this.getRemovedChannelName(), id);
            }
            if (listener instanceof EntryUpdatedListener) {
                this.addListenerId(this.getUpdatedChannelName(), id);
            }
            if (listener instanceof EntryCreatedListener) {
                this.addListenerId(this.getCreatedChannelName(), id);
            }
            if (listener instanceof EntryExpiredListener) {
                this.addListenerId(this.getExpiredChannelName(), id);
            }
            return id;
        });
        return new CompletableFutureWrapper<Integer>(f);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        super.removeListener(listenerId);
        final String topicName = this.getNameByListenerId(listenerId);
        if (topicName != null) {
            final RTopic topic = this.getTopic(topicName);
            this.removeListenerId(topicName, listenerId);
            topic.removeListener(listenerId);
        }
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        CompletionStage<Void> r = super.removeListenerAsync(listenerId);
        r = r.thenCompose(v -> {
            final String topicName = this.getNameByListenerId(listenerId);
            if (topicName != null) {
                final RTopic topic = this.getTopic(topicName);
                this.removeListenerId(topicName, listenerId);
                return (CompletionStage<Void>)topic.removeListenerAsync(listenerId);
            }
            else {
                return (CompletionStage<Void>)(CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
            }
        });
        return new CompletableFutureWrapper<Void>(r);
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName);
        return super.sizeInMemoryAsync(keys);
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        final String newName = keys.get(1);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName, newName, this.getTimeoutSetName(newName), this.getIdleSetName(newName), this.getLastAccessTimeSetName(newName), this.getOptionsName(newName));
        return super.copyAsync(kks, database, replace);
    }
    
    @Override
    public RFuture<Void> renameAsync(final String nn) {
        final String newName = this.mapName(nn);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName, newName, this.getTimeoutSetName(newName), this.getIdleSetName(newName), this.getLastAccessTimeSetName(newName), this.getOptionsName(newName));
        return this.renameAsync(this.commandExecutor, kks, () -> {
            this.setName(nn);
            this.timeoutSetName = this.getTimeoutSetName(this.getRawName());
            this.idleSetName = this.getIdleSetName(this.getRawName());
            this.lastAccessTimeSetName = this.getLastAccessTimeSetName(this.getRawName());
            this.optionsName = this.getOptionsName(this.getRawName());
        });
    }
    
    @Override
    public RFuture<Boolean> renamenxAsync(final String nn) {
        final String newName = this.mapName(nn);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName, newName, this.getTimeoutSetName(newName), this.getIdleSetName(newName), this.getLastAccessTimeSetName(newName), this.getOptionsName(newName));
        return this.renamenxAsync(this.commandExecutor, kks, value -> {
            if (value) {
                this.setName(nn);
                this.timeoutSetName = this.getTimeoutSetName(this.getRawName());
                this.idleSetName = this.getIdleSetName(this.getRawName());
                this.lastAccessTimeSetName = this.getLastAccessTimeSetName(this.getRawName());
                this.optionsName = this.getOptionsName(this.getRawName());
            }
        });
    }
    
    @Override
    public void clear() {
        this.get(this.clearAsync());
    }
    
    @Override
    public RFuture<Boolean> clearAsync() {
        return this.deleteAsync(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName);
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size')); if maxSize ~= nil and maxSize ~= 0 then redis.call('zadd', KEYS[4], 92233720368547758, 'redisson__expiretag'); if ARGV[2] ~= '' then redis.call('pexpire', KEYS[5], ARGV[1], ARGV[2]); redis.call('pexpire', KEYS[4], ARGV[1], ARGV[2]); else redis.call('pexpire', KEYS[5], ARGV[1]); redis.call('pexpire', KEYS[4], ARGV[1]); end; end; redis.call('zadd', KEYS[2], 92233720368547758, 'redisson__expiretag'); redis.call('zadd', KEYS[3], 92233720368547758, 'redisson__expiretag'); if ARGV[2] ~= '' then redis.call('pexpire', KEYS[2], ARGV[1], ARGV[2]); redis.call('pexpire', KEYS[3], ARGV[1], ARGV[2]); return redis.call('pexpireat', KEYS[1], ARGV[1], ARGV[2]); end; redis.call('pexpire', KEYS[2], ARGV[1]); redis.call('pexpire', KEYS[3], ARGV[1]); return redis.call('pexpire', KEYS[1], ARGV[1]); ", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), timeUnit.toMillis(timeToLive), param);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size')); if maxSize ~= nil and maxSize ~= 0 then redis.call('zadd', KEYS[4], 92233720368547758, 'redisson__expiretag'); if ARGV[2] ~= '' then redis.call('pexpireat', KEYS[5], ARGV[1], ARGV[2]); redis.call('pexpireat', KEYS[4], ARGV[1], ARGV[2]); else redis.call('pexpireat', KEYS[5], ARGV[1]); redis.call('pexpireat', KEYS[4], ARGV[1]); end; end; redis.call('zadd', KEYS[2], 92233720368547758, 'redisson__expiretag'); redis.call('zadd', KEYS[3], 92233720368547758, 'redisson__expiretag'); if ARGV[2] ~= '' then redis.call('pexpireat', KEYS[2], ARGV[1], ARGV[2]); redis.call('pexpireat', KEYS[3], ARGV[1], ARGV[2]); return redis.call('pexpireat', KEYS[1], ARGV[1], ARGV[2]); end; redis.call('pexpireat', KEYS[2], ARGV[1]); redis.call('pexpireat', KEYS[3], ARGV[1]); return redis.call('pexpireat', KEYS[1], ARGV[1]); ", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), timestamp, param);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size')); if maxSize ~= nil and maxSize ~= 0 then     redis.call('persist', KEYS[5]);     redis.call('zrem', KEYS[4], 92233720368547758, 'redisson__expiretag');     redis.call('persist', KEYS[4]); end; redis.call('zrem', KEYS[2], 'redisson__expiretag'); redis.call('persist', KEYS[2]); redis.call('zrem', KEYS[3], 'redisson__expiretag'); redis.call('persist', KEYS[3]); return redis.call('persist', KEYS[1]); ", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), new Object[0]);
    }
    
    @Override
    public RFuture<Set<K>> readAllKeySetAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_MAP_KEY_SET, "local s = redis.call('hgetall', KEYS[1]); local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size'));local result = {}; for i, v in ipairs(s) do if i % 2 == 0 then local t, val = struct.unpack('dLc0', v); local key = s[i-1];local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], key); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], key); if expireIdle ~= false then if tonumber(expireIdle) > tonumber(ARGV[1]) then redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), key); if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[5], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], tonumber(ARGV[1]), key); else redis.call('zincrby', KEYS[4], 1, key); end; end; end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > tonumber(ARGV[1]) then table.insert(result, key); end; end; end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), System.currentTimeMillis());
    }
    
    @Override
    public RFuture<Set<K>> randomKeysAsync(final int count) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_MAP_KEY_SET, "local s = redis.call('hrandfield', KEYS[1], ARGV[2], 'withvalues'); if s == false then return {};end; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size'));local result = {}; for i, v in ipairs(s) do if i % 2 == 0 then local t, val = struct.unpack('dLc0', v); local key = s[i-1];local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], key); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], key); if expireIdle ~= false then if tonumber(expireIdle) > tonumber(ARGV[1]) then redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), key); if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[5], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], tonumber(ARGV[1]), key); else redis.call('zincrby', KEYS[4], 1, key); end; end; end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > tonumber(ARGV[1]) then table.insert(result, key); end; end; end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), System.currentTimeMillis(), count);
    }
    
    @Override
    public RFuture<Map<K, V>> randomEntriesAsync(final int count) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_MAP, "local s = redis.call('hrandfield', KEYS[1], ARGV[2], 'withvalues'); if s == false then return {};end; local result = {}; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size'));for i, v in ipairs(s) do if i % 2 == 0 then local t, val = struct.unpack('dLc0', v); local key = s[i-1];local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], key); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], key); if expireIdle ~= false then if tonumber(expireIdle) > tonumber(ARGV[1]) then redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), key); if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[5], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], tonumber(ARGV[1]), key); else redis.call('zincrby', KEYS[4], 1, key); end; end; end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > tonumber(ARGV[1]) then table.insert(result, key); table.insert(result, val); end; end; end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), System.currentTimeMillis(), count);
    }
    
    @Override
    public RFuture<Set<Map.Entry<K, V>>> readAllEntrySetAsync() {
        return this.readAll(RedisCommands.EVAL_MAP_ENTRY);
    }
    
    private <R> RFuture<R> readAll(final RedisCommand<?> evalCommandType) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, evalCommandType, "local s = redis.call('hgetall', KEYS[1]); local result = {}; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size'));for i, v in ipairs(s) do if i % 2 == 0 then local t, val = struct.unpack('dLc0', v); local key = s[i-1];local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], key); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], key); if expireIdle ~= false then if tonumber(expireIdle) > tonumber(ARGV[1]) then redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), key); if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[5], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], tonumber(ARGV[1]), key); else redis.call('zincrby', KEYS[4], 1, key); end; end; end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > tonumber(ARGV[1]) then table.insert(result, key); table.insert(result, val); end; end; end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), System.currentTimeMillis());
    }
    
    @Override
    public RFuture<Map<K, V>> readAllMapAsync() {
        return this.readAll(RedisCommands.EVAL_MAP);
    }
    
    @Override
    public RFuture<Collection<V>> readAllValuesAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_MAP_VALUE_LIST, "local s = redis.call('hgetall', KEYS[1]); local result = {}; local maxSize = tonumber(redis.call('hget', KEYS[5], 'max-size')); for i, v in ipairs(s) do if i % 2 == 0 then local t, val = struct.unpack('dLc0', v); local key = s[i-1];local expireDate = 92233720368547758; local expireDateScore = redis.call('zscore', KEYS[2], key); if expireDateScore ~= false then expireDate = tonumber(expireDateScore) end; if t ~= 0 then local expireIdle = redis.call('zscore', KEYS[3], key); if expireIdle ~= false then if tonumber(expireIdle) > tonumber(ARGV[1]) then redis.call('zadd', KEYS[3], t + tonumber(ARGV[1]), key); if maxSize ~= nil and maxSize ~= 0 then local mode = redis.call('hget', KEYS[5], 'mode'); if mode == false or mode == 'LRU' then redis.call('zadd', KEYS[4], tonumber(ARGV[1]), key); else redis.call('zincrby', KEYS[4], 1, key); end; end; end; expireDate = math.min(expireDate, tonumber(expireIdle)) end; end; if expireDate > tonumber(ARGV[1]) then table.insert(result, val); end; end; end;return result;", Arrays.asList(this.getRawName(), this.timeoutSetName, this.idleSetName, this.lastAccessTimeSetName, this.optionsName), System.currentTimeMillis());
    }
    
    @Override
    public void destroy() {
        if (this.evictionScheduler != null) {
            this.evictionScheduler.remove(this.getRawName());
        }
        super.destroy();
        final List<String> channels = Arrays.asList(this.getCreatedChannelName(), this.getRemovedChannelName(), this.getUpdatedChannelName(), this.getExpiredChannelName());
        for (final String channel : channels) {
            final Collection<Integer> ids = this.getListenerIdsByName(channel);
            if (ids.isEmpty()) {
                continue;
            }
            final RTopic topic = this.getTopic(channel);
            for (final Integer listenerId : ids) {
                this.removeListenerId(channel, listenerId);
                topic.removeListener(listenerId);
            }
        }
    }
    
    static {
        SCAN = new RedisCommand<MapCacheScanResult<Object, Object>>("EVAL", (MultiDecoder<MapCacheScanResult<Object, Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new MapCacheScanResultReplayDecoder(), new ObjectMapDecoder(true) }));
    }
}
