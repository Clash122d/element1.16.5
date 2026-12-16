// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapEntryReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapValueDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectSetReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.LocalCacheUpdateListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.LocalCacheInvalidateListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCachedMessageCodec;
import java.util.AbstractMap;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.NumberConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCachedMapClear;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCachedMapInvalidate;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCachedMapUpdate;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCacheView;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCacheListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LocalCachedMapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.CacheValue;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.CacheKey;
import java.util.concurrent.ConcurrentMap;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLocalCachedMap;

public class RedissonLocalCachedMap<K, V> extends RedissonMap<K, V> implements RLocalCachedMap<K, V>
{
    public static final String TOPIC_SUFFIX = "topic";
    public static final String DISABLED_KEYS_SUFFIX = "disabled-keys";
    public static final String DISABLED_ACK_SUFFIX = ":topic";
    private static final RedisCommand<Set<Object>> ALL_VALUES;
    private static final RedisCommand<Set<Map.Entry<Object, Object>>> ALL_ENTRIES;
    private static final RedisCommand<Map<Object, Object>> ALL_MAP;
    private long cacheUpdateLogTime;
    private byte[] instanceId;
    private ConcurrentMap<CacheKey, CacheValue> cache;
    private ConcurrentMap<Object, CacheKey> cacheKeyMap;
    private int invalidateEntryOnChange;
    private LocalCachedMapOptions.SyncStrategy syncStrategy;
    private LocalCachedMapOptions.StoreMode storeMode;
    private boolean storeCacheMiss;
    private boolean isUseObjectAsCacheKey;
    private LocalCacheListener listener;
    private LocalCacheView<K, V> localCacheView;
    private String publishCommand;
    
    public RedissonLocalCachedMap(final Codec codec, final CommandAsyncExecutor connectionManager, final String name, final LocalCachedMapOptions<K, V> options, final EvictionScheduler evictionScheduler, final RedissonClient redisson, final WriteBehindService writeBehindService) {
        super(codec, connectionManager, name, redisson, options, writeBehindService);
        this.cacheUpdateLogTime = TimeUnit.MINUTES.toMillis(10L);
        this.init(options, evictionScheduler);
    }
    
    private void init(final LocalCachedMapOptions<K, V> options, final EvictionScheduler evictionScheduler) {
        if (options.getCacheProvider() == LocalCachedMapOptions.CacheProvider.CAFFEINE && options.isUseObjectAsCacheKey()) {
            throw new IllegalArgumentException("useObjectAsCacheKey cannot be true if cacheProvider is CAFFEINE");
        }
        this.syncStrategy = options.getSyncStrategy();
        this.storeMode = options.getStoreMode();
        this.storeCacheMiss = options.isStoreCacheMiss();
        this.isUseObjectAsCacheKey = options.isUseObjectAsCacheKey();
        this.localCacheView = new LocalCacheView<K, V>(options, this);
        this.cache = this.localCacheView.getCache();
        this.cacheKeyMap = this.localCacheView.getCacheKeyMap();
        (this.listener = new LocalCacheListener(this.getRawName(), this.commandExecutor, this, this.codec, options, this.cacheUpdateLogTime, this.getSubscribeService().isShardingSupported()) {
            @Override
            protected CacheValue updateCache(final ByteBuf keyBuf, final ByteBuf valueBuf) throws IOException {
                final CacheKey cacheKey = RedissonLocalCachedMap.this.localCacheView.toCacheKey(keyBuf);
                final Object key = RedissonLocalCachedMap.this.codec.getMapKeyDecoder().decode(keyBuf, null);
                final Object value = RedissonLocalCachedMap.this.codec.getMapValueDecoder().decode(valueBuf, null);
                RedissonLocalCachedMap.this.cachePut(cacheKey, key, value);
                return new CacheValue(key, value);
            }
        }).add(this.cache, this.cacheKeyMap);
        this.instanceId = this.listener.getInstanceId();
        this.publishCommand = this.listener.getPublishCommand();
        if (options.getSyncStrategy() != LocalCachedMapOptions.SyncStrategy.NONE) {
            this.invalidateEntryOnChange = 1;
        }
        if (options.getReconnectionStrategy() == LocalCachedMapOptions.ReconnectionStrategy.LOAD) {
            this.invalidateEntryOnChange = 2;
            evictionScheduler.schedule(this.listener.getUpdatesLogName(), this.cacheUpdateLogTime + TimeUnit.MINUTES.toMillis(1L));
        }
    }
    
    public LocalCacheView<K, V> getLocalCacheView() {
        return this.localCacheView;
    }
    
