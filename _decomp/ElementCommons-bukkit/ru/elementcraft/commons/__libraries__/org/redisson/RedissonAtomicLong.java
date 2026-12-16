// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.IncrByListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicLong;

public class RedissonAtomicLong extends RedissonExpirable implements RAtomicLong
{
    public RedissonAtomicLong(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
    }
    
    @Override
    public long addAndGet(final long delta) {
        return this.get(this.addAndGetAsync(delta));
    }
    
    @Override
    public RFuture<Long> addAndGetAsync(final long delta) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.INCRBY, this.getRawName(), delta);
    }
    
    @Override
    public boolean compareAndSet(final long expect, final long update) {
        return this.get(this.compareAndSetAsync(expect, update));
    }
    
    @Override
    public RFuture<Boolean> compareAndSetAsync(final long expect, final long update) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('get', KEYS[1]); if currValue == ARGV[1] or (tonumber(ARGV[1]) == 0 and currValue == false) then redis.call('set', KEYS[1], ARGV[2]); return 1 else return 0 end", (List<Object>)Collections.singletonList(this.getRawName()), expect, update);
    }
    
    @Override
    public long getAndDelete() {
        return this.get(this.getAndDeleteAsync());
    }
    
    @Override
    public RFuture<Long> getAndDeleteAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_LONG_SAFE, "local currValue = redis.call('get', KEYS[1]); redis.call('del', KEYS[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    public long decrementAndGet() {
        return this.get(this.decrementAndGetAsync());
    }
    
    @Override
    public RFuture<Long> decrementAndGetAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.DECR, this.getRawName());
    }
    
    @Override
    public long get() {
        return this.get(this.getAsync());
    }
    
    @Override
    public RFuture<Long> getAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.GET_LONG, this.getRawName());
    }
    
    @Override
    public long getAndAdd(final long delta) {
        return this.get(this.getAndAddAsync(delta));
    }
    
    @Override
    public RFuture<Long> getAndAddAsync(final long delta) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, new RedisStrictCommand<Object>("INCRBY", (Convertor<Object>)new Convertor<Long>() {
            @Override
            public Long convert(final Object obj) {
                return (long)obj - delta;
            }
        }), this.getRawName(), delta);
    }
    
    @Override
    public long getAndSet(final long newValue) {
        return this.get(this.getAndSetAsync(newValue));
    }
    
    @Override
    public RFuture<Long> getAndSetAsync(final long newValue) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GETSET_LONG, this.getRawName(), newValue);
    }
    
    @Override
    public long incrementAndGet() {
        return this.get(this.incrementAndGetAsync());
    }
    
    @Override
    public RFuture<Long> incrementAndGetAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.INCR, this.getRawName());
    }
    
    @Override
    public long getAndIncrement() {
        return this.getAndAdd(1L);
    }
    
    @Override
    public RFuture<Long> getAndIncrementAsync() {
        return this.getAndAddAsync(1L);
    }
    
    @Override
    public long getAndDecrement() {
        return this.getAndAdd(-1L);
    }
    
    @Override
    public RFuture<Long> getAndDecrementAsync() {
        return this.getAndAddAsync(-1L);
    }
    
    @Override
    public void set(final long newValue) {
        this.get(this.setAsync(newValue));
    }
    
    @Override
    public RFuture<Void> setAsync(final long newValue) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.SET, this.getRawName(), newValue);
    }
    
    @Override
    public boolean setIfLess(final long less, final long value) {
        return this.get(this.setIfLessAsync(less, value));
    }
    
    @Override
    public RFuture<Boolean> setIfLessAsync(final long less, final long value) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('get', KEYS[1]); currValue = currValue == false and 0 or tonumber(currValue);if currValue < tonumber(ARGV[1]) then redis.call('set', KEYS[1], ARGV[2]); return 1;end; return 0;", (List<Object>)Collections.singletonList(this.getRawName()), less, value);
    }
    
    @Override
    public boolean setIfGreater(final long greater, final long value) {
        return this.get(this.setIfGreaterAsync(greater, value));
    }
    
    @Override
    public RFuture<Boolean> setIfGreaterAsync(final long greater, final long value) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('get', KEYS[1]); currValue = currValue == false and 0 or tonumber(currValue);if currValue > tonumber(ARGV[1]) then redis.call('set', KEYS[1], ARGV[2]); return 1;end; return 0;", (List<Object>)Collections.singletonList(this.getRawName()), greater, value);
    }
    
    @Override
    public String toString() {
        return Long.toString(this.get());
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof IncrByListener) {
            return this.addListener("__keyevent@*:incrby", (IncrByListener)listener, IncrByListener::onChange);
        }
        return super.addListener(listener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof IncrByListener) {
            return this.addListenerAsync("__keyevent@*:incrby", (IncrByListener)listener, IncrByListener::onChange);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeListener(listenerId, "__keyevent@*:incrby");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        return this.removeListenerAsync(listenerId, "__keyevent@*:incrby");
    }
}
