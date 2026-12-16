// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryExpiredListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryUpdatedListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryCreatedListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEvent;
import ru.elementcraft.commons.__libraries__.javax.cache.event.EventType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryRemovedListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEventFilter;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryListener;
import ru.elementcraft.commons.__libraries__.org.redisson.rx.RxProxyBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.CacheRx;
import ru.elementcraft.commons.__libraries__.org.redisson.reactive.ReactiveProxyBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.CacheReactive;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheManager;
import ru.elementcraft.commons.__libraries__.javax.cache.processor.EntryProcessorResult;
import ru.elementcraft.commons.__libraries__.javax.cache.processor.EntryProcessorException;
import ru.elementcraft.commons.__libraries__.javax.cache.processor.MutableEntry;
import ru.elementcraft.commons.__libraries__.javax.cache.processor.EntryProcessor;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Configuration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonBaseMapIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.HashSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheWriterException;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CompletionListener;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapValueDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.MapGetAllDecoder;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoaderException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheException;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Factory;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.BaseEventCodec;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheWriter;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.Redisson;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CacheEntryListenerConfiguration;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.org.redisson.jcache.configuration.JCacheConfiguration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.CacheAsync;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;

public class JCache<K, V> extends RedissonObject implements Cache<K, V>, CacheAsync<K, V>
{
    final boolean atomicExecution;
    final JCacheManager cacheManager;
    final JCacheConfiguration<K, V> config;
    final ConcurrentMap<CacheEntryListenerConfiguration<K, V>, Map<Integer, String>> listeners;
    final Redisson redisson;
    private CacheLoader<K, V> cacheLoader;
    private CacheWriter<K, V> cacheWriter;
    private AtomicBoolean closed;
    private boolean hasOwnRedisson;
    BaseEventCodec.OSType osType;
    
    JCache(final JCacheManager cacheManager, final Redisson redisson, final String name, final JCacheConfiguration<K, V> config, final boolean hasOwnRedisson) {
        super(redisson.getConfig().getCodec(), redisson.getCommandExecutor(), name);
        this.atomicExecution = (System.getProperty("org.jsr107.tck.management.agentId") == null);
        this.listeners = new ConcurrentHashMap<CacheEntryListenerConfiguration<K, V>, Map<Integer, String>>();
        this.closed = new AtomicBoolean();
        this.hasOwnRedisson = hasOwnRedisson;
        this.redisson = redisson;
        final Factory<CacheLoader<K, V>> cacheLoaderFactory = config.getCacheLoaderFactory();
        if (cacheLoaderFactory != null) {
            this.cacheLoader = cacheLoaderFactory.create();
        }
        final Factory<CacheWriter<? super K, ? super V>> cacheWriterFactory = config.getCacheWriterFactory();
        if (config.getCacheWriterFactory() != null) {
            this.cacheWriter = (CacheWriter)cacheWriterFactory.create();
        }
        this.cacheManager = cacheManager;
        this.config = config;
        redisson.getEvictionScheduler().scheduleJCache(this.getRawName(), this.getTimeoutSetName(), this.getExpiredChannelName());
        for (final CacheEntryListenerConfiguration<K, V> listenerConfig : config.getCacheEntryListenerConfigurations()) {
            this.registerCacheEntryListener(listenerConfig, false);
        }
    }
    
    void checkNotClosed() {
        if (this.closed.get()) {
            throw new IllegalStateException();
        }
    }
    
    String getTimeoutSetName() {
        return "jcache_timeout_set:{" + this.getRawName() + "}";
    }
    
    String getTimeoutSetName(final String name) {
        return RedissonObject.prefixName("jcache_timeout_set", name);
    }
    
    String getSyncName(final Object syncId) {
        return "jcache_sync:" + syncId + ":{" + this.getRawName() + "}";
    }
    
    String getCreatedSyncChannelName() {
        return "jcache_created_sync_channel:{" + this.getRawName() + "}";
    }
    
    String getCreatedSyncChannelName(final String name) {
        return RedissonObject.prefixName("jcache_created_sync_channel", name);
    }
    
    String getUpdatedSyncChannelName() {
        return "jcache_updated_sync_channel:{" + this.getRawName() + "}";
    }
    
    String getUpdatedSyncChannelName(final String name) {
        return RedissonObject.prefixName("jcache_updated_sync_channel", name);
    }
    
    String getRemovedSyncChannelName() {
        return "jcache_removed_sync_channel:{" + this.getRawName() + "}";
    }
    
    String getRemovedSyncChannelName(final String name) {
        return RedissonObject.prefixName("jcache_removed_sync_channel", name);
    }
    
    String getCreatedChannelName() {
        return "jcache_created_channel:{" + this.getRawName() + "}";
    }
    
    String getCreatedChannelName(final String name) {
        return RedissonObject.prefixName("jcache_created_channel", name);
    }
    
    String getUpdatedChannelName() {
        return "jcache_updated_channel:{" + this.getRawName() + "}";
    }
    
    String getUpdatedChannelName(final String name) {
        return RedissonObject.prefixName("jcache_updated_channel", name);
    }
    
    String getExpiredChannelName() {
        return "jcache_expired_channel:{" + this.getRawName() + "}";
    }
    
    String getRemovedChannelName(final String name) {
        return RedissonObject.prefixName("jcache_removed_channel", name);
    }
    
    String getRemovedChannelName() {
        return "jcache_removed_channel:{" + this.getRawName() + "}";
    }
    
    String getOldValueListenerCounter() {
        return "jcache_old_value_listeners:{" + this.getRawName() + "}";
    }
    
    String getOldValueListenerCounter(final String name) {
        return RedissonObject.prefixName("jcache_old_value_listeners", name);
    }
    
    long currentNanoTime() {
        if (this.config.isStatisticsEnabled()) {
            return System.nanoTime();
        }
        return 0L;
    }
    
    void checkKey(final Object key) {
        if (key == null) {
            throw new NullPointerException();
        }
    }
    
     <V> CompletionStage<V> handleException(final CompletionStage<V> f) {
        return f.handle((r, e) -> {
            if (e != null) {
                if (e instanceof CompletionException) {
                    e = e.getCause();
                }
                if (e instanceof CacheException) {
                    throw new CompletionException(e);
                }
                else {
                    new CompletionException(new CacheException(e));
                    throw;
                }
            }
            else {
                return r;
            }
        });
    }
    
     <V> V sync(final RFuture<V> result) {
        try {
            return result.toCompletableFuture().join();
        }
        catch (final Exception e) {
            if (e.getCause() != null) {
                throw (RuntimeException)e.getCause();
            }
            throw e;
        }
    }
    
    @Override
    public V get(final K key) {
        final RLock lock = this.getLockedLock(key);
        try {
            final RFuture<V> result = this.getAsync(key);
            return this.sync(result);
        }
        finally {
            lock.unlock();
        }
    }
    
    @Override
    public RFuture<V> getAsync(final K key) {
        this.checkNotClosed();
        this.checkKey(key);
        final long startTime = this.currentNanoTime();
        RFuture<V> future;
        V value = null;
        if (this.atomicExecution) {
            future = this.getValue(key);
        }
        else {
            value = this.getValueLocked(key);
            future = new CompletableFutureWrapper<V>(value);
        }
        final CompletableFuture<V> result = new CompletableFuture<V>();
        future.whenComplete((value, e) -> {
            if (e != null) {
                result.completeExceptionally(new CacheException(e));
                return;
            }
            else {
                if (value == null) {
                    this.cacheManager.getStatBean(this).addMisses(1L);
                    if (this.config.isReadThrough()) {
                        this.redisson.getServiceManager().getExecutor().execute(() -> {
                            try {
                                final V val = this.loadValue(key);
                                result.complete(val);
                            }
                            catch (final CacheException ex) {
                                result.completeExceptionally(ex);
                            }
                            catch (final Exception ex2) {
                                result.completeExceptionally(new CacheException(ex2));
                            }
                        });
                        return;
                    }
                }
                else {
                    this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                    this.cacheManager.getStatBean(this).addHits(1L);
                }
                result.complete(value);
                return;
            }
        });
        return new CompletableFutureWrapper<V>(result);
    }
    
