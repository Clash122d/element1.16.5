// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MapExpiredListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.MapNativeAllDecoder;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCacheNative;

public class RedissonMapCacheNative<K, V> extends RedissonMap<K, V> implements RMapCacheNative<K, V>
{
    public RedissonMapCacheNative(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson, final MapOptions<K, V> options, final WriteBehindService writeBehindService) {
        super(commandExecutor, name, redisson, options, writeBehindService);
    }
    
    public RedissonMapCacheNative(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        super(codec, commandExecutor, name);
    }
    
    public RedissonMapCacheNative(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson, final MapOptions<K, V> options, final WriteBehindService writeBehindService) {
        super(codec, commandExecutor, name, redisson, options, writeBehindService);
    }
    
    @Override
    public V put(final K key, final V value, final Duration ttl) {
        return this.get((RFuture<V>)this.putAsync(key, (V)value, ttl));
    }
    
    @Override
    public RFuture<V> putAsync(final K key, final V value, final Duration ttl) {
        this.checkKey(key);
        this.checkValue(value);
        if (ttl.toMillis() < 0L) {
            throw new IllegalArgumentException("ttl can't be negative");
        }
        if (ttl.toMillis() == 0L) {
            return this.putAsync(key, value);
        }
        RFuture<V> future = this.putOperationAsync(key, value, ttl);
        future = new CompletableFutureWrapper<V>(future);
        if (this.hasNoWriter()) {
            return future;
        }
        final MapWriterTask.Add listener = new MapWriterTask.Add(key, value);
        return this.mapWriterFuture(future, listener);
    }
    