    private void broadcastLocalCacheStore(final V value, final ByteBuf mapKey, final CacheKey cacheKey) {
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return;
        }
        if (this.invalidateEntryOnChange != 0) {
            Object msg;
            if (this.syncStrategy == LocalCachedMapOptions.SyncStrategy.UPDATE) {
                final ByteBuf mapValue = this.encodeMapValue(value);
                msg = new LocalCachedMapUpdate(this.instanceId, mapKey, mapValue);
                mapValue.release();
            }
            else {
                msg = new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() });
            }
            this.listener.publishAsync(msg);
        }
        mapKey.release();
    }
    
    private CacheValue cachePut(final CacheKey cacheKey, final Object key, final Object value) {
        if (this.listener.isDisabled(cacheKey)) {
            return null;
        }
        final CacheValue newValue = new CacheValue(key, value);
        final CacheValue oldValue = this.cache.put(cacheKey, newValue);
        Object oldV = null;
        if (oldValue != null) {
            oldV = oldValue.getValue();
        }
        this.listener.notifyInvalidate(new CacheValue(key, oldV));
        this.listener.notifyUpdate(newValue);
        this.localCacheView.putCacheKey(key, cacheKey);
        return oldValue;
    }
    
    private CacheValue cachePutIfAbsent(final CacheKey cacheKey, final Object key, final Object value) {
        if (this.listener.isDisabled(cacheKey)) {
            return null;
        }
        return this.cache.putIfAbsent(cacheKey, new CacheValue(key, value));
    }
    
    private CacheValue cachePutIfExists(final CacheKey cacheKey, final Object key, final Object value) {
        if (this.listener.isDisabled(cacheKey)) {
            return null;
        }
        while (true) {
            final CacheValue v = this.cache.get(cacheKey);
            if (v == null) {
                return null;
            }
            if (this.cache.replace(cacheKey, v, new CacheValue(key, value))) {
                return v;
            }
        }
    }
    
    private CacheValue cacheReplace(final CacheKey cacheKey, final Object key, final Object value) {
        if (this.listener.isDisabled(cacheKey)) {
            return null;
        }
        return this.cache.replace(cacheKey, new CacheValue(key, value));
    }
    
    private boolean cacheReplace(final CacheKey cacheKey, final Object key, final Object oldValue, final Object newValue) {
        return !this.listener.isDisabled(cacheKey) && this.cache.replace(cacheKey, new CacheValue(key, oldValue), new CacheValue(key, newValue));
    }
    
    private boolean cacheRemove(final CacheKey cacheKey, final Object key, final Object value) {
        if (this.listener.isDisabled(cacheKey)) {
            return false;
        }
        if (this.isUseObjectAsCacheKey) {
            this.cacheKeyMap.remove(key);
        }
        return this.cache.remove(cacheKey, new CacheValue(key, value));
    }
    
    private CacheValue cacheRemove(final CacheKey cacheKey) {
        final CacheValue v = this.cache.remove(cacheKey);
        if (this.isUseObjectAsCacheKey && v != null) {
            this.cacheKeyMap.remove(v.getKey());
        }
        if (v != null) {
            this.listener.notifyInvalidate(v);
            this.listener.notifyUpdate(v);
        }
        return v;
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return new CompletableFutureWrapper<Integer>(this.cache.size());
        }
        return super.sizeAsync();
    }
    
    @Override
    public RFuture<Boolean> containsKeyAsync(final Object key) {
        this.checkKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(key);
        final CacheValue cacheValue = this.cache.get(cacheKey);
        if (cacheValue != null) {
            return new CompletableFutureWrapper<Boolean>(cacheValue.getValue() != null);
        }
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final String name = this.getRawName(key);
            final RFuture<Boolean> future = this.containsKeyOperationAsync(name, key);
            final CompletionStage<Boolean> result = future.thenCompose(res -> {
                if (this.hasNoLoader()) {
                    if (!res && this.storeCacheMiss) {
                        this.cachePut(cacheKey, key, null);
                    }
                    return CompletableFuture.completedFuture(res);
                }
                else if (!res) {
                    final CompletableFuture<V> f2 = this.loadValue((K)key, false);
                    return f2.thenApply(value -> {
                        if (this.storeCacheMiss || value != null) {
                            this.cachePut(cacheKey, key, value);
                        }
                        return Boolean.valueOf(value != null);
                    });
                }
                else {
                    return CompletableFuture.completedFuture(res);
                }
            });
            return new CompletableFutureWrapper<Boolean>(result);
        }
        if (this.hasNoLoader()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final CompletableFuture<V> future2 = this.loadValue((K)key, false);
        final CompletableFuture<Boolean> f = future2.thenApply(value -> {
            if (this.storeCacheMiss || value != null) {
                this.cachePut(cacheKey, key, value);
            }
            return Boolean.valueOf(value != null);
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public RFuture<Boolean> containsValueAsync(final Object value) {
        this.checkValue(value);
        final CacheValue cacheValue = new CacheValue(null, value);
        if (this.cache.containsValue(cacheValue)) {
            return new CompletableFutureWrapper<Boolean>(true);
        }
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        return super.containsValueAsync(value);
    }
    
    @Override
    protected RFuture<V> getAsync(final K key, final long threadId) {
        this.checkKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(key);
        final CacheValue cacheValue = this.cache.get(cacheKey);
        if (cacheValue != null && (this.storeCacheMiss || cacheValue.getValue() != null)) {
            return new CompletableFutureWrapper<V>((V)cacheValue.getValue());
        }
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final RFuture<V> future = super.getAsync(key, threadId);
            final CompletionStage<V> result = future.thenApply(value -> {
                if (this.storeCacheMiss || value != null) {
                    this.cachePut(cacheKey, key, value);
                }
                return value;
            });
            return new CompletableFutureWrapper<V>(result);
        }
        if (this.hasNoLoader()) {
            return new CompletableFutureWrapper<V>((V)null);
        }
        final CompletableFuture<V> future2 = this.loadValue(key, false, threadId);
        final CompletableFuture<V> f = future2.thenApply(value -> {
            if (this.storeCacheMiss || value != null) {
                this.cachePut(cacheKey, key, value);
            }
            return value;
        });
        return new CompletableFutureWrapper<V>(f);
    }
    
    protected byte[] generateLogEntryId(final byte[] keyHash) {
        final byte[] result = new byte[keyHash.length + 1 + 8];
        result[16] = 58;
        final byte[] id = this.getServiceManager().generateIdArray(8);
        System.arraycopy(keyHash, 0, result, 0, keyHash.length);
        System.arraycopy(id, 0, result, 17, id.length);
        return result;
    }
    
    @Override
    protected RFuture<V> putOperationAsync(final K key, final V value) {
        final ByteBuf mapKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(mapKey);
        final CacheValue prevValue = this.cachePut(cacheKey, key, value);
        this.broadcastLocalCacheStore(value, mapKey, cacheKey);
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            V val = null;
            if (prevValue != null) {
                val = (V)prevValue.getValue();
            }
            return new CompletableFutureWrapper<V>(val);
        }
        final ByteBuf mapValue = this.encodeMapValue(value);
        final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
        final ByteBuf msg = this.createSyncMessage(mapKey, mapValue, cacheKey);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_MAP_VALUE, "local v = redis.call('hget', KEYS[1], ARGV[1]); redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); if ARGV[4] == '1' then redis.call(ARGV[7], KEYS[2], ARGV[3]); end;if ARGV[4] == '2' then redis.call('zadd', KEYS[3], ARGV[5], ARGV[6]);redis.call(ARGV[7], KEYS[2], ARGV[3]); end;return v; ", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), mapKey, mapValue, msg, this.invalidateEntryOnChange, System.currentTimeMillis(), entryId, this.publishCommand);
    }
    
    protected ByteBuf createSyncMessage(final ByteBuf mapKey, final ByteBuf mapValue, final CacheKey cacheKey) {
        if (this.syncStrategy == LocalCachedMapOptions.SyncStrategy.UPDATE) {
            return this.encode(new LocalCachedMapUpdate(this.instanceId, mapKey, mapValue));
        }
        return this.encode(new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() }));
    }
    
    @Override
    protected RFuture<Boolean> fastPutOperationAsync(final K key, final V value) {
        final ByteBuf encodedKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(encodedKey);
        final CacheValue prevValue = this.cachePut(cacheKey, key, value);
        this.broadcastLocalCacheStore(value, encodedKey, cacheKey);
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return new CompletableFutureWrapper<Boolean>(prevValue == null);
        }
        final ByteBuf encodedValue = this.encodeMapValue(value);
        final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
        final ByteBuf msg = this.createSyncMessage(encodedKey, encodedValue, cacheKey);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "if ARGV[4] == '1' then redis.call(ARGV[7], KEYS[2], ARGV[3]); end;if ARGV[4] == '2' then redis.call('zadd', KEYS[3], ARGV[5], ARGV[6]);redis.call(ARGV[7], KEYS[2], ARGV[3]); end;if redis.call('hset', KEYS[1], ARGV[1], ARGV[2]) == 0 then return 0; end; return 1; ", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), encodedKey, encodedValue, msg, this.invalidateEntryOnChange, System.currentTimeMillis(), entryId, this.publishCommand);
    }
    
    @Override
    public void destroy() {
        super.destroy();
        this.cache.clear();
        if (this.isUseObjectAsCacheKey) {
            this.cacheKeyMap.clear();
        }
        this.listener.remove();
    }
    
    @Override
    protected RFuture<V> removeOperationAsync(final K key) {
        final ByteBuf keyEncoded = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(keyEncoded);
        final CacheValue value = this.cacheRemove(cacheKey);
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            keyEncoded.release();
            final LocalCachedMapInvalidate msg = new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() });
            this.listener.publishAsync(msg);
            V val = null;
            if (value != null) {
                val = (V)value.getValue();
            }
            return new CompletableFutureWrapper<V>(val);
        }
        final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
        final ByteBuf msgEncoded = this.encode(new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() }));
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_MAP_VALUE, "local v = redis.call('hget', KEYS[1], ARGV[1]); if redis.call('hdel', KEYS[1], ARGV[1]) == 1 then if ARGV[3] == '1' then redis.call(ARGV[6], KEYS[2], ARGV[2]); end; if ARGV[3] == '2' then redis.call('zadd', KEYS[3], ARGV[4], ARGV[5]);redis.call(ARGV[6], KEYS[2], ARGV[2]); end;end; return v", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), keyEncoded, msgEncoded, this.invalidateEntryOnChange, System.currentTimeMillis(), entryId, this.publishCommand);
    }
    
    @Override
    protected RFuture<List<Long>> fastRemoveOperationBatchAsync(final K... keys) {
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return new CompletableFutureWrapper<List<Long>>(Collections.emptyList());
        }
        if (this.invalidateEntryOnChange == 1) {
            final List<Object> params = new ArrayList<Object>(keys.length * 2 + 1);
            params.add(this.publishCommand);
            for (final K k : keys) {
                final ByteBuf keyEncoded = this.encodeMapKey(k);
                params.add(keyEncoded);
                final CacheKey cacheKey = this.localCacheView.toCacheKey(keyEncoded);
                this.cacheRemove(cacheKey);
                final ByteBuf msgEncoded = this.encode(new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() }));
                params.add(msgEncoded);
            }
            return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LIST, "local result = {}; for j = 2, #ARGV, 2 do local val = redis.call('hdel', KEYS[1], ARGV[j]);if val == 1 then redis.call(ARGV[1], KEYS[2], ARGV[j+1]); end;table.insert(result, val);end;return result;", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName()), params.toArray());
        }
        if (this.invalidateEntryOnChange == 2) {
            final List<Object> params = new ArrayList<Object>(keys.length * 3);
            params.add(System.currentTimeMillis());
            params.add(this.publishCommand);
            for (final K k : keys) {
                final ByteBuf keyEncoded = this.encodeMapKey(k);
                params.add(keyEncoded);
                final CacheKey cacheKey = this.localCacheView.toCacheKey(keyEncoded);
                this.cacheRemove(cacheKey);
                final ByteBuf msgEncoded = this.encode(new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() }));
                params.add(msgEncoded);
                final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
                params.add(entryId);
            }
            return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LIST, "local result = {}; for j = 3, #ARGV, 3 do local val = redis.call('hdel', KEYS[1], ARGV[j]);if val == 1 then redis.call('zadd', KEYS[3], ARGV[1], ARGV[j+2]);redis.call(ARGV[2], KEYS[2], ARGV[j+1]); end;table.insert(result, val);end;return result;", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), params.toArray());
        }
        final List<Object> params = new ArrayList<Object>(keys.length);
        for (final K k : keys) {
            final ByteBuf keyEncoded = this.encodeMapKey(k);
            params.add(keyEncoded);
            final CacheKey cacheKey = this.localCacheView.toCacheKey(keyEncoded);
            this.cacheRemove(cacheKey);
        }
        final RFuture<List<Long>> future = this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LIST, "local result = {}; for i = 1, #ARGV, 1 do local val = redis.call('hdel', KEYS[1], ARGV[i]); table.insert(result, val); end;return result;", Arrays.asList(this.getRawName()), params.toArray());
        return future;
    }
    
    @Override
    protected RFuture<Long> fastRemoveOperationAsync(final K... keys) {
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            long count = 0L;
            for (final K k : keys) {
                final CacheKey cacheKey = this.localCacheView.toCacheKey(k);
                final CacheValue val = this.cacheRemove(cacheKey);
                if (val != null) {
                    ++count;
                    final LocalCachedMapInvalidate msg = new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() });
                    this.listener.publishAsync(msg);
                }
            }
            return new CompletableFutureWrapper<Long>(count);
        }
        if (this.invalidateEntryOnChange == 1) {
            final List<Object> params = new ArrayList<Object>(keys.length * 2);
            params.add(this.publishCommand);
            for (final K i : keys) {
                final ByteBuf keyEncoded = this.encodeMapKey(i);
                params.add(keyEncoded);
                final CacheKey cacheKey = this.localCacheView.toCacheKey(keyEncoded);
                this.cacheRemove(cacheKey);
                final ByteBuf msgEncoded = this.encode(new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() }));
                params.add(msgEncoded);
            }
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LONG, "local counter = 0; for j = 2, #ARGV, 2 do if redis.call('hdel', KEYS[1], ARGV[j]) == 1 then redis.call(ARGV[1], KEYS[2], ARGV[j+1]); counter = counter + 1;end;end;return counter;", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName()), params.toArray());
        }
        if (this.invalidateEntryOnChange == 2) {
            final List<Object> params = new ArrayList<Object>(keys.length * 3);
            params.add(System.currentTimeMillis());
            params.add(this.publishCommand);
            for (final K i : keys) {
                final ByteBuf keyEncoded = this.encodeMapKey(i);
                params.add(keyEncoded);
                final CacheKey cacheKey = this.localCacheView.toCacheKey(keyEncoded);
                this.cacheRemove(cacheKey);
                final ByteBuf msgEncoded = this.encode(new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() }));
                params.add(msgEncoded);
                final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
                params.add(entryId);
            }
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LONG, "local counter = 0; for j = 3, #ARGV, 3 do if redis.call('hdel', KEYS[1], ARGV[j]) == 1 then redis.call('zadd', KEYS[3], ARGV[1], ARGV[j+2]);redis.call(ARGV[2], KEYS[2], ARGV[j+1]); counter = counter + 1;end;end;return counter;", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), params.toArray());
        }
        final List<Object> params = new ArrayList<Object>(keys.length + 1);
        params.add(this.getRawName());
        for (final K i : keys) {
            final ByteBuf keyEncoded = this.encodeMapKey(i);
            params.add(keyEncoded);
            final CacheKey cacheKey = this.localCacheView.toCacheKey(keyEncoded);
            this.cacheRemove(cacheKey);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.HDEL, params.toArray());
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.getRawName(), this.listener.getUpdatesLogName());
        return super.sizeInMemoryAsync(keys);
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        this.cache.clear();
        if (this.isUseObjectAsCacheKey) {
            this.cacheKeyMap.clear();
        }
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final CompletionStage<Boolean> f = this.clearLocalCacheAsync().thenApply(r -> true);
            return new CompletableFutureWrapper<Boolean>(f);
        }
        final ByteBuf msgEncoded = this.encode(new LocalCachedMapClear(this.instanceId, this.getServiceManager().generateIdArray(), false));
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('del', KEYS[1], KEYS[3]) > 0 and ARGV[2] ~= '0' then redis.call(ARGV[3], KEYS[2], ARGV[1]); return 1;end; return 0;", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), msgEncoded, this.invalidateEntryOnChange, this.publishCommand);
    }
    
    @Override
    public RFuture<Map<K, V>> getAllAsync(final Set<K> keys) {
        if (keys.isEmpty()) {
            return new CompletableFutureWrapper<Map<K, V>>(Collections.emptyMap());
        }
        final Map<K, V> result = new HashMap<K, V>();
        final Set<K> mapKeys = new HashSet<K>((Collection<? extends K>)keys);
        final Set<K> missedKeys = new HashSet<K>();
        final Iterator<K> iterator = mapKeys.iterator();
        K key = null;
        while (iterator.hasNext()) {
            key = iterator.next();
            final CacheKey cacheKey = this.localCacheView.toCacheKey(key);
            final CacheValue value = this.cache.get(cacheKey);
            if (value != null) {
                if (value.getValue() != null) {
                    result.put(key, (V)value.getValue());
                }
                iterator.remove();
            }
            else {
                missedKeys.add(key);
            }
        }
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final RFuture<Map<K, V>> future = super.getAllAsync(missedKeys);
            final CompletionStage<Map<K, V>> f = future.thenApply(map -> {
                result.putAll(map);
                this.cacheMap(map);
                if (this.storeCacheMiss) {
                    missedKeys.stream().filter(key -> !map.containsKey(key)).forEach(key -> {
                        final CacheKey cacheKey2 = this.localCacheView.toCacheKey(key);
                        this.cachePut(cacheKey2, key, null);
                        return;
                    });
                }
                return result;
            });
            return new CompletableFutureWrapper<Map<K, V>>(f);
        }
        if (this.hasNoLoader()) {
            return new CompletableFutureWrapper<Map<K, V>>(result);
        }
        if (!missedKeys.isEmpty()) {
            final CompletionStage<Map<K, V>> f2 = this.loadAllMapAsync(missedKeys.spliterator(), false, 1, Thread.currentThread().getId());
            final CompletionStage<Map<K, V>> ff = f2.thenApply(map -> {
                result.putAll(map);
                return result;
            });
            return new CompletableFutureWrapper<Map<K, V>>(ff);
        }
        return new CompletableFutureWrapper<Map<K, V>>(result);
    }
    
    private void cacheMap(final Map<?, ?> map) {
        for (final Map.Entry<?, ?> entry : map.entrySet()) {
            final CacheKey cacheKey = this.localCacheView.toCacheKey(entry.getKey());
            this.cachePut(cacheKey, entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    protected RFuture<Void> putAllOperationAsync(final Map<? extends K, ? extends V> map) {
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            for (final Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                final ByteBuf keyEncoded = this.encodeMapKey(entry.getKey());
                final CacheKey cacheKey = this.localCacheView.toCacheKey(keyEncoded);
                this.cachePut(cacheKey, entry.getKey(), entry.getValue());
                this.broadcastLocalCacheStore(entry.getValue(), keyEncoded, cacheKey);
            }
            return new CompletableFutureWrapper<Void>((Void)null);
        }
        final List<Object> params = new ArrayList<Object>(map.size() * 3);
        params.add(this.publishCommand);
        params.add(this.invalidateEntryOnChange);
        params.add(map.size() * 2);
        final byte[][] hashes = new byte[map.size()][];
        int i = 0;
        for (final Map.Entry<? extends K, ? extends V> t : map.entrySet()) {
            final ByteBuf mapKey = this.encodeMapKey(t.getKey());
            final ByteBuf mapValue = this.encodeMapValue(t.getValue());
            params.add(mapKey);
            params.add(mapValue);
            final CacheKey cacheKey2 = this.localCacheView.toCacheKey(mapKey);
            hashes[i] = cacheKey2.getKeyHash();
            ++i;
        }
        ByteBuf msgEncoded = null;
        if (this.syncStrategy == LocalCachedMapOptions.SyncStrategy.UPDATE) {
            final List<LocalCachedMapUpdate.Entry> entries = new ArrayList<LocalCachedMapUpdate.Entry>();
            for (int j = 3; j < params.size(); j += 2) {
                final ByteBuf key = params.get(j);
                final ByteBuf value = params.get(j + 1);
                entries.add(new LocalCachedMapUpdate.Entry(key, value));
            }
            msgEncoded = this.encode(new LocalCachedMapUpdate(this.instanceId, entries));
        }
        else if (this.syncStrategy == LocalCachedMapOptions.SyncStrategy.INVALIDATE) {
            msgEncoded = this.encode(new LocalCachedMapInvalidate(this.instanceId, hashes));
        }
        if (this.invalidateEntryOnChange == 2) {
            final long time = System.currentTimeMillis();
            for (final byte[] hash : hashes) {
                final byte[] entryId = this.generateLogEntryId(hash);
                params.add(time);
                params.add(entryId);
            }
        }
        if (msgEncoded != null) {
            params.add(msgEncoded);
        }
        final RFuture<Void> future = this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local publishCommand = table.remove(ARGV, 1); for i=3, tonumber(ARGV[2]) + 2, 5000 do redis.call('hmset', KEYS[1], unpack(ARGV, i, math.min(i+4999, tonumber(ARGV[2]) + 2))); end; if ARGV[1] == '1' then redis.call(publishCommand, KEYS[2], ARGV[#ARGV]); end;if ARGV[1] == '2' then for i=tonumber(ARGV[2]) + 2 + 1, #ARGV - 1, 5000 do redis.call('zadd', KEYS[3], unpack(ARGV, i, math.min(i+4999, #ARGV - 1))); end; redis.call(publishCommand, KEYS[2], ARGV[#ARGV]); end;", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), params.toArray());
        final CompletionStage<Void> f = future.thenApply(res -> {
            this.cacheMap(map);
            return null;
        });
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    protected RFuture<V> addAndGetOperationAsync(final K key, final Number value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(keyState);
        final ByteBuf msg = this.encode(new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() }));
        final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
        final RFuture<V> future = this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, new RedisCommand<Object>("EVAL", new NumberConvertor(value.getClass())), "local result = redis.call('HINCRBYFLOAT', KEYS[1], ARGV[1], ARGV[2]); if ARGV[3] == '1' then redis.call(ARGV[7], KEYS[2], ARGV[4]); end;if ARGV[3] == '2' then redis.call('zadd', KEYS[3], ARGV[5], ARGV[6]);redis.call(ARGV[7], KEYS[2], ARGV[4]); end;return result; ", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), keyState, new BigDecimal(value.toString()).toPlainString(), this.invalidateEntryOnChange, msg, System.currentTimeMillis(), entryId, this.publishCommand);
        final CompletionStage<V> f = future.thenApply(res -> {
            if (res != null) {
                final CacheKey cKey = this.localCacheView.toCacheKey(key);
                this.cachePut(cKey, key, res);
            }
            return res;
        });
        return new CompletableFutureWrapper<V>(f);
    }
    
    @Override
    protected RFuture<Boolean> fastPutIfAbsentOperationAsync(final K key, final V value) {
        final ByteBuf encodedKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(encodedKey);
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final ByteBuf encodedValue = this.encodeMapValue(value);
            final ByteBuf msg = this.createSyncMessage(encodedKey, encodedValue, cacheKey);
            final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
            final RFuture<Boolean> future = this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[1]); if value ~= false then return 0; end; redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); if ARGV[4] == '1' then redis.call(ARGV[7], KEYS[2], ARGV[3]); end;if ARGV[4] == '2' then redis.call('zadd', KEYS[3], ARGV[5], ARGV[6]);redis.call(ARGV[7], KEYS[2], ARGV[3]); end;return 1; ", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), encodedKey, encodedValue, msg, this.invalidateEntryOnChange, System.currentTimeMillis(), entryId, this.publishCommand);
            final CompletionStage<Boolean> f = future.thenApply(res -> {
                if (res) {
                    this.cachePut(cacheKey, key, value);
                }
                return res;
            });
            return new CompletableFutureWrapper<Boolean>(f);
        }
        final CacheValue prevValue = this.cachePutIfAbsent(cacheKey, key, value);
        if (prevValue == null) {
            this.broadcastLocalCacheStore(value, encodedKey, cacheKey);
            return new CompletableFutureWrapper<Boolean>(true);
        }
        encodedKey.release();
        return new CompletableFutureWrapper<Boolean>(false);
    }
    
    @Override
    protected RFuture<Boolean> fastPutIfExistsOperationAsync(final K key, final V value) {
        final ByteBuf encodedKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(encodedKey);
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final ByteBuf encodedValue = this.encodeMapValue(value);
            final ByteBuf msg = this.createSyncMessage(encodedKey, encodedValue, cacheKey);
            final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
            final RFuture<Boolean> future = this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[1]); if value == false then return 0; end; redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); if ARGV[4] == '1' then redis.call(ARGV[7], KEYS[2], ARGV[3]); end;if ARGV[4] == '2' then redis.call('zadd', KEYS[3], ARGV[5], ARGV[6]);redis.call(ARGV[7], KEYS[2], ARGV[3]); end;return 1; ", Arrays.asList(this.getRawName(), this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), encodedKey, encodedValue, msg, this.invalidateEntryOnChange, System.currentTimeMillis(), entryId, this.publishCommand);
            final CompletionStage<Boolean> f = future.thenApply(res -> {
                if (res) {
                    this.cachePut(cacheKey, key, value);
                }
                return res;
            });
            return new CompletableFutureWrapper<Boolean>(f);
        }
        final CacheValue prevValue = this.cachePutIfExists(cacheKey, key, value);
        if (prevValue != null) {
            this.broadcastLocalCacheStore(value, encodedKey, cacheKey);
            return new CompletableFutureWrapper<Boolean>(true);
        }
        encodedKey.release();
        return new CompletableFutureWrapper<Boolean>(false);
    }
    
    @Override
    public RFuture<Collection<V>> readAllValuesAsync() {
        final List<V> result = new ArrayList<V>();
        final List<Object> mapKeys = new ArrayList<Object>();
        for (final CacheValue value : this.cache.values()) {
            if (value == null) {
                continue;
            }
            mapKeys.add(this.encodeMapKey(value.getKey(), mapKeys));
            result.add((V)value.getValue());
        }
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return new CompletableFutureWrapper<Collection<V>>(result);
        }
        final RFuture<Collection<V>> future = this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedissonLocalCachedMap.ALL_VALUES, "local entries = redis.call('hgetall', KEYS[1]); local result = {};for j, v in ipairs(entries) do if j % 2 ~= 0 then local founded = false;for i = 1, #ARGV, 1 do if ARGV[i] == entries[j] then founded = true;end;end; if founded == false then table.insert(result, entries[j+1]);end;end; end; return result; ", Arrays.asList(this.getRawName()), mapKeys.toArray());
        final CompletionStage<Collection<V>> f = future.thenApply(res -> {
            result.addAll(res);
            return result;
        });
        return new CompletableFutureWrapper<Collection<V>>(f);
    }
    
    @Override
    public RFuture<Map<K, V>> readAllMapAsync() {
        final Map<K, V> result = new HashMap<K, V>();
        final List<Object> mapKeys = new ArrayList<Object>();
        for (final CacheValue value : this.cache.values()) {
            if (value == null) {
                continue;
            }
            mapKeys.add(this.encodeMapKey(value.getKey(), mapKeys));
            result.put((K)value.getKey(), (V)value.getValue());
        }
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return new CompletableFutureWrapper<Map<K, V>>(result);
        }
        final RFuture<Map<K, V>> future = this.readAll(RedissonLocalCachedMap.ALL_MAP, mapKeys, result);
        final CompletionStage<Map<K, V>> f = future.thenApply(res -> {
            res.entrySet().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Map.Entry<K, V> entry = iterator2.next();
                final CacheKey cacheKey = this.localCacheView.toCacheKey(entry.getKey());
                this.cachePut(cacheKey, entry.getKey(), entry.getValue());
            }
            result.putAll(res);
            return result;
        });
        return new CompletableFutureWrapper<Map<K, V>>(f);
    }
    
    @Override
    public void preloadCache() {
        for (final Map.Entry<K, V> entry : super.entrySet()) {
            final CacheKey cacheKey = this.localCacheView.toCacheKey(entry.getKey());
            this.cachePut(cacheKey, entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public void preloadCache(final int count) {
        for (final Map.Entry<K, V> entry : super.entrySet(count)) {
            final CacheKey cacheKey = this.localCacheView.toCacheKey(entry.getKey());
            this.cachePut(cacheKey, entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public void clearLocalCache() {
        this.get(this.clearLocalCacheAsync());
    }
    
    @Override
    public RFuture<Void> clearLocalCacheAsync() {
        return this.listener.clearLocalCacheAsync();
    }
    
    @Override
    public RFuture<Set<Map.Entry<K, V>>> readAllEntrySetAsync() {
        final Set<Map.Entry<K, V>> result = new HashSet<Map.Entry<K, V>>();
        final List<Object> mapKeys = new ArrayList<Object>();
        for (final CacheValue value : this.cache.values()) {
            if (value == null) {
                continue;
            }
            mapKeys.add(this.encodeMapKey(value.getKey(), mapKeys));
            result.add(new AbstractMap.SimpleEntry<K, V>((K)value.getKey(), (V)value.getValue()));
        }
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return new CompletableFutureWrapper<Set<Map.Entry<K, V>>>(result);
        }
        final RFuture<Set<Map.Entry<K, V>>> future = this.readAll(RedissonLocalCachedMap.ALL_ENTRIES, mapKeys, result);
        final CompletionStage<Set<Map.Entry<K, V>>> f = future.thenApply(res -> {
            res.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Map.Entry<K, V> entry = iterator2.next();
                final CacheKey cacheKey = this.localCacheView.toCacheKey(entry.getKey());
                this.cachePut(cacheKey, entry.getKey(), entry.getValue());
            }
            result.addAll(res);
            return result;
        });
        return new CompletableFutureWrapper<Set<Map.Entry<K, V>>>(f);
    }
    
    private <R> RFuture<R> readAll(final RedisCommand<?> evalCommandType, final List<Object> mapKeys, final R result) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, evalCommandType, "local entries = redis.call('hgetall', KEYS[1]); local result = {};for j, v in ipairs(entries) do if j % 2 ~= 0 then local founded = false;for i = 1, #ARGV, 1 do if ARGV[i] == entries[j] then founded = true;end;end; if founded == false then table.insert(result, entries[j]);table.insert(result, entries[j+1]);end;end; end; return result; ", Arrays.asList(this.getRawName()), mapKeys.toArray());
    }
    
    @Override
    public RFuture<Boolean> fastReplaceAsync(final K key, final V value) {
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final RFuture<Boolean> future = super.fastReplaceAsync(key, value);
            final CompletionStage<Boolean> f = future.thenApply(res -> {
                if (res) {
                    final CacheKey cacheKey2 = this.localCacheView.toCacheKey(key);
                    this.cachePut(cacheKey2, key, value);
                }
                return res;
            });
            return new CompletableFutureWrapper<Boolean>(f);
        }
        final ByteBuf mapKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(mapKey);
        final CacheValue prevValue = this.cacheReplace(cacheKey, key, value);
        if (prevValue != null) {
            this.broadcastLocalCacheStore(value, mapKey, cacheKey);
            return new CompletableFutureWrapper<Boolean>(true);
        }
        mapKey.release();
        return new CompletableFutureWrapper<Boolean>(false);
    }
    
    @Override
    protected RFuture<Boolean> fastReplaceOperationAsync(final K key, final V value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final ByteBuf valueState = this.encodeMapValue(value);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(keyState);
        final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
        final ByteBuf msg = this.createSyncMessage(keyState, valueState, cacheKey);
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "if redis.call('hexists', KEYS[1], ARGV[1]) == 1 then redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); if ARGV[3] == '1' then redis.call(ARGV[7], KEYS[2], ARGV[4]); end;if ARGV[3] == '2' then redis.call('zadd', KEYS[3], ARGV[5], ARGV[6]);redis.call(ARGV[7], KEYS[2], ARGV[4]); end;return 1; else return 0; end", Arrays.asList(name, this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), keyState, valueState, this.invalidateEntryOnChange, msg, System.currentTimeMillis(), entryId, this.publishCommand);
    }
    
    @Override
    protected RFuture<V> replaceOperationAsync(final K key, final V value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final ByteBuf valueState = this.encodeMapValue(value);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(keyState);
        final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
        final ByteBuf msg = this.createSyncMessage(keyState, valueState, cacheKey);
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "if redis.call('hexists', KEYS[1], ARGV[1]) == 1 then local v = redis.call('hget', KEYS[1], ARGV[1]); redis.call('hset', KEYS[1], ARGV[1], ARGV[2]); if ARGV[3] == '1' then redis.call(ARGV[7], KEYS[2], ARGV[4]); end;if ARGV[3] == '2' then redis.call('zadd', KEYS[3], ARGV[5], ARGV[6]);redis.call(ARGV[7], KEYS[2], ARGV[4]); end;return v; else return nil; end", Arrays.asList(name, this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), keyState, valueState, this.invalidateEntryOnChange, msg, System.currentTimeMillis(), entryId, this.publishCommand);
    }
    
    @Override
    public RFuture<V> replaceAsync(final K key, final V value) {
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final RFuture<V> future = super.replaceAsync(key, value);
            final CompletionStage<V> f = future.thenApply(res -> {
                if (res != null) {
                    final CacheKey cacheKey2 = this.localCacheView.toCacheKey(key);
                    this.cachePut(cacheKey2, key, value);
                }
                return res;
            });
            return new CompletableFutureWrapper<V>(f);
        }
        final ByteBuf mapKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(mapKey);
        final CacheValue prevValue = this.cacheReplace(cacheKey, key, value);
        if (prevValue != null) {
            this.broadcastLocalCacheStore(value, mapKey, cacheKey);
            return new CompletableFutureWrapper<V>((V)prevValue.getValue());
        }
        mapKey.release();
        return new CompletableFutureWrapper<V>((V)null);
    }
    
    @Override
    protected RFuture<Boolean> replaceOperationAsync(final K key, final V oldValue, final V newValue) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final ByteBuf oldValueState = this.encodeMapValue(oldValue);
        final ByteBuf newValueState = this.encodeMapValue(newValue);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(keyState);
        final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
        final ByteBuf msg = this.createSyncMessage(keyState, newValueState, cacheKey);
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('hget', KEYS[1], ARGV[1]) == ARGV[2] then redis.call('hset', KEYS[1], ARGV[1], ARGV[3]); if ARGV[4] == '1' then redis.call(ARGV[8], KEYS[2], ARGV[5]); end;if ARGV[4] == '2' then redis.call('zadd', KEYS[3], ARGV[6], ARGV[7]);redis.call(ARGV[8], KEYS[2], ARGV[5]); end;return 1; else return 0; end", Arrays.asList(name, this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), keyState, oldValueState, newValueState, this.invalidateEntryOnChange, msg, System.currentTimeMillis(), entryId, this.publishCommand);
    }
    
    @Override
    public RFuture<Boolean> replaceAsync(final K key, final V oldValue, final V newValue) {
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final RFuture<Boolean> future = super.replaceAsync(key, oldValue, newValue);
            final CompletionStage<Boolean> f = future.thenApply(res -> {
                if (res) {
                    final CacheKey cacheKey2 = this.localCacheView.toCacheKey(key);
                    this.cachePut(cacheKey2, key, newValue);
                }
                return res;
            });
            return new CompletableFutureWrapper<Boolean>(f);
        }
        final ByteBuf mapKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(mapKey);
        if (this.cacheReplace(cacheKey, key, oldValue, newValue)) {
            this.broadcastLocalCacheStore(newValue, mapKey, cacheKey);
            return new CompletableFutureWrapper<Boolean>(true);
        }
        mapKey.release();
        return new CompletableFutureWrapper<Boolean>(false);
    }
    
    @Override
    protected RFuture<Boolean> removeOperationAsync(final Object key, final Object value) {
        final ByteBuf keyState = this.encodeMapKey(key);
        final ByteBuf valueState = this.encodeMapValue(value);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(keyState);
        final byte[] entryId = this.generateLogEntryId(cacheKey.getKeyHash());
        final ByteBuf msg = this.encode(new LocalCachedMapInvalidate(this.instanceId, new byte[][] { cacheKey.getKeyHash() }));
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('hget', KEYS[1], ARGV[1]) == ARGV[2] then if ARGV[3] == '1' then redis.call(ARGV[7], KEYS[2], ARGV[4]); end;if ARGV[3] == '2' then redis.call('zadd', KEYS[3], ARGV[5], ARGV[6]);redis.call(ARGV[7], KEYS[2], ARGV[4]); end;return redis.call('hdel', KEYS[1], ARGV[1]) else return 0 end", Arrays.asList(name, this.listener.getInvalidationTopicName(), this.listener.getUpdatesLogName()), keyState, valueState, this.invalidateEntryOnChange, msg, System.currentTimeMillis(), entryId, this.publishCommand);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object key, final Object value) {
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final RFuture<Boolean> future = super.removeAsync(key, value);
            final CompletionStage<Boolean> f = future.thenApply(res -> {
                if (res) {
                    final CacheKey cacheKey2 = this.localCacheView.toCacheKey(key);
                    this.cacheRemove(cacheKey2);
                }
                return res;
            });
            return new CompletableFutureWrapper<Boolean>(f);
        }
        final ByteBuf mapKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(mapKey);
        if (this.cacheRemove(cacheKey, key, value)) {
            this.broadcastLocalCacheStore(value, mapKey, cacheKey);
            return new CompletableFutureWrapper<Boolean>(true);
        }
        mapKey.release();
        return new CompletableFutureWrapper<Boolean>(false);
    }
    
    @Override
    public RFuture<V> putIfExistsAsync(final K key, final V value) {
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final RFuture<V> future = super.putIfExistsAsync(key, value);
            final CompletionStage<V> f = future.thenApply(res -> {
                if (res != null) {
                    final CacheKey cacheKey2 = this.localCacheView.toCacheKey(key);
                    this.cachePut(cacheKey2, key, value);
                }
                return res;
            });
            return new CompletableFutureWrapper<V>(f);
        }
        final ByteBuf mapKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(mapKey);
        final CacheValue prevValue = this.cachePutIfExists(cacheKey, key, value);
        if (prevValue != null) {
            this.broadcastLocalCacheStore(value, mapKey, cacheKey);
            return new CompletableFutureWrapper<V>((V)prevValue.getValue());
        }
        mapKey.release();
        return new CompletableFutureWrapper<V>((V)null);
    }
    
    @Override
    public RFuture<V> putIfAbsentAsync(final K key, final V value) {
        if (this.storeMode != LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            final RFuture<V> future = super.putIfAbsentAsync(key, value);
            final CompletionStage<V> f = future.thenApply(res -> {
                if (res == null) {
                    final CacheKey cacheKey2 = this.localCacheView.toCacheKey(key);
                    this.cachePut(cacheKey2, key, value);
                }
                return res;
            });
            return new CompletableFutureWrapper<V>(f);
        }
        final ByteBuf mapKey = this.encodeMapKey(key);
        final CacheKey cacheKey = this.localCacheView.toCacheKey(mapKey);
        final CacheValue prevValue = this.cachePutIfAbsent(cacheKey, key, value);
        if (prevValue == null) {
            this.broadcastLocalCacheStore(value, mapKey, cacheKey);
            return new CompletableFutureWrapper<V>((V)null);
        }
        mapKey.release();
        return new CompletableFutureWrapper<V>((V)prevValue.getValue());
    }
    
    @Override
    public ByteBuf encode(final Object value) {
        try {
            return LocalCachedMessageCodec.INSTANCE.getValueEncoder().encode(value);
        }
        catch (final IOException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    @Override
    public Set<K> cachedKeySet() {
        return this.localCacheView.cachedKeySet();
    }
    
    @Override
    public Collection<V> cachedValues() {
        return this.localCacheView.cachedValues();
    }
    
    @Override
    public Set<Map.Entry<K, V>> cachedEntrySet() {
        return this.localCacheView.cachedEntrySet();
    }
    
    @Override
    public Map<K, V> getCachedMap() {
        return this.localCacheView.getCachedMap();
    }
    
    @Override
    public Set<K> keySet(final String pattern, final int count) {
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return this.cachedKeySet();
        }
        return super.keySet(pattern, count);
    }
    
    @Override
    public Collection<V> values(final String keyPattern, final int count) {
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return this.cachedValues();
        }
        return super.values(keyPattern, count);
    }
    
    @Override
    public Set<Map.Entry<K, V>> entrySet(final String keyPattern, final int count) {
        if (this.storeMode == LocalCachedMapOptions.StoreMode.LOCALCACHE) {
            return this.cachedEntrySet();
        }
        return super.entrySet(keyPattern, count);
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof LocalCacheInvalidateListener) {
            return this.listener.addListener((LocalCacheInvalidateListener<Object, Object>)listener);
        }
        if (listener instanceof LocalCacheUpdateListener) {
            return this.listener.addListener((LocalCacheUpdateListener<Object, Object>)listener);
        }
        return super.addListener(listener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof LocalCacheInvalidateListener) {
            final int r = this.listener.addListener((LocalCacheInvalidateListener<Object, Object>)listener);
            return new CompletableFutureWrapper<Integer>(r);
        }
        if (listener instanceof LocalCacheUpdateListener) {
            final int r = this.listener.addListener((LocalCacheUpdateListener<Object, Object>)listener);
            return new CompletableFutureWrapper<Integer>(r);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.listener.removeListener(listenerId);
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        this.listener.removeListener(listenerId);
        return super.removeListenerAsync(listenerId);
    }
    
    static {
        ALL_VALUES = new RedisCommand<Set<Object>>("EVAL", (MultiDecoder<Set<Object>>)new MapValueDecoder((MultiDecoder<Object>)new ObjectSetReplayDecoder()));
        ALL_ENTRIES = new RedisCommand<Set<Map.Entry<Object, Object>>>("EVAL", new ObjectMapEntryReplayDecoder());
        ALL_MAP = new RedisCommand<Map<Object, Object>>("EVAL", new ObjectMapReplayDecoder<Object, Object>());
    }
}