    V getValueLocked(final K key) {
        final V value = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[3]); if value == false then return nil; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[2]) then return nil; end; return value; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName()), 0, System.currentTimeMillis(), this.encodeMapKey(key));
        if (value == null) {
            return value;
        }
        final Long accessTimeout = this.getAccessTimeout();
        if (accessTimeout == -1L) {
            return value;
        }
        final List<Object> result = new ArrayList<Object>(3);
        result.add(value);
        final double syncId = ThreadLocalRandom.current().nextDouble();
        final Long syncs = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LONG, "if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local value = redis.call('hget', KEYS[1], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value), ARGV[4]); local syncs = redis.call('publish', KEYS[4], syncMsg); return syncs;elseif ARGV[1] ~= '-1' then redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); return 0;end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName(), this.getRemovedSyncChannelName()), accessTimeout, System.currentTimeMillis(), this.encodeMapKey(key), syncId);
        result.add(syncs);
        result.add(syncId);
        this.waitSync(result);
        return value;
    }
    
    RFuture<V> getValue(final K key) {
        final Long accessTimeout = this.getAccessTimeout();
        if (accessTimeout == -1L) {
            final String name = this.getRawName(key);
            return this.commandExecutor.evalReadAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[3]); if value == false then return nil; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[2]) then return nil; end; return value; ", Arrays.asList(name, this.getTimeoutSetName(name)), accessTimeout, System.currentTimeMillis(), this.encodeMapKey(key));
        }
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[3]); if value == false then return nil; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[2]) then return nil; end; if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); elseif ARGV[1] ~= '-1' then redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); end; return value; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name)), accessTimeout, System.currentTimeMillis(), this.encodeMapKey(key));
    }
    
    Long getAccessTimeout(final long baseTime) {
        if (this.config.getExpiryPolicy().getExpiryForAccess() == null) {
            return -1L;
        }
        Long accessTimeout = this.config.getExpiryPolicy().getExpiryForAccess().getAdjustedTime(baseTime);
        if (this.config.getExpiryPolicy().getExpiryForAccess().isZero()) {
            accessTimeout = 0L;
        }
        else if (accessTimeout == Long.MAX_VALUE) {
            accessTimeout = -1L;
        }
        return accessTimeout;
    }
    
    Long getAccessTimeout() {
        return this.getAccessTimeout(System.currentTimeMillis());
    }
    
    Map<K, V> loadValues(final Iterable<? extends K> keys) {
        Map<K, V> loaded;
        try {
            loaded = this.cacheLoader.loadAll(keys);
        }
        catch (final Exception ex) {
            throw new CacheLoaderException(ex);
        }
        if (loaded != null) {
            loaded = loaded.entrySet().stream().filter(e -> e.getValue() != null).collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue()));
            final long startTime = this.currentNanoTime();
            this.putAllValues((Map<? extends K, ? extends V>)loaded);
            this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
        }
        return loaded;
    }
    
    V loadValue(final K key) {
        V value = null;
        try {
            value = this.cacheLoader.load(key);
        }
        catch (final Exception ex) {
            throw new CacheLoaderException(ex);
        }
        if (value != null) {
            final long startTime = this.currentNanoTime();
            if (this.atomicExecution) {
                this.putValue(key, value);
            }
            else {
                this.putValueLocked(key, value);
            }
            this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
        }
        return value;
    }
    
     <T, R> R write(final String key, final RedisCommand<T> command, final Object... params) {
        final RFuture<R> future = this.commandExecutor.writeAsync(key, command, params);
        try {
            return this.get(future);
        }
        catch (final Exception e) {
            throw new CacheException(e);
        }
    }
    
     <T, R> R evalWrite(final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        final RFuture<R> future = this.commandExecutor.evalWriteAsync(key, codec, evalCommandType, script, keys, params);
        try {
            return this.get(future);
        }
        catch (final Exception e) {
            throw new CacheException(e);
        }
    }
    
     <T, R> R evalRead(final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        final RFuture<R> future = this.commandExecutor.evalReadAsync(key, codec, evalCommandType, script, keys, params);
        try {
            return this.get(future);
        }
        catch (final Exception e) {
            throw new CacheException(e);
        }
    }
    
    private boolean putValueLocked(final K key, final Object value) {
        final double syncId = ThreadLocalRandom.current().nextDouble();
        if (this.containsKey(key)) {
            final Long updateTimeout = this.getUpdateTimeout();
            final List<Object> res = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "if ARGV[2] == '0' then redis.call('hdel', KEYS[1], ARGV[4]); redis.call('zrem', KEYS[2], ARGV[4]); local value = redis.call('hget', KEYS[1], ARGV[4]);local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[4], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value), ARGV[6]); local syncs = redis.call('publish', KEYS[7], syncMsg); return {0, syncs};elseif ARGV[2] ~= '-1' then local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[4]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1, ARGV[6]); else local value = redis.call('hget', KEYS[1], ARGV[4]);redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[4]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value), ARGV[6]); end; redis.call('publish', KEYS[5], msg); local syncs = redis.call('publish', KEYS[8], syncMsg); return {1, syncs};else local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1, ARGV[6]); else local value = redis.call('hget', KEYS[1], ARGV[4]);redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value), ARGV[6]); end; redis.call('publish', KEYS[5], msg); local syncs = redis.call('publish', KEYS[8], syncMsg); return {1, syncs};end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getCreatedChannelName(), this.getRemovedChannelName(), this.getUpdatedChannelName(), this.getCreatedSyncChannelName(), this.getRemovedSyncChannelName(), this.getUpdatedSyncChannelName(), this.getOldValueListenerCounter()), 0, updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), syncId);
            res.add(syncId);
            this.waitSync(res);
            return res.get(0) == 1L;
        }
        final Long creationTimeout = this.getCreationTimeout();
        if (creationTimeout == 0L) {
            return false;
        }
        final List<Object> res = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "if ARGV[1] ~= '-1' then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5]); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], ARGV[6]); local syncs = redis.call('publish', KEYS[6], syncMsg); return {1, syncs};else redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5]); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], ARGV[6]); local syncs = redis.call('publish', KEYS[6], syncMsg); return {1, syncs};end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getCreatedChannelName(), this.getRemovedChannelName(), this.getUpdatedChannelName(), this.getCreatedSyncChannelName(), this.getRemovedSyncChannelName(), this.getUpdatedSyncChannelName()), creationTimeout, 0, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), syncId);
        res.add(syncId);
        this.waitSync(res);
        return res.get(0) == 1L;
    }
    
    RFuture<Long> putAllValues(final Map<? extends K, ? extends V> map) {
        final double syncId = ThreadLocalRandom.current().nextDouble();
        final RFuture<List<Object>> res = this.putAllOperation(this.commandExecutor, syncId, null, this.getRawName(), map);
        final RFuture<Long> result = this.handlePutAllResult(syncId, res);
        return result;
    }
    
    RFuture<Long> handlePutAllResult(final double syncId, final CompletionStage<List<Object>> res) {
        if (this.atomicExecution) {
            final List<Object> r;
            final Long added;
            final RSemaphore semaphore;
            CompletionStage<Long> f = res.thenCompose(r -> {
                final Long added2 = r.get(0);
                final Long syncs2 = r.get(1);
                if (syncs2 > 0L) {
                    final RSemaphore semaphore2 = this.redisson.getSemaphore(this.getSyncName(syncId));
                    return (CompletionStage<Long>)(CompletionStage<Long>)semaphore2.acquireAsync(syncs2.intValue()).thenCompose(obj1 -> semaphore.deleteAsync().thenApply(obj -> added));
                }
                else {
                    return (CompletionStage<Long>)(CompletionStage<Long>)CompletableFuture.completedFuture(added2);
                }
            });
            f = this.handleException(f);
            return new CompletableFutureWrapper<Long>(f);
        }
        final List<Object> r = res.toCompletableFuture().join();
        final Long added = r.get(0);
        final Long syncs = r.get(1);
        if (syncs > 0L) {
            final RSemaphore semaphore = this.redisson.getSemaphore(this.getSyncName(syncId));
            try {
                semaphore.acquire(syncs.intValue());
                semaphore.delete();
            }
            catch (final InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return new CompletableFutureWrapper<Long>(added);
    }
    
    RFuture<List<Object>> putAllOperation(final CommandAsyncExecutor commandExecutor, final double syncId, final MasterSlaveEntry msEntry, final String name, final Map<? extends K, ? extends V> map) {
        final Long creationTimeout = this.getCreationTimeout();
        final Long updateTimeout = this.getUpdateTimeout();
        final List<Object> params = new ArrayList<Object>();
        params.add(creationTimeout);
        params.add(updateTimeout);
        params.add(System.currentTimeMillis());
        params.add(syncId);
        for (final Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            params.add(this.encodeMapKey(entry.getKey()));
            params.add(this.encodeMapValue(entry.getValue()));
        }
        final String script = "local added = 0; local syncs = 0; for i = 5, #ARGV, 2 do local expireDateScore = redis.call('zscore', KEYS[2], ARGV[i]);local exists = redis.call('hexists', KEYS[1], ARGV[i]) == 1;if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[3]) then exists = false;end;if exists then if ARGV[2] == '0' then redis.call('hdel', KEYS[1], ARGV[i]); redis.call('zrem', KEYS[2], ARGV[i]); local value = redis.call('hget', KEYS[1], ARGV[i]);local msg = struct.pack('Lc0Lc0', string.len(ARGV[i]), ARGV[i], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[4], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[i]), ARGV[i], string.len(tostring(value)), tostring(value), ARGV[4]); syncs = syncs + redis.call('publish', KEYS[7], syncMsg); elseif ARGV[2] ~= '-1' then local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[i], ARGV[i+1]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[i]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], -1, ARGV[4]); else local value = redis.call('hget', KEYS[1], ARGV[i]);redis.call('hset', KEYS[1], ARGV[i], ARGV[i+1]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[i]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], string.len(tostring(value)), tostring(value), ARGV[4]); end; redis.call('publish', KEYS[5], msg); syncs = syncs + redis.call('publish', KEYS[8], syncMsg); added = added + 1;else local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[i], ARGV[i+1]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], -1, ARGV[4]); else local value = redis.call('hget', KEYS[1], ARGV[i]);redis.call('hset', KEYS[1], ARGV[i], ARGV[i+1]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], string.len(tostring(value)), tostring(value), ARGV[4]); end; redis.call('publish', KEYS[5], msg); syncs = syncs + redis.call('publish', KEYS[8], syncMsg); added = added + 1;end; else if ARGV[1] == '0' then elseif ARGV[1] ~= '-1' then redis.call('hset', KEYS[1], ARGV[i], ARGV[i+1]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[i]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1]); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], ARGV[4]); syncs = syncs + redis.call('publish', KEYS[6], syncMsg); added = added + 1;else redis.call('hset', KEYS[1], ARGV[i], ARGV[i+1]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1]); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[i]), ARGV[i], string.len(ARGV[i+1]), ARGV[i+1], ARGV[4]); syncs = syncs + redis.call('publish', KEYS[6], syncMsg); added = added + 1;end; end; end; return {added, syncs};";
        if (msEntry == null) {
            return commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_LIST, script, Arrays.asList(name, this.getTimeoutSetName(name), this.getCreatedChannelName(name), this.getRemovedChannelName(name), this.getUpdatedChannelName(name), this.getCreatedSyncChannelName(name), this.getRemovedSyncChannelName(name), this.getUpdatedSyncChannelName(name), this.getOldValueListenerCounter(name)), params.toArray());
        }
        return commandExecutor.evalWriteAsync(msEntry, this.codec, RedisCommands.EVAL_LIST, script, Arrays.asList(name, this.getTimeoutSetName(name), this.getCreatedChannelName(name), this.getRemovedChannelName(name), this.getUpdatedChannelName(name), this.getCreatedSyncChannelName(name), this.getRemovedSyncChannelName(name), this.getUpdatedSyncChannelName(name), this.getOldValueListenerCounter(name)), params.toArray());
    }
    
    RFuture<Boolean> putValue(final K key, final Object value) {
        final double syncId = ThreadLocalRandom.current().nextDouble();
        final Long creationTimeout = this.getCreationTimeout();
        final Long updateTimeout = this.getUpdateTimeout();
        final String name = this.getRawName(key);
        final RFuture<List<Object>> res = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_LIST, "local expireDateScore = redis.call('zscore', KEYS[2], ARGV[4]);local exists = redis.call('hexists', KEYS[1], ARGV[4]) == 1;if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[3]) then exists = false;end;if exists then if ARGV[2] == '0' then redis.call('hdel', KEYS[1], ARGV[4]); redis.call('zrem', KEYS[2], ARGV[4]); local value = redis.call('hget', KEYS[1], ARGV[4]);local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[4], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value), ARGV[6]); local syncs = redis.call('publish', KEYS[7], syncMsg); return {0, syncs};elseif ARGV[2] ~= '-1' then local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[4]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1, ARGV[6]); else local value = redis.call('hget', KEYS[1], ARGV[4]);redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[4]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value), ARGV[6]); end; redis.call('publish', KEYS[5], msg); local syncs = redis.call('publish', KEYS[8], syncMsg); return {1, syncs};else local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1, ARGV[6]); else local value = redis.call('hget', KEYS[1], ARGV[4]);redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value), ARGV[6]); end; redis.call('publish', KEYS[5], msg); local syncs = redis.call('publish', KEYS[8], syncMsg); return {1, syncs};end; else if ARGV[1] == '0' then return {0};elseif ARGV[1] ~= '-1' then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5]); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], ARGV[6]); local syncs = redis.call('publish', KEYS[6], syncMsg); return {1, syncs};else redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5]); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], ARGV[6]); local syncs = redis.call('publish', KEYS[6], syncMsg); return {1, syncs};end; end; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getCreatedChannelName(name), this.getRemovedChannelName(name), this.getUpdatedChannelName(name), this.getCreatedSyncChannelName(name), this.getRemovedSyncChannelName(name), this.getUpdatedSyncChannelName(name), this.getOldValueListenerCounter(name)), creationTimeout, updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), syncId);
        final RFuture<Boolean> result = this.waitSync(syncId, res);
        return result;
    }
    
    RFuture<Boolean> waitSync(final double syncId, final RFuture<List<Object>> res) {
        if (this.atomicExecution) {
            final List<Object> r;
            CompletionStage<Boolean> f = res.thenCompose(r -> {
                r.add(syncId);
                if (r.size() < 2) {
                    return (CompletionStage<Boolean>)(CompletionStage<Boolean>)CompletableFuture.completedFuture(r.get(0) >= 1L);
                }
                else {
                    final Long syncs = r.get(r.size() - 2);
                    if (syncs != null && syncs > 0L) {
                        final RSemaphore semaphore = this.redisson.getSemaphore(this.getSyncName(syncId));
                        return (CompletionStage<Boolean>)(CompletionStage<Boolean>)semaphore.acquireAsync(syncs.intValue()).thenCompose(obj1 -> semaphore.deleteAsync().thenApply(obj -> r.get(0) >= 1L));
                    }
                    else {
                        return (CompletionStage<Boolean>)(CompletionStage<Boolean>)CompletableFuture.completedFuture(r.get(0) >= 1L);
                    }
                }
            });
            f = this.handleException(f);
            return new CompletableFutureWrapper<Boolean>(f);
        }
        final List<Object> r = res.toCompletableFuture().join();
        r.add(syncId);
        this.waitSync(r);
        return new CompletableFutureWrapper<Boolean>(r.get(0) >= 1L);
    }
    
    Long getUpdateTimeout(final long baseTime) {
        if (this.config.getExpiryPolicy().getExpiryForUpdate() == null) {
            return -1L;
        }
        Long updateTimeout = this.config.getExpiryPolicy().getExpiryForUpdate().getAdjustedTime(baseTime);
        if (this.config.getExpiryPolicy().getExpiryForUpdate().isZero()) {
            updateTimeout = 0L;
        }
        else if (updateTimeout == Long.MAX_VALUE) {
            updateTimeout = -1L;
        }
        return updateTimeout;
    }
    
    Long getUpdateTimeout() {
        return this.getUpdateTimeout(System.currentTimeMillis());
    }
    
    Long getCreationTimeout(final long baseTime) {
        if (this.config.getExpiryPolicy().getExpiryForCreation() == null) {
            return -1L;
        }
        Long creationTimeout = this.config.getExpiryPolicy().getExpiryForCreation().getAdjustedTime(baseTime);
        if (this.config.getExpiryPolicy().getExpiryForCreation().isZero()) {
            creationTimeout = 0L;
        }
        else if (creationTimeout == Long.MAX_VALUE) {
            creationTimeout = -1L;
        }
        return creationTimeout;
    }
    
    Long getCreationTimeout() {
        return this.getCreationTimeout(System.currentTimeMillis());
    }
    
    RFuture<Boolean> putIfAbsentValue(final K key, final Object value) {
        final Long creationTimeout = this.getCreationTimeout();
        if (creationTimeout == 0L) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]);local exists = redis.call('hexists', KEYS[1], ARGV[2]) == 1;if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[4]) then exists = false;end;if exists then return 0; else if ARGV[1] ~= '-1' then redis.call('hset', KEYS[1], ARGV[2], ARGV[3]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[2]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call('publish', KEYS[3], msg); return 1;else redis.call('hset', KEYS[1], ARGV[2], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call('publish', KEYS[3], msg); return 1;end; end; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getCreatedChannelName(name)), creationTimeout, this.encodeMapKey(key), this.encodeMapValue(value), System.currentTimeMillis());
    }
    
    private boolean putIfAbsentValueLocked(final K key, final Object value) {
        if (this.containsKey(key)) {
            return false;
        }
        final Long creationTimeout = this.getCreationTimeout();
        return creationTimeout != 0L && this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "if ARGV[1] ~= '-1' then redis.call('hset', KEYS[1], ARGV[2], ARGV[3]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[2]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call('publish', KEYS[3], msg); return 1;else redis.call('hset', KEYS[1], ARGV[2], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(ARGV[3]), ARGV[3]); redis.call('publish', KEYS[3], msg); return 1;end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getCreatedChannelName()), creationTimeout, this.encodeMapKey(key), this.encodeMapValue(value));
    }
    
    private String getLockName(final Object key) {
        final ByteBuf keyState = this.encodeMapKey(key);
        try {
            return "{" + this.getRawName() + "}:" + Hash.hash128toBase64(keyState) + ":key";
        }
        finally {
            keyState.release();
        }
    }
    
    @Override
    public Map<K, V> getAll(final Set<? extends K> keys) {
        this.checkNotClosed();
        if (keys == null) {
            throw new NullPointerException();
        }
        for (final K key : keys) {
            this.checkKey(key);
        }
        if (!this.atomicExecution && !this.config.isReadThrough()) {
            final long startTime = this.currentNanoTime();
            boolean exists = false;
            for (final K key2 : keys) {
                if (this.containsKey(key2)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                return Collections.emptyMap();
            }
        }
        final RFuture<Map<K, V>> result = this.getAllAsync(keys);
        return this.sync(result);
    }
    
    @Override
    public RFuture<Map<K, V>> getAllAsync(final Set<? extends K> keys) {
        this.checkNotClosed();
        final long startTime = this.currentNanoTime();
        final Long accessTimeout = this.getAccessTimeout();
        final List<Object> args = new ArrayList<Object>(keys.size() + 2);
        args.add(accessTimeout);
        args.add(System.currentTimeMillis());
        this.encodeMapKeys(args, keys);
        final RFuture<Map<K, V>> res = this.getAllOperation(this.commandExecutor, this.getRawName(), null, new ArrayList<Object>(keys), accessTimeout, args);
        return this.handleGetAllResult(startTime, res);
    }
    
    RFuture<Map<K, V>> getAllOperation(final CommandAsyncExecutor commandExecutor, final String name, final MasterSlaveEntry entry, final List<Object> keys, final Long accessTimeout, final List<Object> args) {
        String script;
        if (accessTimeout == -1L) {
            script = "local expireHead = redis.call('zrange', KEYS[2], 0, 0, 'withscores');local accessTimeout = ARGV[1]; local currentTime = tonumber(ARGV[2]); local hasExpire = #expireHead == 2 and tonumber(expireHead[2]) <= currentTime; local map = {};for i=3, #ARGV, 5000 do local m = redis.call('hmget', KEYS[1], unpack(ARGV, i, math.min(i+4999, #ARGV))); for k,v in ipairs(m) do table.insert(map, v) end; end; local result = {};for i, value in ipairs(map) do if value ~= false then local key = ARGV[i+2]; if hasExpire then local expireDateScore = redis.call('zscore', KEYS[2], key); if expireDateScore ~= false and tonumber(expireDateScore) <= currentTime then value = false; end; end; end; table.insert(result, value); end; return result;";
        }
        else {
            script = "local expireHead = redis.call('zrange', KEYS[2], 0, 0, 'withscores');local accessTimeout = ARGV[1]; local currentTime = tonumber(ARGV[2]); local hasExpire = #expireHead == 2 and tonumber(expireHead[2]) <= currentTime; local map = {};for i=3, #ARGV, 5000 do local m = redis.call('hmget', KEYS[1], unpack(ARGV, i, math.min(i+4999, #ARGV))); for k,v in ipairs(m) do table.insert(map, v) end; end; local result = {};for i, value in ipairs(map) do if value ~= false then local key = ARGV[i+2]; if hasExpire then local expireDateScore = redis.call('zscore', KEYS[2], key); if expireDateScore ~= false and tonumber(expireDateScore) <= currentTime then value = false; end; end; if accessTimeout == '0' then redis.call('hdel', KEYS[1], key); redis.call('zrem', KEYS[2], key); local msg = struct.pack('Lc0Lc0', string.len(key), key, string.len(value), value); redis.call('publish', KEYS[3], msg); elseif accessTimeout ~= '-1' then redis.call('zadd', KEYS[2], accessTimeout, key); end; end; table.insert(result, value); end; return result;";
        }
        if (entry == null) {
            return commandExecutor.evalReadAsync(name, this.codec, new RedisCommand<Object>("EVAL", new MapValueDecoder<Object>((MultiDecoder<Object>)new MapGetAllDecoder(keys, 0, true))), script, Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name)), args.toArray());
        }
        return commandExecutor.evalReadAsync(entry, this.codec, new RedisCommand<Object>("EVAL", new MapValueDecoder<Object>((MultiDecoder<Object>)new MapGetAllDecoder(keys, 0, true))), script, Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name)), args.toArray());
    }
    
    RFuture<Map<K, V>> handleGetAllResult(final long startTime, final RFuture<Map<K, V>> res) {
        final CompletableFuture<Map<K, V>> result = new CompletableFuture<Map<K, V>>();
        res.whenComplete((r, ex) -> {
            if (ex != null) {
                result.completeExceptionally(new CacheException(ex));
                return;
            }
            else {
                final Map<K, V> notNullEntries = (Map<K, V>)r.entrySet().stream().filter(e -> e.getValue() != null).collect(Collectors.toMap(x -> x.getKey(), x -> x.getValue()));
                this.cacheManager.getStatBean(this).addHits(notNullEntries.size());
                final int nullValues = r.size() - notNullEntries.size();
                if (this.config.isReadThrough() && nullValues > 0) {
                    this.cacheManager.getStatBean(this).addMisses(nullValues);
                    this.commandExecutor.getServiceManager().getExecutor().execute(() -> {
                        try {
                            final Set<K> nullKeys = (Set<K>)r.entrySet().stream().filter(e -> e.getValue() == null).map(e -> e.getKey()).collect(Collectors.toSet());
                            final Map<K, V> loadedMap = this.loadValues((Iterable<? extends K>)nullKeys);
                            notNullEntries.putAll(loadedMap);
                        }
                        catch (final Exception exc) {
                            result.completeExceptionally(exc);
                            return;
                        }
                        this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                        result.complete(notNullEntries);
                    });
                }
                else {
                    this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                    result.complete(notNullEntries);
                }
                return;
            }
        });
        return new CompletableFutureWrapper<Map<K, V>>(result);
    }
    
    @Override
    public boolean containsKey(final K key) {
        final RFuture<Boolean> future = this.containsKeyAsync(key);
        return this.sync(future);
    }
    
    @Override
    public RFuture<Boolean> containsKeyAsync(final K key) {
        this.checkNotClosed();
        this.checkKey(key);
        final String name = this.getRawName(key);
        CompletionStage<Boolean> future = (CompletionStage<Boolean>)this.commandExecutor.evalReadAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "if redis.call('hexists', KEYS[1], ARGV[2]) == 0 then return 0;end;local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[1]) then return 0; end; return 1;", Arrays.asList(name, this.getTimeoutSetName(name)), System.currentTimeMillis(), this.encodeMapKey(key));
        future = this.handleException(future);
        return new CompletableFutureWrapper<Boolean>(future);
    }
    
    @Override
    public void loadAll(final Set<? extends K> keys, final boolean replaceExistingValues, final CompletionListener completionListener) {
        this.checkNotClosed();
        if (keys == null) {
            throw new NullPointerException();
        }
        for (final K key : keys) {
            this.checkKey(key);
        }
        if (this.cacheLoader == null) {
            if (completionListener != null) {
                completionListener.onCompletion();
            }
            return;
        }
        this.commandExecutor.getServiceManager().getExecutor().execute(new Runnable() {
            @Override
            public void run() {
                for (final K key : keys) {
                    try {
                        if (JCache.this.containsKey(key) && !replaceExistingValues) {
                            continue;
                        }
                        final RLock lock = JCache.this.getLockedLock(key);
                        try {
                            if (JCache.this.containsKey(key)) {
                                if (!replaceExistingValues) {
                                    continue;
                                }
                            }
                            V value;
                            try {
                                value = JCache.this.cacheLoader.load(key);
                            }
                            catch (final Exception ex) {
                                throw new CacheLoaderException(ex);
                            }
                            if (value == null) {
                                continue;
                            }
                            if (JCache.this.atomicExecution) {
                                JCache.this.putValue(key, value);
                            }
                            else {
                                JCache.this.putValueLocked(key, value);
                            }
                        }
                        finally {
                            lock.unlock();
                        }
                    }
                    catch (final Exception e) {
                        if (completionListener != null) {
                            completionListener.onException(e);
                        }
                        throw e;
                    }
                }
                if (completionListener != null) {
                    completionListener.onCompletion();
                }
            }
        });
    }
    
    RLock getLockedLock(final K key) {
        if (this.atomicExecution) {
            return ServiceManager.DUMMY_LOCK;
        }
        final String lockName = this.getLockName(key);
        final RLock lock = this.redisson.getLock(lockName);
        try {
            lock.lock();
        }
        catch (final Exception e) {
            throw new CacheException(e);
        }
        return lock;
    }
    
    @Override
    public RFuture<Void> putAsync(final K key, final V value) {
        this.checkNotClosed();
        this.checkKey(key);
        if (value == null) {
            throw new NullPointerException();
        }
        final long startTime = this.currentNanoTime();
        if (this.config.isWriteThrough()) {
            final RLock lock = this.getLockedLock(key);
            try {
                CompletionStage<List<Object>> future;
                List<Object> res = null;
                if (this.atomicExecution) {
                    future = this.getAndPutValue(key, value);
                }
                else {
                    res = this.getAndPutValueLocked(key, value);
                    future = new CompletableFutureWrapper<List<Object>>(res);
                }
                CompletionStage<Void> f = future.thenCompose(res -> {
                    if (res.isEmpty()) {
                        this.cacheManager.getStatBean(this).addPuts(1L);
                        this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                        return CompletableFuture.completedFuture((Object)null);
                    }
                    else {
                        final Long added = res.get(0);
                        if (added == null) {
                            this.cacheManager.getStatBean(this).addPuts(1L);
                            this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                            return CompletableFuture.completedFuture((Object)null);
                        }
                        else {
                            return (CompletableFuture<Object>)this.writeCache(key, value, startTime, res, added);
                        }
                    }
                });
                f = this.handleException(f);
                return new CompletableFutureWrapper<Void>(f);
            }
            finally {
                lock.unlock();
            }
        }
        final RLock lock = this.getLockedLock(key);
        try {
            RFuture<Boolean> future2;
            if (this.atomicExecution) {
                future2 = this.putValue(key, value);
            }
            else {
                final boolean res2 = this.putValueLocked(key, value);
                future2 = new CompletableFutureWrapper<Boolean>(res2);
            }
            final CompletionStage<Void> f = future2.handle((r, e) -> {
                if (e != null) {
                    new CompletionException(new CacheException(e));
                    throw;
                }
                else {
                    if (r) {
                        this.cacheManager.getStatBean(this).addPuts(1L);
                    }
                    this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                    return null;
                }
            });
            return new CompletableFutureWrapper<Void>(f);
        }
        finally {
            lock.unlock();
        }
    }
    
    private CompletableFuture<Void> writeCache(final K key, final V value, final long startTime, final List<Object> res, final Long added) {
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        Runnable r;
        if (added >= 1L) {
            r = (() -> {
                try {
                    this.cacheWriter.write((Entry<? extends K, ? extends V>)new JCacheEntry<K, V>((K)key, (V)value));
                    this.cacheManager.getStatBean(this).addPuts(1L);
                    this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                    result.complete(null);
                }
                catch (final Exception e) {
                    this.removeValues(key).whenComplete((obj, exc) -> {
                        if (exc != null) {
                            result.completeExceptionally(new CacheWriterException(exc));
                        }
                        else {
                            this.handleException(result, e);
                        }
                    });
                }
                return;
            });
        }
        else {
            r = (() -> {
                try {
                    this.cacheWriter.delete(key);
                    this.cacheManager.getStatBean(this).addPuts(1L);
                    this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                    result.complete(null);
                }
                catch (final Exception e2) {
                    if (res.size() == 4 && res.get(1) != null) {
                        this.putValue(key, res.get(1)).whenComplete((obj, exc) -> {
                            if (exc != null) {
                                result.completeExceptionally(new CacheWriterException(exc));
                            }
                            else {
                                this.handleException(result, e);
                            }
                        });
                    }
                    else {
                        this.handleException(result, e2);
                    }
                }
                return;
            });
        }
        if (this.atomicExecution) {
            this.commandExecutor.getServiceManager().getExecutor().execute(r);
        }
        else {
            r.run();
        }
        return result;
    }
    
    @Override
    public void put(final K key, final V value) {
        final RFuture<Void> future = this.putAsync(key, value);
        this.sync(future);
    }
    
    RFuture<Long> removeValues(final Object... keys) {
        final List<Object> params = new ArrayList<Object>(keys.length + 1);
        params.add(System.currentTimeMillis());
        this.encodeMapKeys(params, Arrays.asList(keys));
        return this.removeValuesOperation(this.commandExecutor, this.getRawName(), null, params, null);
    }
    
    RFuture<Long> removeValuesOperation(final CommandAsyncExecutor commandExecutor, final String name, final MasterSlaveEntry entry, final List<Object> params, final Object[] keys) {
        final String script = "local counter = 0;for i=2, #ARGV do local value = redis.call('hget', KEYS[1], ARGV[i]); if value ~= false then redis.call('hdel', KEYS[1], ARGV[i]); local expireDateScore = redis.call('zscore', KEYS[2], ARGV[i]); if not (expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[1])) then counter = counter + 1;end; redis.call('zrem', KEYS[2], ARGV[i]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[i]), ARGV[i], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); end;end; return counter;";
        if (entry == null) {
            return commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_LONG, script, Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getRemovedSyncChannelName(name)), params.toArray());
        }
        return commandExecutor.evalWriteAsync(entry, this.codec, RedisCommands.EVAL_LONG, script, Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getRemovedSyncChannelName(name)), params.toArray());
    }
    
    private List<Object> getAndPutValueLocked(final K key, final V value) {
        final double syncId = ThreadLocalRandom.current().nextDouble();
        if (this.containsKey(key)) {
            final Long updateTimeout = this.getUpdateTimeout();
            final List<Object> result = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local value = redis.call('hget', KEYS[1], ARGV[4]);if ARGV[2] == '0' then redis.call('hdel', KEYS[1], ARGV[4]); redis.call('zrem', KEYS[2], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value), ARGV[6]); local syncs = redis.call('publish', KEYS[6], syncMsg); return {0, value, syncs};elseif ARGV[2] ~= '-1' then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[4]); local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1, ARGV[6]); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value), ARGV[6]); end; redis.call('publish', KEYS[5], msg); local syncs = redis.call('publish', KEYS[8], syncMsg); return {1, value, syncs};else redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1, ARGV[6]); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value), ARGV[6]); end; redis.call('publish', KEYS[5], msg); local syncs = redis.call('publish', KEYS[8], syncMsg); return {1, value, syncs};end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName(), this.getCreatedChannelName(), this.getUpdatedChannelName(), this.getRemovedSyncChannelName(), this.getCreatedSyncChannelName(), this.getUpdatedSyncChannelName(), this.getOldValueListenerCounter()), 0, updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), syncId);
            result.add(syncId);
            this.waitSync(result);
            return result;
        }
        final Long creationTimeout = this.getCreationTimeout();
        if (creationTimeout == 0L) {
            return Collections.emptyList();
        }
        final List<Object> result = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "if ARGV[1] ~= '-1' then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5]); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], ARGV[6]); local syncs = redis.call('publish', KEYS[4], syncMsg); return {1, syncs};else redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5]); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], ARGV[6]); local syncs = redis.call('publish', KEYS[4], syncMsg); return {1, syncs};end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getCreatedChannelName(), this.getCreatedSyncChannelName()), creationTimeout, 0, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), syncId);
        result.add(syncId);
        this.waitSync(result);
        return result;
    }
    
    CompletionStage<List<Object>> getAndPutValue(final K key, final V value) {
        final Long creationTimeout = this.getCreationTimeout();
        final Long updateTimeout = this.getUpdateTimeout();
        final double syncId = ThreadLocalRandom.current().nextDouble();
        final String name = this.getRawName(key);
        final RFuture<List<Object>> future = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_LIST, "local value = redis.call('hget', KEYS[1], ARGV[4]);if value ~= false then if ARGV[2] == '0' then redis.call('hdel', KEYS[1], ARGV[4]); redis.call('zrem', KEYS[2], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value), ARGV[6]); local syncs = redis.call('publish', KEYS[6], syncMsg); return {0, value, syncs};elseif ARGV[2] ~= '-1' then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[4]); local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1, ARGV[6]); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value), ARGV[6]); end; redis.call('publish', KEYS[5], msg); local syncs = redis.call('publish', KEYS[8], syncMsg); return {1, value, syncs};else redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); local oldValueRequired = tonumber(redis.call('get', KEYS[9])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], -1, ARGV[6]); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], string.len(tostring(value)), tostring(value), ARGV[6]); end; redis.call('publish', KEYS[5], msg); local syncs = redis.call('publish', KEYS[8], syncMsg); return {1, value, syncs};end; else if ARGV[1] == '0' then return {nil};elseif ARGV[1] ~= '-1' then redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5]); redis.call('publish', KEYS[4], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], ARGV[6]); local syncs = redis.call('publish', KEYS[7], syncMsg); return {1, syncs};else redis.call('hset', KEYS[1], ARGV[4], ARGV[5]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5]); redis.call('publish', KEYS[4], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[5]), ARGV[5], ARGV[6]); local syncs = redis.call('publish', KEYS[7], syncMsg); return {1, syncs};end; end; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getCreatedChannelName(name), this.getUpdatedChannelName(name), this.getRemovedSyncChannelName(name), this.getCreatedSyncChannelName(name), this.getUpdatedSyncChannelName(name), this.getOldValueListenerCounter(name)), creationTimeout, updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), syncId);
        return future.thenApply(r -> {
            if (!r.isEmpty()) {
                r.add(syncId);
            }
            return r;
        });
    }
    
    @Override
    public V getAndPut(final K key, final V value) {
        final RFuture<V> future = this.getAndPutAsync(key, value);
        return this.sync(future);
    }
    
    @Override
    public RFuture<V> getAndPutAsync(final K key, final V value) {
        this.checkNotClosed();
        this.checkKey(key);
        if (value == null) {
            throw new NullPointerException();
        }
        final long startTime = this.currentNanoTime();
        if (this.config.isWriteThrough()) {
            final RLock lock = this.getLockedLock(key);
            try {
                CompletionStage<List<Object>> future;
                List<Object> res = null;
                if (this.atomicExecution) {
                    future = this.getAndPutValue(key, value);
                }
                else {
                    res = this.getAndPutValueLocked(key, value);
                    future = new CompletableFutureWrapper<List<Object>>(res);
                }
                CompletionStage<V> f = future.thenCompose(res -> {
                    if (res.isEmpty()) {
                        this.cacheManager.getStatBean(this).addPuts(1L);
                        this.cacheManager.getStatBean(this).addMisses(1L);
                        this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                        this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                        return CompletableFuture.completedFuture((Object)null);
                    }
                    else {
                        final Long added = res.get(0);
                        if (added == null) {
                            this.cacheManager.getStatBean(this).addPuts(1L);
                            this.cacheManager.getStatBean(this).addHits(1L);
                            this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                            this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                            return CompletableFuture.completedFuture(res.get(1));
                        }
                        else {
                            final CompletableFuture<Void> ff = this.writeCache(key, value, startTime, res, added);
                            return ff.thenApply(r -> {
                                final V val = this.getAndPutResult(startTime, res);
                                return val;
                            });
                        }
                    }
                });
                f = this.handleException(f);
                return new CompletableFutureWrapper<V>(f);
            }
            finally {
                lock.unlock();
            }
        }
        final RLock lock = this.getLockedLock(key);
        try {
            CompletionStage<List<Object>> future;
            if (this.atomicExecution) {
                future = this.getAndPutValue(key, value);
            }
            else {
                final List<Object> res = this.getAndPutValueLocked(key, value);
                future = new CompletableFutureWrapper<List<Object>>(res);
            }
            final CompletionStage<V> f = future.handle((r, e) -> {
                if (e != null) {
                    new CompletionException(new CacheException(e));
                    throw;
                }
                else {
                    final V val2 = this.getAndPutResult(startTime, r);
                    return val2;
                }
            });
            return new CompletableFutureWrapper<V>(f);
        }
        finally {
            lock.unlock();
        }
    }
    
    private V getAndPutResult(final long startTime, final List<Object> result) {
        if (result.size() != 4) {
            this.cacheManager.getStatBean(this).addPuts(1L);
            this.cacheManager.getStatBean(this).addMisses(1L);
            this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
            this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
            return null;
        }
        this.cacheManager.getStatBean(this).addPuts(1L);
        this.cacheManager.getStatBean(this).addHits(1L);
        this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
        this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
        return (V)result.get(1);
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> map) {
        final RFuture<Void> result = this.putAllAsync(map);
        this.sync(result);
    }
    
    @Override
    public RFuture<Void> putAllAsync(final Map<? extends K, ? extends V> map) {
        this.checkNotClosed();
        for (final Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            final K key = (K)entry.getKey();
            this.checkKey(key);
            final V value = (V)entry.getValue();
            if (value == null) {
                throw new NullPointerException();
            }
        }
        final long startTime = this.currentNanoTime();
        final RFuture<Long> future = this.putAllValues(map);
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        final Runnable r = () -> {
            final Map<K, Entry<? extends K, ? extends V>> addedEntries = new HashMap<K, Entry<? extends K, ? extends V>>();
            map.entrySet().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Map.Entry<? extends K, ? extends V> entry2 = iterator2.next();
                addedEntries.put((K)entry2.getKey(), (Entry<? extends K, ? extends V>)new JCacheEntry<K, V>(entry2.getKey(), entry2.getValue()));
            }
            try {
                this.cacheWriter.writeAll(addedEntries.values());
            }
            catch (final Exception e) {
                this.removeValues(addedEntries.keySet().toArray()).whenComplete((res, ex) -> {
                    if (ex != null) {
                        result.completeExceptionally(new CacheException(ex));
                    }
                    else {
                        this.handleException(result, e);
                    }
                });
                return;
            }
            result.complete(null);
            return;
        };
        future.whenComplete((res, ex) -> {
            if (ex != null) {
                result.completeExceptionally(new CacheException(ex));
                return;
            }
            else {
                this.cacheManager.getStatBean(this).addPuts(res);
                for (int i = 0; i < res; ++i) {
                    this.cacheManager.getStatBean(this).addPutTime((this.currentNanoTime() - startTime) / res);
                }
                return;
            }
        });
        if (this.atomicExecution) {
            future.whenComplete((res, ex) -> {
                if (this.config.isWriteThrough()) {
                    this.commandExecutor.getServiceManager().getExecutor().execute(r);
                }
                else {
                    result.complete(null);
                }
                return;
            });
        }
        else if (this.config.isWriteThrough()) {
            r.run();
        }
        else {
            result.complete(null);
        }
        return new CompletableFutureWrapper<Void>(result);
    }
    
    void waitSync(final List<Object> result) {
        if (result.size() < 2) {
            return;
        }
        final Long syncs = result.get(result.size() - 2);
        final Double syncId = result.get(result.size() - 1);
        if (syncs != null && syncs > 0L) {
            final RSemaphore semaphore = this.redisson.getSemaphore(this.getSyncName(syncId));
            try {
                semaphore.acquire(syncs.intValue());
                semaphore.delete();
            }
            catch (final InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    @Override
    public boolean putIfAbsent(final K key, final V value) {
        final RFuture<Boolean> result = this.putIfAbsentAsync(key, value);
        return this.sync(result);
    }
    
    @Override
    public RFuture<Boolean> putIfAbsentAsync(final K key, final V value) {
        this.checkNotClosed();
        this.checkKey(key);
        if (value == null) {
            throw new NullPointerException();
        }
        final long startTime = this.currentNanoTime();
        final RLock lock = this.getLockedLock(key);
        final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
        try {
            RFuture<Boolean> future;
            boolean r = false;
            if (this.atomicExecution) {
                future = this.putIfAbsentValue(key, value);
            }
            else {
                r = this.putIfAbsentValueLocked(key, value);
                future = new CompletableFutureWrapper<Boolean>(r);
            }
            future.whenComplete((r, ex) -> {
                if (ex != null) {
                    result.completeExceptionally(new CacheException(ex));
                    return;
                }
                else {
                    if (r) {
                        this.cacheManager.getStatBean(this).addPuts(1L);
                        if (this.config.isWriteThrough()) {
                            this.commandExecutor.getServiceManager().getExecutor().execute(() -> {
                                try {
                                    this.cacheWriter.write((Entry<? extends K, ? extends V>)new JCacheEntry<K, V>((K)key, (V)value));
                                }
                                catch (final Exception e) {
                                    this.removeValues(key);
                                    this.handleException(result, e);
                                    return;
                                }
                                this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                                result.complete(r);
                            });
                            return;
                        }
                    }
                    this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                    result.complete(r);
                    return;
                }
            });
        }
        finally {
            lock.unlock();
        }
        return new CompletableFutureWrapper<Boolean>(result);
    }
    
    void handleException(final CompletableFuture<?> result, final Exception e) {
        if (e instanceof CacheWriterException) {
            result.completeExceptionally(e);
        }
        result.completeExceptionally(new CacheWriterException(e));
    }
    
    RFuture<Boolean> removeValue(final K key) {
        final double syncId = ThreadLocalRandom.current().nextDouble();
        final String name = this.getRawName(key);
        final RFuture<List<Object>> future = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_LIST, "local value = redis.call('hexists', KEYS[1], ARGV[2]); if value == 0 then return {0}; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[1]) then return {0}; end; value = redis.call('hget', KEYS[1], ARGV[2]); redis.call('hdel', KEYS[1], ARGV[2]); redis.call('zrem', KEYS[2], ARGV[2]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[2]), ARGV[2], string.len(tostring(value)), tostring(value), ARGV[3]); local syncs = redis.call('publish', KEYS[4], syncMsg); return {1, syncs};", Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getRemovedSyncChannelName(name)), System.currentTimeMillis(), this.encodeMapKey(key), syncId);
        final RFuture<Boolean> result = this.waitSync(syncId, future);
        return result;
    }
    
    @Override
    public boolean remove(final K key) {
        final RFuture<Boolean> future = this.removeAsync(key);
        return this.sync(future);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final K key) {
        this.checkNotClosed();
        this.checkKey(key);
        final long startTime = System.currentTimeMillis();
        if (this.config.isWriteThrough()) {
            final RLock lock = this.getLockedLock(key);
            try {
                final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
                final CompletionStage<V> future = this.getAndRemoveValue(key);
                if (this.atomicExecution) {
                    final V oldValue;
                    future.whenComplete((oldValue, ex) -> {
                        if (ex != null) {
                            result.completeExceptionally(new CacheException(ex));
                            return;
                        }
                        else {
                            this.commandExecutor.getServiceManager().getExecutor().submit(() -> {
                                try {
                                    this.cacheWriter.delete(key);
                                    if (oldValue != null) {
                                        this.cacheManager.getStatBean(this).addRemovals(1L);
                                    }
                                    this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                                    result.complete(oldValue != null);
                                }
                                catch (final Exception e2) {
                                    if (oldValue != null) {
                                        this.putValue(key, oldValue);
                                    }
                                    this.handleException(result, e2);
                                }
                            });
                            return;
                        }
                    });
                }
                else {
                    final V oldValue = future.toCompletableFuture().join();
                    try {
                        this.cacheWriter.delete(key);
                        if (oldValue != null) {
                            this.cacheManager.getStatBean(this).addRemovals(1L);
                        }
                        this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                        result.complete(oldValue != null);
                    }
                    catch (final Exception e) {
                        if (oldValue != null) {
                            this.putValue(key, oldValue);
                        }
                        this.handleException(result, e);
                    }
                }
                return new CompletableFutureWrapper<Boolean>(result);
            }
            finally {
                lock.unlock();
            }
        }
        final RFuture<Boolean> result2 = this.removeValue(key);
        final CompletionStage<Boolean> f = result2.thenApply(res -> {
            if (res) {
                this.cacheManager.getStatBean(this).addRemovals(1L);
            }
            this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
            return res;
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    private boolean removeValueLocked(final K key, final V value) {
        final Boolean result = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[3]); if value == false then return 0; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[2]) then return 0; end; if ARGV[4] == value then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); return 1; end; return nil;", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName()), 0, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
        if (result == null) {
            final Long accessTimeout = this.getAccessTimeout();
            return accessTimeout != -1L && this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local value = redis.call('hget', KEYS[1], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); elseif ARGV[1] ~= '-1' then redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName()), accessTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
        }
        return result;
    }
    
    RFuture<Boolean> removeValue(final K key, final V value) {
        final Long accessTimeout = this.getAccessTimeout();
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[3]); if value == false then return 0; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[2]) then return 0; end; if ARGV[4] == value then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); return 1; end; if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); elseif ARGV[1] ~= '-1' then redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); end; return 0; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name)), accessTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
    }
    
    @Override
    public boolean remove(final K key, final V value) {
        final RFuture<Boolean> future = this.removeAsync(key, value);
        return this.sync(future);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final K key, final V value) {
        this.checkNotClosed();
        this.checkKey(key);
        if (value == null) {
            throw new NullPointerException();
        }
        final long startTime = this.currentNanoTime();
        if (this.config.isWriteThrough()) {
            final RLock lock = this.getLockedLock(key);
            try {
                if (this.atomicExecution) {
                    final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
                    final RFuture<Boolean> future = this.removeValue(key, value);
                    future.whenComplete((r, ex) -> {
                        if (ex != null) {
                            result.completeExceptionally(new CacheException(ex));
                            return;
                        }
                        else {
                            if (r) {
                                this.commandExecutor.getServiceManager().getExecutor().submit(() -> {
                                    try {
                                        this.cacheWriter.delete(key);
                                    }
                                    catch (final Exception e2) {
                                        this.putValue(key, value);
                                        this.handleException(result, e2);
                                        return;
                                    }
                                    this.cacheManager.getStatBean(this).addHits(1L);
                                    this.cacheManager.getStatBean(this).addRemovals(1L);
                                    this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                                    result.complete(r);
                                });
                            }
                            else {
                                this.cacheManager.getStatBean(this).addMisses(1L);
                                this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                                result.complete(r);
                            }
                            return;
                        }
                    });
                    return new CompletableFutureWrapper<Boolean>(result);
                }
                final boolean res = this.removeValueLocked(key, value);
                if (res) {
                    try {
                        this.cacheWriter.delete(key);
                    }
                    catch (final Exception e) {
                        this.putValue(key, value).toCompletableFuture().join();
                        if (e instanceof CacheWriterException) {
                            throw e;
                        }
                        throw new CacheWriterException(e);
                    }
                    this.cacheManager.getStatBean(this).addHits(1L);
                    this.cacheManager.getStatBean(this).addRemovals(1L);
                    this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                }
                else {
                    this.cacheManager.getStatBean(this).addMisses(1L);
                    this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                }
                return new CompletableFutureWrapper<Boolean>(res);
            }
            finally {
                lock.unlock();
            }
        }
        final RLock lock = this.getLockedLock(key);
        try {
            RFuture<Boolean> future2;
            if (this.atomicExecution) {
                future2 = this.removeValue(key, value);
            }
            else {
                final boolean res2 = this.removeValueLocked(key, value);
                future2 = new CompletableFutureWrapper<Boolean>(res2);
            }
            final CompletionStage<Boolean> f = future2.handle((r, ex) -> {
                if (ex != null) {
                    new CompletionException(new CacheException(ex));
                    throw;
                }
                else {
                    if (r) {
                        this.cacheManager.getStatBean(this).addHits(1L);
                        this.cacheManager.getStatBean(this).addRemovals(1L);
                    }
                    else {
                        this.cacheManager.getStatBean(this).addMisses(1L);
                    }
                    this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                    return r;
                }
            });
            return new CompletableFutureWrapper<Boolean>(f);
        }
        finally {
            lock.unlock();
        }
    }
    
    CompletionStage<Map<K, V>> getAndRemoveValues(final Collection<K> keys) {
        final double syncId = ThreadLocalRandom.current().nextDouble();
        final RFuture<List<Object>> future = this.getAndRemoveValuesOperation(this.commandExecutor, null, this.getRawName(), (Collection<Object>)keys, syncId);
        if (this.atomicExecution) {
            final List<Object> r;
            final long nullsAmount;
            final RSemaphore semaphore;
            return future.thenCompose(r -> {
                final long nullsAmount2 = r.get(1);
                if (nullsAmount2 == keys.size()) {
                    return CompletableFuture.completedFuture(Collections.emptyMap());
                }
                else {
                    final long syncs2 = r.get(0);
                    if (syncs2 > 0L) {
                        final RSemaphore semaphore2 = this.redisson.getSemaphore(this.getSyncName(syncId));
                        return semaphore2.acquireAsync((int)syncs2).thenCompose(obj1 -> semaphore.deleteAsync().thenCompose(obj -> this.getAndRemoveValuesResult(keys, r, nullsAmount)));
                    }
                    else {
                        return this.getAndRemoveValuesResult(keys, r, nullsAmount2);
                    }
                }
            });
        }
        final List<Object> r = future.toCompletableFuture().join();
        final long nullsAmount = r.get(1);
        if (nullsAmount == keys.size()) {
            return (CompletionStage<Map<K, V>>)CompletableFuture.completedFuture(Collections.emptyMap());
        }
        final long syncs = r.get(0);
        if (syncs > 0L) {
            final RSemaphore semaphore = this.redisson.getSemaphore(this.getSyncName(syncId));
            try {
                semaphore.acquire((int)syncs);
                semaphore.delete();
            }
            catch (final InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return this.getAndRemoveValuesResult(keys, r, nullsAmount);
    }
    
    RFuture<List<Object>> getAndRemoveValuesOperation(final CommandAsyncExecutor commandExecutor, final MasterSlaveEntry entry, final String name, final Collection<Object> keys, final double syncId) {
        final List<Object> params = new ArrayList<Object>();
        params.add(System.currentTimeMillis());
        params.add(syncId);
        this.encodeMapKeys(params, keys);
        final String script = "local syncs = 0; local values = {}; local result = {}; local nulls = {}; for i = 3, #ARGV, 1 do local value = redis.call('hget', KEYS[1], ARGV[i]); if value == false then table.insert(nulls, i-3); else local expireDateScore = redis.call('zscore', KEYS[2], ARGV[i]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[1]) then table.insert(nulls, i-3); else redis.call('hdel', KEYS[1], ARGV[i]); redis.call('zrem', KEYS[2], ARGV[i]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[i]), ARGV[i], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[i]), ARGV[i], string.len(tostring(value)), tostring(value), ARGV[2]); syncs = syncs + redis.call('publish', KEYS[4], syncMsg); table.insert(values, value); end; end; end; table.insert(result, syncs); table.insert(result, #nulls); for i = 1, #nulls, 1 do table.insert(result, nulls[i]); end; for i = 1, #values, 1 do table.insert(result, values[i]); end; return result; ";
        if (entry == null) {
            return commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE_LIST, script, Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getRemovedSyncChannelName(name)), params.toArray());
        }
        return commandExecutor.evalWriteAsync(entry, this.codec, RedisCommands.EVAL_MAP_VALUE_LIST, script, Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getRemovedSyncChannelName(name)), params.toArray());
    }
    
    private CompletionStage<Map<K, V>> getAndRemoveValuesResult(final Collection<K> keys, final List<Object> r, final long nullsAmount) {
        final Map<K, V> res = new HashMap<K, V>();
        this.fillMap(keys, r, res, nullsAmount, 0);
        return CompletableFuture.completedFuture(res);
    }
    
    void fillMap(final Collection<K> keys, final List<Object> r, final Map<K, V> res, final long nullsAmount, final int baseIndex) {
        final List<Long> list = r.subList(baseIndex + 2, baseIndex + (int)nullsAmount + 2);
        final HashSet<Long> nullIndexes = new HashSet<Long>(list);
        long i = 0L;
        for (final K key : keys) {
            if (nullIndexes.contains(i)) {
                continue;
            }
            final V value = (V)r.get((int)(baseIndex + i + nullsAmount + 2L));
            res.put(key, value);
            ++i;
        }
    }
    
    CompletionStage<V> getAndRemoveValue(final K key) {
        final double syncId = ThreadLocalRandom.current().nextDouble();
        final String name = this.getRawName(key);
        final RFuture<List<Object>> future = this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE_LIST, "local value = redis.call('hget', KEYS[1], ARGV[2]); if value == false then return {nil}; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[2]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[1]) then return {nil}; end; redis.call('hdel', KEYS[1], ARGV[2]); redis.call('zrem', KEYS[2], ARGV[2]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[2]), ARGV[2], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[2]), ARGV[2], string.len(tostring(value)), tostring(value), ARGV[3]); local syncs = redis.call('publish', KEYS[4], syncMsg); return {value, syncs}; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getRemovedSyncChannelName(name)), System.currentTimeMillis(), this.encodeMapKey(key), syncId);
        if (this.atomicExecution) {
            final List<Object> r;
            final RSemaphore semaphore;
            return future.thenCompose(r -> {
                if (r.size() < 2) {
                    return (CompletionStage<V>)(CompletionStage<V>)CompletableFuture.completedFuture((Object)null);
                }
                else {
                    final Long syncs2 = r.get(1);
                    if (syncs2 != null && syncs2 > 0L) {
                        final RSemaphore semaphore2 = this.redisson.getSemaphore(this.getSyncName(syncId));
                        return (CompletionStage<V>)(CompletionStage<V>)semaphore2.acquireAsync(syncs2.intValue()).thenCompose(obj1 -> semaphore.deleteAsync().thenApply(obj -> r.get(0)));
                    }
                    else {
                        return (CompletionStage<V>)(CompletionStage<V>)CompletableFuture.completedFuture(r.get(0));
                    }
                }
            });
        }
        final List<Object> r = future.toCompletableFuture().join();
        if (r.size() < 2) {
            return (CompletionStage<V>)CompletableFuture.completedFuture((Object)null);
        }
        final Long syncs = r.get(1);
        if (syncs != null && syncs > 0L) {
            final RSemaphore semaphore = this.redisson.getSemaphore(this.getSyncName(syncId));
            try {
                semaphore.acquire(syncs.intValue());
                semaphore.delete();
            }
            catch (final InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return (CompletionStage<V>)CompletableFuture.completedFuture(r.get(0));
    }
    
    @Override
    public V getAndRemove(final K key) {
        final RFuture<V> future = this.getAndRemoveAsync(key);
        return this.sync(future);
    }
    
    @Override
    public RFuture<V> getAndRemoveAsync(final K key) {
        this.checkNotClosed();
        this.checkKey(key);
        final long startTime = this.currentNanoTime();
        final CompletableFuture<V> result = new CompletableFuture<V>();
        final RLock lock = this.getLockedLock(key);
        try {
            final CompletionStage<V> future = this.getAndRemoveValue(key);
            future.whenComplete((value, e) -> {
                if (e != null) {
                    result.completeExceptionally(new CacheException(e));
                    return;
                }
                else {
                    if (value != null) {
                        this.cacheManager.getStatBean(this).addHits(1L);
                        this.cacheManager.getStatBean(this).addRemovals(1L);
                    }
                    else {
                        this.cacheManager.getStatBean(this).addMisses(1L);
                    }
                    if (this.config.isWriteThrough()) {
                        this.commandExecutor.getServiceManager().getExecutor().submit(() -> {
                            try {
                                this.cacheWriter.delete(key);
                            }
                            catch (final Exception ex) {
                                if (value != null) {
                                    this.putValue(key, value);
                                }
                                this.handleException(result, ex);
                                return;
                            }
                            this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                            this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                            result.complete(value);
                        });
                    }
                    else {
                        this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                        this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                        result.complete(value);
                    }
                    return;
                }
            });
        }
        finally {
            lock.unlock();
        }
        return new CompletableFutureWrapper<V>(result);
    }
    
    private long replaceValueLocked(final K key, final V oldValue, final V newValue) {
        final Long res = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LONG, "local value = redis.call('hget', KEYS[1], ARGV[4]); if value == false then return 0; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[4]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[3]) then return 0; end; if ARGV[5] == value then return 1;end; return -1;", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName(), this.getUpdatedChannelName()), 0, 0, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(oldValue), this.encodeMapValue(newValue));
        if (res == 1L) {
            final Long updateTimeout = this.getUpdateTimeout();
            final double syncId = ThreadLocalRandom.current().nextDouble();
            final Long syncs = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LONG, "if ARGV[2] == '0' then redis.call('hdel', KEYS[1], ARGV[4]); redis.call('zrem', KEYS[2], ARGV[4]); local value = redis.call('hget', KEYS[1], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value), ARGV[7]); return redis.call('publish', KEYS[5], syncMsg); elseif ARGV[2] ~= '-1' then local oldValueRequired = tonumber(redis.call('get', KEYS[7])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[4], ARGV[6]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[4]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], -1, ARGV[7]); else local value = redis.call('hget', KEYS[1], ARGV[4]); redis.call('hset', KEYS[1], ARGV[4], ARGV[6]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[4]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], string.len(tostring(value)), tostring(value), ARGV[7]); end; redis.call('publish', KEYS[4], msg); return redis.call('publish', KEYS[6], syncMsg); else redis.call('hset', KEYS[1], ARGV[4], ARGV[6]); local msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], -1); redis.call('publish', KEYS[4], msg); local syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], -1, ARGV[7]); return redis.call('publish', KEYS[6], syncMsg); end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName(), this.getUpdatedChannelName(), this.getRemovedSyncChannelName(), this.getUpdatedSyncChannelName(), this.getOldValueListenerCounter()), 0, updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(oldValue), this.encodeMapValue(newValue), syncId);
            final List<Object> result = Arrays.asList(syncs, syncId);
            this.waitSync(result);
            return res;
        }
        if (res == 0L) {
            return res;
        }
        final Long accessTimeout = this.getAccessTimeout();
        if (accessTimeout == -1L) {
            return -1L;
        }
        final double syncId = ThreadLocalRandom.current().nextDouble();
        final List<Object> result2 = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[4]); redis.call('zrem', KEYS[2], ARGV[4]); local value = redis.call('hget', KEYS[1], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(value), value); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[4]), ARGV[4], string.len(value), value, ARGV[7]); local syncs = redis.call('publish', KEYS[4], syncMsg); return {-1, syncs}; elseif ARGV[1] ~= '-1' then redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); return {0};end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName(), this.getRemovedSyncChannelName()), accessTimeout, 0, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(oldValue), this.encodeMapValue(newValue), syncId);
        result2.add(syncId);
        this.waitSync(result2);
        return result2.get(0);
    }
    
    RFuture<Long> replaceValue(final K key, final V oldValue, final V newValue) {
        final Long accessTimeout = this.getAccessTimeout();
        final Long updateTimeout = this.getUpdateTimeout();
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_LONG, "local value = redis.call('hget', KEYS[1], ARGV[4]); if value == false then return 0; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[4]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[3]) then return 0; end; if ARGV[5] == value then if ARGV[2] == '0' then redis.call('hdel', KEYS[1], ARGV[4]); redis.call('zrem', KEYS[2], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); elseif ARGV[2] ~= '-1' then redis.call('hset', KEYS[1], ARGV[4], ARGV[6]); redis.call('zadd', KEYS[2], ARGV[2], ARGV[4]); local oldValueRequired = tonumber(redis.call('get', KEYS[5])); local msg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], -1); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], string.len(tostring(value)), tostring(value)); end; redis.call('publish', KEYS[4], msg); else redis.call('hset', KEYS[1], ARGV[4], ARGV[6]); local oldValueRequired = tonumber(redis.call('get', KEYS[5])); local msg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], -1); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(ARGV[6]), ARGV[6], string.len(tostring(value)), tostring(value)); end; redis.call('publish', KEYS[4], msg); end; return 1;end; if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[4]); redis.call('zrem', KEYS[2], ARGV[4]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[4]), ARGV[4], string.len(value), value); redis.call('publish', KEYS[3], msg); elseif ARGV[1] ~= '-1' then redis.call('zadd', KEYS[2], ARGV[1], ARGV[4]); return 0;end; return -1; ", Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getUpdatedChannelName(name), this.getOldValueListenerCounter(name)), accessTimeout, updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(oldValue), this.encodeMapValue(newValue));
    }
    
    @Override
    public boolean replace(final K key, final V oldValue, final V newValue) {
        final RFuture<Boolean> future = this.replaceAsync(key, oldValue, newValue);
        return this.sync(future);
    }
    
    @Override
    public RFuture<Boolean> replaceAsync(final K key, final V oldValue, final V newValue) {
        this.checkNotClosed();
        this.checkKey(key);
        if (oldValue == null) {
            throw new NullPointerException();
        }
        if (newValue == null) {
            throw new NullPointerException();
        }
        final long startTime = this.currentNanoTime();
        final RLock lock = this.getLockedLock(key);
        final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
        try {
            RFuture<Long> future;
            long res = 0L;
            if (this.atomicExecution) {
                future = this.replaceValue(key, oldValue, newValue);
            }
            else {
                res = this.replaceValueLocked(key, oldValue, newValue);
                future = new CompletableFutureWrapper<Long>(res);
            }
            future.whenComplete((res, ex) -> {
                if (ex != null) {
                    result.completeExceptionally(new CacheException(ex));
                    return;
                }
                else {
                    if (res == 1L) {
                        if (this.config.isWriteThrough()) {
                            this.commandExecutor.getServiceManager().getExecutor().submit(() -> {
                                try {
                                    this.cacheWriter.write((Entry<? extends K, ? extends V>)new JCacheEntry<K, V>((K)key, (V)newValue));
                                }
                                catch (final Exception e) {
                                    this.removeValues(key);
                                    this.handleException(result, e);
                                    return;
                                }
                                this.cacheManager.getStatBean(this).addHits(1L);
                                this.cacheManager.getStatBean(this).addPuts(1L);
                                this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                                this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                                result.complete(true);
                            });
                        }
                        else {
                            this.cacheManager.getStatBean(this).addHits(1L);
                            this.cacheManager.getStatBean(this).addPuts(1L);
                            this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                            this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                            result.complete(true);
                        }
                    }
                    else {
                        if (res == 0L) {
                            this.cacheManager.getStatBean(this).addMisses(1L);
                        }
                        else {
                            this.cacheManager.getStatBean(this).addHits(1L);
                        }
                        this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                        this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                        result.complete(false);
                    }
                    return;
                }
            });
        }
        finally {
            lock.unlock();
        }
        return new CompletableFutureWrapper<Boolean>(result);
    }
    
    private boolean replaceValueLocked(final K key, final V value) {
        if (this.containsKey(key)) {
            final double syncId = ThreadLocalRandom.current().nextDouble();
            final Long updateTimeout = this.getUpdateTimeout();
            final Long syncs = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LONG, "if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local value = redis.call('hget', KEYS[1], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value), ARGV[5]); return redis.call('publish', KEYS[5], syncMsg); elseif ARGV[1] ~= '-1' then local oldValueRequired = tonumber(redis.call('get', KEYS[7])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1, ARGV[5]); else local value = redis.call('hget', KEYS[1], ARGV[3]); redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value), ARGV[5]); end; redis.call('publish', KEYS[4], msg); return redis.call('publish', KEYS[6], syncMsg); else local oldValueRequired = tonumber(redis.call('get', KEYS[7])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1, ARGV[5]); else local value = redis.call('hget', KEYS[1], ARGV[3]); redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value), ARGV[5]); end; redis.call('publish', KEYS[4], msg); return redis.call('publish', KEYS[6], syncMsg); end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName(), this.getUpdatedChannelName(), this.getRemovedSyncChannelName(), this.getUpdatedSyncChannelName(), this.getOldValueListenerCounter()), updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), syncId);
            final List<Object> result = Arrays.asList(syncs, syncId);
            this.waitSync(result);
            return true;
        }
        return false;
    }
    
    RFuture<Boolean> replaceValue(final K key, final V value) {
        final Long updateTimeout = this.getUpdateTimeout();
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('hget', KEYS[1], ARGV[3]); if value == false then return 0; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[2]) then return 0; end; if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); elseif ARGV[1] ~= '-1' then redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); local oldValueRequired = tonumber(redis.call('get', KEYS[5])); local msg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); end; redis.call('publish', KEYS[4], msg); else redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); local oldValueRequired = tonumber(redis.call('get', KEYS[5])); local msg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); end; redis.call('publish', KEYS[4], msg); end; return 1;", Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getUpdatedChannelName(name), this.getOldValueListenerCounter(name)), updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
    }
    
    RFuture<V> getAndReplaceValue(final K key, final V value) {
        final Long updateTimeout = this.getUpdateTimeout();
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[3]); if value == false then return nil; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[2]) then return nil; end; if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); elseif ARGV[1] ~= '-1' then redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); local oldValueRequired = tonumber(redis.call('get', KEYS[5])); local msg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); end; redis.call('publish', KEYS[4], msg); else redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); local oldValueRequired = tonumber(redis.call('get', KEYS[5])); local msg; if oldValueRequired == nil or oldValueRequired < 1 then msg = struct.pack('Lc0Lc0h', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1); else msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); end; redis.call('publish', KEYS[4], msg); end; return value;", Arrays.asList(name, this.getTimeoutSetName(name), this.getRemovedChannelName(name), this.getUpdatedChannelName(name), this.getOldValueListenerCounter(name)), updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
    }
    
    private V getAndReplaceValueLocked(final K key, final V value) {
        final V oldValue = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_MAP_VALUE, "local value = redis.call('hget', KEYS[1], ARGV[3]); if value == false then return nil; end; local expireDateScore = redis.call('zscore', KEYS[2], ARGV[3]); if expireDateScore ~= false and tonumber(expireDateScore) <= tonumber(ARGV[2]) then return nil; end; return value;", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName(), this.getUpdatedChannelName()), 0, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
        if (oldValue != null) {
            final Long updateTimeout = this.getUpdateTimeout();
            final double syncId = ThreadLocalRandom.current().nextDouble();
            final Long syncs = this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_LONG, "if ARGV[1] == '0' then redis.call('hdel', KEYS[1], ARGV[3]); redis.call('zrem', KEYS[2], ARGV[3]); local value = redis.call('hget', KEYS[1], ARGV[3]); local msg = struct.pack('Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value)); redis.call('publish', KEYS[3], msg); local syncMsg = struct.pack('Lc0Lc0d', string.len(ARGV[3]), ARGV[3], string.len(tostring(value)), tostring(value), ARGV[5]); return redis.call('publish', KEYS[5], msg); elseif ARGV[1] ~= '-1' then local oldValueRequired = tonumber(redis.call('get', KEYS[7])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1, ARGV[5]); else local value = redis.call('hget', KEYS[1], ARGV[3]); redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); redis.call('zadd', KEYS[2], ARGV[1], ARGV[3]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value), ARGV[5]); end; redis.call('publish', KEYS[4], msg); return redis.call('publish', KEYS[6], syncMsg); else local oldValueRequired = tonumber(redis.call('get', KEYS[7])); local msg, syncMsg; if oldValueRequired == nil or oldValueRequired < 1 then redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); msg = struct.pack('Lc0Lc0h', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1); syncMsg = struct.pack('Lc0Lc0hd', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], -1, ARGV[5]); else local value = redis.call('hget', KEYS[1], ARGV[3]); redis.call('hset', KEYS[1], ARGV[3], ARGV[4]); msg = struct.pack('Lc0Lc0Lc0', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value)); syncMsg = struct.pack('Lc0Lc0Lc0d', string.len(ARGV[3]), ARGV[3], string.len(ARGV[4]), ARGV[4], string.len(tostring(value)), tostring(value), ARGV[5]); end; redis.call('publish', KEYS[4], msg); return redis.call('publish', KEYS[6], syncMsg); end; ", Arrays.asList(this.getRawName(), this.getTimeoutSetName(), this.getRemovedChannelName(), this.getUpdatedChannelName(), this.getRemovedSyncChannelName(), this.getUpdatedSyncChannelName(), this.getOldValueListenerCounter()), updateTimeout, System.currentTimeMillis(), this.encodeMapKey(key), this.encodeMapValue(value), syncId);
            final List<Object> result = Arrays.asList(syncs, syncId);
            this.waitSync(result);
        }
        return oldValue;
    }
    
    void incrementOldValueListenerCounter(final String counterName) {
        this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "return redis.call('incr', KEYS[1]);", Arrays.asList(counterName), new Object[0]);
    }
    
    private void decrementOldValueListenerCounter(final String counterName) {
        this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "return redis.call('decr', KEYS[1]);", Arrays.asList(counterName), new Object[0]);
    }
    
    private Integer getOldValueListenerCount(final String counterName) {
        return this.evalWrite(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "return tonumber(redis.call('get', KEYS[1]));", Arrays.asList(counterName), new Object[0]);
    }
    
    @Override
    public boolean replace(final K key, final V value) {
        final RFuture<Boolean> future = this.replaceAsync(key, value);
        return this.sync(future);
    }
    
    @Override
    public RFuture<Boolean> replaceAsync(final K key, final V value) {
        this.checkNotClosed();
        this.checkKey(key);
        if (value == null) {
            throw new NullPointerException();
        }
        final long startTime = this.currentNanoTime();
        final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
        final RLock lock = this.getLockedLock(key);
        try {
            RFuture<Boolean> future;
            if (this.atomicExecution) {
                future = this.replaceValue(key, value);
            }
            else {
                final boolean res = this.replaceValueLocked(key, value);
                future = new CompletableFutureWrapper<Boolean>(res);
            }
            future.whenComplete((r, ex) -> {
                if (ex != null) {
                    result.completeExceptionally(new CacheException(ex));
                    return;
                }
                else {
                    if (r) {
                        if (this.config.isWriteThrough()) {
                            this.commandExecutor.getServiceManager().getExecutor().submit(() -> {
                                try {
                                    this.cacheWriter.write((Entry<? extends K, ? extends V>)new JCacheEntry<K, V>((K)key, (V)value));
                                }
                                catch (final Exception e) {
                                    this.removeValues(key);
                                    this.handleException(result, e);
                                }
                                this.cacheManager.getStatBean(this).addHits(1L);
                                this.cacheManager.getStatBean(this).addPuts(1L);
                                this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                                result.complete(r);
                            });
                            return;
                        }
                        else {
                            this.cacheManager.getStatBean(this).addHits(1L);
                            this.cacheManager.getStatBean(this).addPuts(1L);
                        }
                    }
                    else {
                        this.cacheManager.getStatBean(this).addMisses(1L);
                    }
                    this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                    result.complete(r);
                    return;
                }
            });
        }
        finally {
            lock.unlock();
        }
        return new CompletableFutureWrapper<Boolean>(result);
    }
    
    @Override
    public V getAndReplace(final K key, final V value) {
        final RFuture<V> future = this.getAndReplaceAsync(key, value);
        return this.sync(future);
    }
    
    @Override
    public RFuture<V> getAndReplaceAsync(final K key, final V value) {
        this.checkNotClosed();
        this.checkKey(key);
        if (value == null) {
            throw new NullPointerException();
        }
        final long startTime = this.currentNanoTime();
        final CompletableFuture<V> result = new CompletableFuture<V>();
        final RLock lock = this.getLockedLock(key);
        try {
            RFuture<V> future;
            if (this.atomicExecution) {
                future = this.getAndReplaceValue(key, value);
            }
            else {
                final V res = this.getAndReplaceValueLocked(key, value);
                future = new CompletableFutureWrapper<V>(res);
            }
            future.whenComplete((r, ex) -> {
                if (ex != null) {
                    result.completeExceptionally(new CacheException(ex));
                    return;
                }
                else {
                    if (r != null) {
                        if (this.config.isWriteThrough()) {
                            this.commandExecutor.getServiceManager().getExecutor().submit(() -> {
                                this.cacheManager.getStatBean(this).addHits(1L);
                                this.cacheManager.getStatBean(this).addPuts(1L);
                                try {
                                    this.cacheWriter.write((Entry<? extends K, ? extends V>)new JCacheEntry<K, V>((K)key, (V)value));
                                }
                                catch (final Exception e) {
                                    this.removeValues(key);
                                    this.handleException(result, e);
                                    return;
                                }
                                this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                                this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                                result.complete(r);
                            });
                            return;
                        }
                        else {
                            this.cacheManager.getStatBean(this).addHits(1L);
                            this.cacheManager.getStatBean(this).addPuts(1L);
                        }
                    }
                    else {
                        this.cacheManager.getStatBean(this).addMisses(1L);
                    }
                    this.cacheManager.getStatBean(this).addPutTime(this.currentNanoTime() - startTime);
                    this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
                    result.complete(r);
                    return;
                }
            });
        }
        finally {
            lock.unlock();
        }
        return new CompletableFutureWrapper<V>(result);
    }
    
    @Override
    public void removeAll(final Set<? extends K> keys) {
        final RFuture<Void> future = this.removeAllAsync(keys);
        this.sync(future);
    }
    
    @Override
    public RFuture<Void> removeAllAsync(final Set<? extends K> keys) {
        this.checkNotClosed();
        for (final K key : keys) {
            this.checkKey(key);
        }
        final long startTime = this.currentNanoTime();
        if (this.config.isWriteThrough()) {
            final CompletionStage<Map<K, V>> future = (CompletionStage<Map<K, V>>)this.getAndRemoveValues(keys);
            final CompletionStage<Void> f = future.handle((r, ex) -> {
                try {
                    this.cacheWriter.deleteAll(r.keySet());
                }
                catch (final Exception e) {
                    this.putAllValues(r);
                    if (e instanceof CacheWriterException) {
                        throw new CompletionException(e);
                    }
                    else {
                        new CompletionException(new CacheWriterException(e));
                        throw;
                    }
                }
                this.cacheManager.getStatBean(this).addRemovals(r.size());
                this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
                return null;
            });
            return new CompletableFutureWrapper<Void>(f);
        }
        final RFuture<Long> future2 = this.removeValues(keys.toArray());
        CompletionStage<Void> f = future2.thenAccept(res -> {
            this.cacheManager.getStatBean(this).addRemovals(res);
            this.cacheManager.getStatBean(this).addRemoveTime(this.currentNanoTime() - startTime);
            return;
        });
        f = this.handleException(f);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    MapScanResult<Object, Object> scanIterator(final String name, final RedisClient client, final String startPos) {
        final RFuture<MapScanResult<Object, Object>> f = this.commandExecutor.readAsync(client, name, this.codec, RedisCommands.HSCAN, name, startPos, "COUNT", 50);
        try {
            return this.get(f);
        }
        catch (final Exception e) {
            throw new CacheException(e);
        }
    }
    
    Iterator<K> keyIterator() {
        return (Iterator<K>)new RedissonBaseMapIterator<K>() {
            @Override
            protected K getValue(final Map.Entry<Object, Object> entry) {
                return (K)entry.getKey();
            }
            
            @Override
            protected void remove(final Map.Entry<Object, Object> value) {
                throw new UnsupportedOperationException();
            }
            
            @Override
            protected Object put(final Map.Entry<Object, Object> entry, final Object value) {
                throw new UnsupportedOperationException();
            }
            
            @Override
            protected ScanResult<Map.Entry<Object, Object>> iterator(final RedisClient client, final String nextIterPos) {
                return JCache.this.scanIterator(JCache.this.getRawName(), client, nextIterPos);
            }
        };
    }
    
    @Override
    public void removeAll() {
        this.checkNotClosed();
        final Set<K> keys = new HashSet<K>();
        final Iterator<K> iterator = this.keyIterator();
        while (iterator.hasNext()) {
            final K key = iterator.next();
            keys.add(key);
            if (keys.size() == 50) {
                this.removeAll((Set<? extends K>)keys);
                keys.clear();
            }
        }
        if (!keys.isEmpty()) {
            this.removeAll((Set<? extends K>)keys);
        }
    }
    
    @Override
    public void clear() {
        final RFuture<Void> future = this.clearAsync();
        this.sync(future);
    }
    
    @Override
    public RFuture<Void> clearAsync() {
        return this.clearAsync(this.commandExecutor, null, this.getRawName());
    }
    
    RFuture<Void> clearAsync(final CommandAsyncExecutor commandExecutor, final MasterSlaveEntry entry, final String name) {
        this.checkNotClosed();
        if (entry == null) {
            return commandExecutor.writeAsync(name, StringCodec.INSTANCE, RedisCommands.DEL_VOID, name, this.getTimeoutSetName(name));
        }
        return commandExecutor.writeAsync(entry, StringCodec.INSTANCE, RedisCommands.DEL_VOID, name, this.getTimeoutSetName(name));
    }
    
    @Override
    public <C extends Configuration<K, V>> C getConfiguration(final Class<C> clazz) {
        if (clazz.isInstance(this.config)) {
            return clazz.cast(this.config);
        }
        throw new IllegalArgumentException("Configuration object is not an instance of " + clazz);
    }
    
    @Override
    public <T> T invoke(final K key, final EntryProcessor<K, V, T> entryProcessor, final Object... arguments) throws EntryProcessorException {
        this.checkNotClosed();
        this.checkKey(key);
        if (entryProcessor == null) {
            throw new NullPointerException();
        }
        final long startTime = this.currentNanoTime();
        if (this.containsKey(key)) {
            this.cacheManager.getStatBean(this).addHits(1L);
        }
        else {
            this.cacheManager.getStatBean(this).addMisses(1L);
        }
        this.cacheManager.getStatBean(this).addGetTime(this.currentNanoTime() - startTime);
        final JMutableEntry<K, V> entry = new JMutableEntry<K, V>(this, key, null, this.config.isReadThrough());
        final RLock lock = this.getLockedLock(key);
        try {
            final T result = entryProcessor.process(entry, arguments);
            if (entry.getAction() == JMutableEntry.Action.CREATED || entry.getAction() == JMutableEntry.Action.UPDATED) {
                this.put(key, entry.value());
            }
            if (entry.getAction() == JMutableEntry.Action.DELETED) {
                this.remove(key);
            }
            return result;
        }
        catch (final EntryProcessorException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new EntryProcessorException(e2);
        }
        finally {
            lock.unlock();
        }
    }
    
    @Override
    public <T> Map<K, EntryProcessorResult<T>> invokeAll(final Set<? extends K> keys, final EntryProcessor<K, V, T> entryProcessor, final Object... arguments) {
        this.checkNotClosed();
        if (entryProcessor == null) {
            throw new NullPointerException();
        }
        final Map<K, EntryProcessorResult<T>> results = new HashMap<K, EntryProcessorResult<T>>();
        for (final K key : keys) {
            try {
                final T result = this.invoke(key, entryProcessor, arguments);
                if (result == null) {
                    continue;
                }
                results.put(key, new EntryProcessorResult<T>() {
                    @Override
                    public T get() throws EntryProcessorException {
                        return result;
                    }
                });
            }
            catch (final EntryProcessorException e) {
                results.put(key, new EntryProcessorResult<T>() {
                    @Override
                    public T get() throws EntryProcessorException {
                        throw e;
                    }
                });
            }
        }
        return results;
    }
    
    @Override
    public CacheManager getCacheManager() {
        this.checkNotClosed();
        return this.cacheManager;
    }
    
    URI getURI() {
        return this.cacheManager.getURI();
    }
    
    @Override
    public void close() {
        if (this.isClosed()) {
            return;
        }
        if (this.closed.compareAndSet(false, true)) {
            if (this.hasOwnRedisson) {
                this.redisson.shutdown();
            }
            this.cacheManager.closeCache(this);
            for (final CacheEntryListenerConfiguration<K, V> config : this.listeners.keySet()) {
                this.deregisterCacheEntryListener(config);
            }
            this.redisson.getEvictionScheduler().remove(this.getRawName());
        }
    }
    
    @Override
    public boolean isClosed() {
        return this.closed.get();
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) {
        if (clazz.isAssignableFrom(this.getClass())) {
            return clazz.cast(this);
        }
        if (clazz == CacheAsync.class) {
            return (T)this;
        }
        if (clazz == CacheReactive.class) {
            return ReactiveProxyBuilder.create(((RedissonReactive)this.redisson.reactive()).getCommandExecutor(), this, (Class<T>)CacheReactive.class);
        }
        if (clazz == CacheRx.class) {
            return RxProxyBuilder.create(((RedissonRx)this.redisson.rxJava()).getCommandExecutor(), this, (Class<T>)CacheRx.class);
        }
        return null;
    }
    
    @Override
    public void registerCacheEntryListener(final CacheEntryListenerConfiguration<K, V> cacheEntryListenerConfiguration) {
        this.registerCacheEntryListener(cacheEntryListenerConfiguration, true);
    }
    
    void registerCacheEntryListener(final CacheEntryListenerConfiguration<K, V> cacheEntryListenerConfiguration, final boolean addToConfig) {
        if (this.osType == null) {
            final RFuture<Map<String, String>> serverFuture = this.commandExecutor.readAsync((String)null, StringCodec.INSTANCE, RedisCommands.INFO_SERVER, new Object[0]);
            final String os = (String)serverFuture.toCompletableFuture().join().get("os");
            if (os.contains("Windows")) {
                this.osType = BaseEventCodec.OSType.WINDOWS;
            }
            else if (os.contains("NONSTOP")) {
                this.osType = BaseEventCodec.OSType.HPNONSTOP;
            }
        }
        final Factory<CacheEntryListener<? super K, ? super V>> factory = cacheEntryListenerConfiguration.getCacheEntryListenerFactory();
        final CacheEntryListener<? super K, ? super V> listener = factory.create();
        final Factory<CacheEntryEventFilter<? super K, ? super V>> filterFactory = cacheEntryListenerConfiguration.getCacheEntryEventFilterFactory();
        CacheEntryEventFilter<? super K, ? super V> filter;
        if (filterFactory != null) {
            filter = filterFactory.create();
        }
        else {
            filter = null;
        }
        Map<Integer, String> values = new ConcurrentHashMap<Integer, String>();
        final Map<Integer, String> oldValues = this.listeners.putIfAbsent(cacheEntryListenerConfiguration, values);
        if (oldValues != null) {
            values = oldValues;
        }
        final boolean sync = cacheEntryListenerConfiguration.isSynchronous();
        if (CacheEntryRemovedListener.class.isAssignableFrom(listener.getClass())) {
            String channelName = this.getRemovedChannelName();
            if (sync) {
                channelName = this.getRemovedSyncChannelName();
            }
            final RTopic topic = this.redisson.getTopic(channelName, new JCacheEventCodec(this.codec, this.osType, sync));
            final int listenerId = topic.addListener(List.class, new MessageListener<List<Object>>() {
                @Override
                public void onMessage(final CharSequence channel, final List<Object> msg) {
                    final JCacheEntryEvent<K, V> event = new JCacheEntryEvent<K, V>(JCache.this, EventType.REMOVED, msg.get(0), msg.get(1), msg.get(1));
                    try {
                        if (filter == null || filter.evaluate(event)) {
                            final List<CacheEntryEvent<? extends K, ? extends V>> events = Collections.singletonList((CacheEntryEvent<? extends K, ? extends V>)event);
                            ((CacheEntryRemovedListener)listener).onRemoved(events);
                        }
                    }
                    finally {
                        JCache.this.sendSync(sync, msg);
                    }
                }
            });
            values.put(listenerId, channelName);
        }
        if (CacheEntryCreatedListener.class.isAssignableFrom(listener.getClass())) {
            String channelName = this.getCreatedChannelName();
            if (sync) {
                channelName = this.getCreatedSyncChannelName();
            }
            final RTopic topic = this.redisson.getTopic(channelName, new JCacheEventCodec(this.codec, this.osType, sync));
            final int listenerId = topic.addListener(List.class, new MessageListener<List<Object>>() {
                @Override
                public void onMessage(final CharSequence channel, final List<Object> msg) {
                    final JCacheEntryEvent<K, V> event = new JCacheEntryEvent<K, V>(JCache.this, EventType.CREATED, msg.get(0), msg.get(1));
                    try {
                        if (filter == null || filter.evaluate(event)) {
                            final List<CacheEntryEvent<? extends K, ? extends V>> events = Collections.singletonList((CacheEntryEvent<? extends K, ? extends V>)event);
                            ((CacheEntryCreatedListener)listener).onCreated(events);
                        }
                    }
                    finally {
                        JCache.this.sendSync(sync, msg);
                    }
                }
            });
            values.put(listenerId, channelName);
        }
        if (CacheEntryUpdatedListener.class.isAssignableFrom(listener.getClass())) {
            String channelName = this.getUpdatedChannelName();
            if (sync) {
                channelName = this.getUpdatedSyncChannelName();
            }
            if (cacheEntryListenerConfiguration.isOldValueRequired()) {
                this.incrementOldValueListenerCounter(this.getOldValueListenerCounter());
            }
            final RTopic topic = this.redisson.getTopic(channelName, new JCacheEventCodec(this.codec, this.osType, sync, true));
            final int listenerId = topic.addListener(List.class, new MessageListener<List<Object>>() {
                @Override
                public void onMessage(final CharSequence channel, final List<Object> msg) {
                    final JCacheEntryEvent<K, V> event = new JCacheEntryEvent<K, V>(JCache.this, EventType.UPDATED, msg.get(0), msg.get(1), msg.get(2));
                    try {
                        if (filter == null || filter.evaluate(event)) {
                            final List<CacheEntryEvent<? extends K, ? extends V>> events = Collections.singletonList((CacheEntryEvent<? extends K, ? extends V>)event);
                            ((CacheEntryUpdatedListener)listener).onUpdated(events);
                        }
                    }
                    finally {
                        JCache.this.sendSync(sync, msg);
                    }
                }
            });
            values.put(listenerId, channelName);
        }
        if (CacheEntryExpiredListener.class.isAssignableFrom(listener.getClass())) {
            final String channelName = this.getExpiredChannelName();
            final RTopic topic = this.redisson.getTopic(channelName, new JCacheEventCodec(this.codec, this.osType, false));
            final int listenerId = topic.addListener(List.class, new MessageListener<List<Object>>() {
                @Override
                public void onMessage(final CharSequence channel, final List<Object> msg) {
                    final JCacheEntryEvent<K, V> event = new JCacheEntryEvent<K, V>(JCache.this, EventType.EXPIRED, msg.get(0), msg.get(1), msg.get(1));
                    if (filter == null || filter.evaluate(event)) {
                        final List<CacheEntryEvent<? extends K, ? extends V>> events = Collections.singletonList((CacheEntryEvent<? extends K, ? extends V>)event);
                        ((CacheEntryExpiredListener)listener).onExpired(events);
                    }
                }
            });
            values.put(listenerId, channelName);
        }
        if (addToConfig) {
            this.config.addCacheEntryListenerConfiguration(cacheEntryListenerConfiguration);
        }
    }
    
    void sendSync(final boolean sync, final List<Object> msg) {
        if (sync) {
            final Object syncId = msg.get(msg.size() - 1);
            final RSemaphore semaphore = this.redisson.getSemaphore(this.getSyncName(syncId));
            semaphore.release();
        }
    }
    
    @Override
    public void deregisterCacheEntryListener(final CacheEntryListenerConfiguration<K, V> cacheEntryListenerConfiguration) {
        final Map<Integer, String> listenerIds = this.listeners.remove(cacheEntryListenerConfiguration);
        if (listenerIds != null) {
            for (final Map.Entry<Integer, String> entry : listenerIds.entrySet()) {
                this.redisson.getTopic(entry.getValue()).removeListener(entry.getKey());
            }
        }
        if (cacheEntryListenerConfiguration.isOldValueRequired()) {
            final CacheEntryListener<? super K, ? super V> listener = cacheEntryListenerConfiguration.getCacheEntryListenerFactory().create();
            if (CacheEntryUpdatedListener.class.isAssignableFrom(listener.getClass())) {
                this.decrementOldValueListenerCounter(this.getOldValueListenerCounter());
            }
        }
        this.config.removeCacheEntryListenerConfiguration(cacheEntryListenerConfiguration);
    }
    
    @Override
    public Iterator<Entry<K, V>> iterator() {
        this.checkNotClosed();
        return (Iterator<Entry<K, V>>)new RedissonBaseMapIterator<Entry<K, V>>() {
            @Override
            protected Entry<K, V> getValue(final Map.Entry<Object, Object> entry) {
                JCache.this.cacheManager.getStatBean(JCache.this).addHits(1L);
                final Long accessTimeout = JCache.this.getAccessTimeout();
                final JCacheEntry<K, V> je = new JCacheEntry<K, V>((K)entry.getKey(), (V)entry.getValue());
                if (accessTimeout == 0L) {
                    this.remove();
                }
                else if (accessTimeout != -1L) {
                    final String name = RedissonObject.this.getRawName(entry.getKey());
                    JCache.this.write(name, RedisCommands.ZADD_BOOL, JCache.this.getTimeoutSetName(name), accessTimeout, JCache.this.encodeMapKey(entry.getKey()));
                }
                return je;
            }
            
            @Override
            protected void remove(final Map.Entry<Object, Object> entry) {
                JCache.this.remove(entry.getKey());
            }
            
            @Override
            protected Object put(final Map.Entry<Object, Object> entry, final Object value) {
                throw new UnsupportedOperationException();
            }
            
            @Override
            protected ScanResult<Map.Entry<Object, Object>> iterator(final RedisClient client, final String nextIterPos) {
                return JCache.this.scanIterator(JCache.this.getRawName(), client, nextIterPos);
            }
        };
    }
}