    protected RFuture<V> putOperationAsync(final K key, final V value, final Duration ttl) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('hget', KEYS[1], ARGV[2]); redis.call('hset', KEYS[1], ARGV[2], ARGV[3]); redis.call('hpexpire', KEYS[1], ARGV[1], 'fields', 1, ARGV[2]); return currValue; ", (List<Object>)Collections.singletonList(name), ttl.toMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
    }
    
    @Override
    public boolean fastPut(final K key, final V value, final Duration ttl) {
        return this.get(this.fastPutAsync(key, value, ttl));
    }
    
    @Override
    public RFuture<Boolean> fastPutAsync(final K key, final V value, final Duration ttl) {
        this.checkKey(key);
        this.checkValue(value);
        if (ttl.toMillis() < 0L) {
            throw new IllegalArgumentException("ttl can't be negative");
        }
        if (ttl.toMillis() == 0L) {
            return this.fastPutAsync(key, value);
        }
        RFuture<Boolean> future = this.fastPutOperationAsync(key, value, ttl);
        future = new CompletableFutureWrapper<Boolean>(future);
        if (this.hasNoWriter()) {
            return future;
        }
        return this.mapWriterFuture(future, new MapWriterTask.Add(key, value));
    }
    
    protected RFuture<Boolean> fastPutOperationAsync(final K key, final V value, final Duration ttl) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local added = redis.call('hset', KEYS[1], ARGV[2], ARGV[3]); redis.call('hpexpire', KEYS[1], ARGV[1], 'fields', 1, ARGV[2]); return added;", (List<Object>)Collections.singletonList(name), ttl.toMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
    }
    
    @Override
    public V putIfAbsent(final K key, final V value, final Duration ttl) {
        return this.get((RFuture<V>)this.putIfAbsentAsync(key, (V)value, ttl));
    }
    
    @Override
    public RFuture<V> putIfAbsentAsync(final K key, final V value, final Duration ttl) {
        this.checkKey(key);
        this.checkValue(value);
        if (ttl.toMillis() < 0L) {
            throw new IllegalArgumentException("ttl can't be negative");
        }
        if (ttl.toMillis() == 0L) {
            return this.putIfAbsentAsync(key, value);
        }
        RFuture<V> future = this.putIfAbsentOperationAsync(key, value, ttl);
        future = new CompletableFutureWrapper<V>(future);
        if (this.hasNoWriter()) {
            return future;
        }
        final MapWriterTask.Add task = new MapWriterTask.Add(key, value);
        return this.mapWriterFuture(future, (MapWriterTask)task, r -> r == null);
    }
    
    protected RFuture<V> putIfAbsentOperationAsync(final K key, final V value, final Duration ttl) {
        final String name = this.getRawName(key);
        if (value == null) {
            return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local currValue = redis.call('hget', KEYS[1], ARGV[1]); if currValue ~= false then return currValue;end;redis.call('hdel', KEYS[1], ARGV[1]); return nil; ", (List<Object>)Collections.singletonList(name), this.encodeMapKey(key));
        }
        return this.commandExecutor.evalWriteAsync(name, this.codec, RedisCommands.EVAL_MAP_VALUE, "local currValue = redis.call('hget', KEYS[1], ARGV[2]); if currValue ~= false then return currValue;end;redis.call('hset', KEYS[1], ARGV[2], ARGV[3]); redis.call('hpexpire', KEYS[1], ARGV[1], 'fields', 1, ARGV[2]); return nil; ", (List<Object>)Collections.singletonList(name), ttl.toMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
    }
    
    @Override
    public boolean fastPutIfAbsent(final K key, final V value, final Duration ttl) {
        return this.get(this.fastPutIfAbsentAsync(key, value, ttl));
    }
    
    @Override
    public RFuture<Boolean> fastPutIfAbsentAsync(final K key, final V value, final Duration ttl) {
        this.checkKey(key);
        this.checkValue(value);
        if (ttl.toMillis() < 0L) {
            throw new IllegalArgumentException("ttl can't be negative");
        }
        if (ttl.toMillis() == 0L) {
            return this.fastPutIfAbsentAsync(key, value);
        }
        RFuture<Boolean> future = this.fastPutIfAbsentOperationAsync(key, value, ttl);
        future = new CompletableFutureWrapper<Boolean>(future);
        if (this.hasNoWriter()) {
            return future;
        }
        final MapWriterTask.Add task = new MapWriterTask.Add(key, value);
        return this.mapWriterFuture(future, task, Function.identity());
    }
    
    protected RFuture<Boolean> fastPutIfAbsentOperationAsync(final K key, final V value, final Duration ttl) {
        final String name = this.getRawName(key);
        if (value == null) {
            return this.commandExecutor.evalWriteAsync(name, StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('hget', KEYS[1], ARGV[1]); if currValue ~= false then return 0;end;redis.call('hdel', KEYS[1], ARGV[1]); return 1; ", (List<Object>)Collections.singletonList(name), this.encodeMapKey(key));
        }
        return this.commandExecutor.evalWriteAsync(name, StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('hget', KEYS[1], ARGV[2]); if currValue ~= false then return 0;end;redis.call('hset', KEYS[1], ARGV[2], ARGV[3]); redis.call('hpexpire', KEYS[1], ARGV[1], 'fields', 1, ARGV[2]); return 1; ", (List<Object>)Collections.singletonList(name), ttl.toMillis(), this.encodeMapKey(key), this.encodeMapValue(value));
    }
    
    @Override
    public long remainTimeToLive(final K key) {
        return this.get(this.remainTimeToLiveAsync(key));
    }
    
    @Override
    public RFuture<Long> remainTimeToLiveAsync(final K key) {
        this.checkKey(key);
        final String name = this.getRawName(key);
        return this.commandExecutor.readAsync(name, StringCodec.INSTANCE, RedisCommands.HPTTL, name, "FIELDS", 1, this.encodeMapKey(key));
    }
    
    @Override
    public Map<K, Long> remainTimeToLive(final Set<K> keys) {
        return this.get(this.remainTimeToLiveAsync(keys));
    }
    
    @Override
    public RFuture<Map<K, Long>> remainTimeToLiveAsync(final Set<K> keys) {
        final List<Object> plainKeys = new ArrayList<Object>(keys);
        final List<Object> params = new ArrayList<Object>(keys.size() + 1);
        params.add(this.getRawName());
        params.add("FIELDS");
        params.add(plainKeys.size());
        this.encodeMapKeys(params, plainKeys);
        final RedisCommand<Map<Object, Object>> command = new RedisCommand<Map<Object, Object>>("HPTTL", new MapNativeAllDecoder(plainKeys, Long.class));
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, command, params.toArray());
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> map, final Duration ttl) {
        this.get(this.putAllAsync(map, ttl));
    }
    
    @Override
    public RFuture<Void> putAllAsync(final Map<? extends K, ? extends V> map, final Duration ttl) {
        if (map.isEmpty()) {
            return new CompletableFutureWrapper<Void>((Void)null);
        }
        final RFuture<Void> future = this.putAllOperationAsync(map, ttl);
        if (this.hasNoWriter()) {
            return future;
        }
        final MapWriterTask listener = new MapWriterTask.Add(map);
        return this.mapWriterFuture(future, listener);
    }
    
    protected RFuture<Void> putAllOperationAsync(final Map<? extends K, ? extends V> map, final Duration ttl) {
        final List<Object> args = new ArrayList<Object>();
        args.add(ttl.toMillis());
        this.encodeMapKeys(args, map);
        return this.commandExecutor.evalWriteAsync(this.name, StringCodec.INSTANCE, RedisCommands.EVAL_VOID, "for i = 2, #ARGV, 2 do redis.call('hset', KEYS[1], ARGV[i], ARGV[i + 1]); redis.call('hpexpire', KEYS[1], ARGV[1], 'fields', 1, ARGV[i]); end; ", (List<Object>)Collections.singletonList(this.name), args.toArray());
    }
    
    @Override
    public boolean expireEntry(final K key, final Duration ttl) {
        return this.get(this.expireEntryAsync(key, ttl));
    }
    
    @Override
    public RFuture<Boolean> expireEntryAsync(final K key, final Duration ttl) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local expireSet = redis.call('hpexpire', KEYS[1], ARGV[1], 'fields', 1, ARGV[2]); if #expireSet > 0 and expireSet[1] >= 1 then return 1;end; return 0; ", Arrays.asList(name), ttl.toMillis(), this.encodeMapKey(key));
    }
    
    @Override
    public boolean expireEntryIfNotSet(final K key, final Duration ttl) {
        return this.get(this.expireEntryIfNotSetAsync(key, ttl));
    }
    
    @Override
    public RFuture<Boolean> expireEntryIfNotSetAsync(final K key, final Duration ttl) {
        return this.expireEntryAsync("NX", key, ttl);
    }
    
    private RFuture<Boolean> expireEntryAsync(final String param, final K key, final Duration ttl) {
        final String name = this.getRawName(key);
        return this.commandExecutor.evalWriteAsync(name, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local expireSet = redis.call('hpexpire', KEYS[1], ARGV[1], ARGV[3], 'fields', 1, ARGV[2]); if #expireSet > 0 and expireSet[1] >= 1 then return 1;end; return 0; ", Arrays.asList(name), ttl.toMillis(), this.encodeMapKey(key), param);
    }
    
    @Override
    public int expireEntries(final Set<K> keys, final Duration ttl) {
        return this.get(this.expireEntriesAsync(keys, ttl));
    }
    
    @Override
    public RFuture<Integer> expireEntriesAsync(final Set<K> keys, final Duration ttl) {
        final List<Object> args = new ArrayList<Object>();
        args.add(ttl.toMillis());
        this.encodeMapKeys(args, keys);
        return this.commandExecutor.evalWriteAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local result = 0;for j = 2, #ARGV, 1 do local expireSet = redis.call('hpexpire', KEYS[1], ARGV[1], 'fields', 1, ARGV[j]); if #expireSet > 0 and expireSet[1] >= 1 then result = result + 1;end; end; return result; ", Arrays.asList(this.name), args.toArray());
    }
    
    @Override
    public int expireEntriesIfNotSet(final Set<K> keys, final Duration ttl) {
        return this.get(this.expireEntriesIfNotSetAsync(keys, ttl));
    }
    
    @Override
    public RFuture<Integer> expireEntriesIfNotSetAsync(final Set<K> keys, final Duration ttl) {
        return this.expireEntriesAsync("NX", keys, ttl);
    }
    
    private RFuture<Integer> expireEntriesAsync(final String param, final Set<K> keys, final Duration ttl) {
        final List<Object> args = new ArrayList<Object>();
        args.add(param);
        args.add(ttl.toMillis());
        this.encodeMapKeys(args, keys);
        return this.commandExecutor.evalWriteAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local result = 0;for j = 3, #ARGV, 1 do local expireSet = redis.call('hpexpire', KEYS[1], ARGV[2], ARGV[1], 'fields', 1, ARGV[j]); if #expireSet > 0 and expireSet[1] >= 1 then result = result + 1;end; end; return result; ", Arrays.asList(this.name), args.toArray());
    }
    
    @Override
    public boolean expireEntryIfGreater(final K key, final Duration ttl) {
        return this.get(this.expireEntryIfGreaterAsync(key, ttl));
    }
    
    @Override
    public boolean expireEntryIfLess(final K key, final Duration ttl) {
        return this.get(this.expireEntryIfLessAsync(key, ttl));
    }
    
    @Override
    public int expireEntriesIfGreater(final Set<K> keys, final Duration ttl) {
        return this.get(this.expireEntriesIfGreaterAsync(keys, ttl));
    }
    
    @Override
    public int expireEntriesIfLess(final Set<K> keys, final Duration ttl) {
        return this.get(this.expireEntriesIfLessAsync(keys, ttl));
    }
    
    @Override
    public RFuture<Boolean> expireEntryIfGreaterAsync(final K key, final Duration ttl) {
        return this.expireEntryAsync("GT", key, ttl);
    }
    
    @Override
    public RFuture<Boolean> expireEntryIfLessAsync(final K key, final Duration ttl) {
        return this.expireEntryAsync("LT", key, ttl);
    }
    
    @Override
    public RFuture<Integer> expireEntriesIfGreaterAsync(final Set<K> keys, final Duration ttl) {
        return this.expireEntriesAsync("GT", keys, ttl);
    }
    
    @Override
    public RFuture<Integer> expireEntriesIfLessAsync(final Set<K> keys, final Duration ttl) {
        return this.expireEntriesAsync("LT", keys, ttl);
    }
    
    @Override
    public Boolean clearExpire(final K key) {
        return this.get(this.clearExpireAsync(key));
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync(final K key) {
        final String name = this.getRawName(key);
        return this.commandExecutor.writeAsync(name, LongCodec.INSTANCE, RedisCommands.HPERSIST, name, "FIELDS", 1, this.encodeMapKey(key));
    }
    
    @Override
    public Map<K, Boolean> clearExpire(final Set<K> keys) {
        return this.get(this.clearExpireAsync(keys));
    }
    
    @Override
    public RFuture<Map<K, Boolean>> clearExpireAsync(final Set<K> keys) {
        final List<Object> plainKeys = new ArrayList<Object>(keys);
        final List<Object> params = new ArrayList<Object>(keys.size() + 1);
        params.add(this.getRawName());
        params.add("FIELDS");
        params.add(plainKeys.size());
        this.encodeMapKeys(params, plainKeys);
        final RedisCommand<Map<Object, Object>> command = new RedisCommand<Map<Object, Object>>("HPERSIST", new MapNativeAllDecoder(plainKeys, Boolean.class));
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, command, params.toArray());
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof MapExpiredListener) {
            return this.addListener("__keyevent@*:hexpired", (MapExpiredListener)listener, MapExpiredListener::onExpired);
        }
        return super.addListener(listener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof MapExpiredListener) {
            return this.addListenerAsync("__keyevent@*:hexpired", (MapExpiredListener)listener, MapExpiredListener::onExpired);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeListener(listenerId, "__keyevent@*:hexpired");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        return this.removeListenerAsync(super.removeListenerAsync(listenerId), listenerId, "__keyevent@*:hexpired");
    }
}
