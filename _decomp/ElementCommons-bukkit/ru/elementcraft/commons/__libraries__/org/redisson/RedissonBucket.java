// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.SetObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBucket;

public class RedissonBucket<V> extends RedissonExpirable implements RBucket<V>
{
    public RedissonBucket(final CommandAsyncExecutor connectionManager, final String name) {
        super(connectionManager, name);
    }
    
    public RedissonBucket(final Codec codec, final CommandAsyncExecutor connectionManager, final String name) {
        super(codec, connectionManager, name);
    }
    
    public RedissonBucket(final String name, final Codec codec, final CommandAsyncExecutor connectionManager) {
        super(codec, connectionManager, name);
        this.name = name;
    }
    
    @Override
    public boolean compareAndSet(final V expect, final V update) {
        return this.get(this.compareAndSetAsync(expect, update));
    }
    
    @Override
    public RFuture<Boolean> compareAndSetAsync(final V expect, final V update) {
        if (expect == null && update == null) {
            return this.trySetAsync(null);
        }
        if (expect == null) {
            return this.trySetAsync(update);
        }
        if (update == null) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "if redis.call('get', KEYS[1]) == ARGV[1] then redis.call('del', KEYS[1]); return 1 else return 0 end", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(expect));
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "if redis.call('get', KEYS[1]) == ARGV[1] then redis.call('set', KEYS[1], ARGV[2]); return 1 else return 0 end", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(expect), this.encode(update));
    }
    
    @Override
    public V getAndSet(final V newValue) {
        return this.get((RFuture<V>)this.getAndSetAsync((V)newValue));
    }
    
    @Override
    public RFuture<V> getAndSetAsync(final V newValue) {
        if (newValue == null) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('get', KEYS[1]); redis.call('del', KEYS[1]); return v", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GETSET, this.getRawName(), this.encode(newValue));
    }
    
    @Override
    public V getAndExpire(final Instant time) {
        return this.get(this.getAndExpireAsync(time));
    }
    
    @Override
    public RFuture<V> getAndExpireAsync(final Instant time) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GETEX, this.getRawName(), "PXAT", time.toEpochMilli());
    }
    
    @Override
    public V getAndExpire(final Duration duration) {
        return this.get(this.getAndExpireAsync(duration));
    }
    
    @Override
    public RFuture<V> getAndExpireAsync(final Duration duration) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GETEX, this.getRawName(), "PX", duration.toMillis());
    }
    
    @Override
    public V getAndClearExpire() {
        return this.get(this.getAndClearExpireAsync());
    }
    
    @Override
    public RFuture<V> getAndClearExpireAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GETEX, this.getRawName(), "PERSIST");
    }
    
    @Override
    public V get() {
        return this.get(this.getAsync());
    }
    
    @Override
    public RFuture<V> getAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.GET, this.getRawName());
    }
    
    @Override
    public V getAndDelete() {
        return this.get(this.getAndDeleteAsync());
    }
    
    @Override
    public RFuture<V> getAndDeleteAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('get', KEYS[1]); redis.call('del', KEYS[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    public long size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Long> sizeAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.STRLEN, this.getRawName());
    }
    
    @Override
    public void set(final V value) {
        this.get(this.setAsync(value));
    }
    
    @Override
    public RFuture<Void> setAsync(final V value) {
        if (value == null) {
            return this.commandExecutor.writeAsync(this.getRawName(), RedisCommands.DEL_VOID, this.getRawName());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SET, this.getRawName(), this.encode(value));
    }
    
    @Override
    public void set(final V value, final long timeToLive, final TimeUnit timeUnit) {
        this.get(this.setAsync(value, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Void> setAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        if (value == null) {
            return this.commandExecutor.writeAsync(this.getRawName(), RedisCommands.DEL_VOID, this.getRawName());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.PSETEX, this.getRawName(), timeUnit.toMillis(timeToLive), this.encode(value));
    }
    
    @Override
    public void set(final V value, final Duration duration) {
        this.get(this.setAsync(value, duration));
    }
    
    @Override
    public RFuture<Void> setAsync(final V value, final Duration duration) {
        if (value == null) {
            return this.commandExecutor.writeAsync(this.getRawName(), RedisCommands.DEL_VOID, this.getRawName());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.PSETEX, this.getRawName(), duration.toMillis(), this.encode(value));
    }
    
    @Override
    public RFuture<Boolean> trySetAsync(final V value) {
        if (value == null) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.NOT_EXISTS, this.getRawName());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SETNX, this.getRawName(), this.encode(value));
    }
    
    @Override
    public RFuture<Boolean> trySetAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        if (value == null) {
            throw new IllegalArgumentException("Value can't be null");
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SET_BOOLEAN, this.getRawName(), this.encode(value), "PX", timeUnit.toMillis(timeToLive), "NX");
    }
    
    @Override
    public boolean trySet(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.get(this.trySetAsync(value, timeToLive, timeUnit));
    }
    
    @Override
    public boolean trySet(final V value) {
        return this.get(this.trySetAsync(value));
    }
    
    @Override
    public boolean setIfAbsent(final V value) {
        return this.get(this.setIfAbsentAsync(value));
    }
    
    @Override
    public boolean setIfAbsent(final V value, final Duration duration) {
        return this.get(this.setIfAbsentAsync(value, duration));
    }
    
    @Override
    public RFuture<Boolean> setIfAbsentAsync(final V value) {
        if (value == null) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.NOT_EXISTS, this.getRawName());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SETNX, this.getRawName(), this.encode(value));
    }
    
    @Override
    public RFuture<Boolean> setIfAbsentAsync(final V value, final Duration duration) {
        if (value == null) {
            throw new IllegalArgumentException("Value can't be null");
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SET_BOOLEAN, this.getRawName(), this.encode(value), "PX", duration.toMillis(), "NX");
    }
    
    @Override
    public boolean setIfExists(final V value) {
        return this.get(this.setIfExistsAsync(value));
    }
    
    @Override
    public RFuture<Boolean> setIfExistsAsync(final V value) {
        if (value == null) {
            return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('get', KEYS[1]); if currValue ~= false then redis.call('del', KEYS[1]); return 1;end;return 0; ", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SET_BOOLEAN, this.getRawName(), this.encode(value), "XX");
    }
    
    @Override
    public void setAndKeepTTL(final V value) {
        this.get(this.setAndKeepTTLAsync(value));
    }
    
    @Override
    public RFuture<Void> setAndKeepTTLAsync(final V value) {
        if (value == null) {
            return this.commandExecutor.writeAsync(this.getRawName(), RedisCommands.DEL_VOID, this.getRawName());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SET, this.getRawName(), this.encode(value), "KEEPTTL");
    }
    
    @Override
    public boolean setIfExists(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.get(this.setIfExistsAsync(value, timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Boolean> setIfExistsAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        if (value == null) {
            throw new IllegalArgumentException("Value can't be null");
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SET_BOOLEAN, this.getRawName(), this.encode(value), "PX", timeUnit.toMillis(timeToLive), "XX");
    }
    
    @Override
    public boolean setIfExists(final V value, final Duration duration) {
        return this.get(this.setIfExistsAsync(value, duration));
    }
    
    @Override
    public RFuture<Boolean> setIfExistsAsync(final V value, final Duration duration) {
        if (value == null) {
            throw new IllegalArgumentException("Value can't be null");
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.SET_BOOLEAN, this.getRawName(), this.encode(value), "PX", duration.toMillis(), "XX");
    }
    
    @Override
    public V getAndSet(final V value, final Duration duration) {
        return this.get((RFuture<V>)this.getAndSetAsync((V)value, duration));
    }
    
    @Override
    public RFuture<V> getAndSetAsync(final V value, final Duration duration) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('get', KEYS[1]); redis.call('psetex', KEYS[1], ARGV[2], ARGV[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), duration.toMillis());
    }
    
    @Override
    public RFuture<V> getAndSetAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local currValue = redis.call('get', KEYS[1]); redis.call('psetex', KEYS[1], ARGV[2], ARGV[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(value), timeUnit.toMillis(timeToLive));
    }
    
    @Override
    public V getAndSet(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.get((RFuture<V>)this.getAndSetAsync((V)value, timeToLive, timeUnit));
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof SetObjectListener) {
            return this.addListener("__keyevent@*:set", (SetObjectListener)listener, SetObjectListener::onSet);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListener((TrackingListener)listener);
        }
        return super.addListener(listener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof SetObjectListener) {
            return this.addListenerAsync("__keyevent@*:set", (SetObjectListener)listener, SetObjectListener::onSet);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListenerAsync((TrackingListener)listener);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeTrackingListener(listenerId);
        this.removeListener(listenerId, "__keyevent@*:set");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        final RFuture<Void> f1 = this.removeTrackingListenerAsync(listenerId);
        final RFuture<Void> f2 = this.removeListenerAsync(listenerId, "__keyevent@*:set");
        return new CompletableFutureWrapper<Void>(CompletableFuture.allOf(f1.toCompletableFuture(), f2.toCompletableFuture()));
    }
    
    @Override
    public V findCommon(final String name) {
        return this.get(this.findCommonAsync(name));
    }
    
    @Override
    public RFuture<V> findCommonAsync(final String name) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LCS, this.getRawName(), this.mapName(name), "MINMATCHLEN", 30);
    }
    
    @Override
    public long findCommonLength(final String name) {
        return this.get(this.findCommonLengthAsync(name));
    }
    
    @Override
    public RFuture<Long> findCommonLengthAsync(final String name) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LCS, this.getRawName(), this.mapName(name), "LEN");
    }
}
