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
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.DoubleCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import java.util.List;
import java.util.Collections;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicDouble;

public class RedissonAtomicDouble extends RedissonExpirable implements RAtomicDouble
{
    public RedissonAtomicDouble(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
    }
    
    @Override
    public double addAndGet(final double delta) {
        return this.get(this.addAndGetAsync(delta));
    }
    
    @Override
    public RFuture<Double> addAndGetAsync(final double delta) {
        if (delta == 0.0) {
            return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.INCRBYFLOAT, this.getRawName(), 0);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.INCRBYFLOAT, this.getRawName(), BigDecimal.valueOf(delta).toPlainString());
    }
    
    @Override
    public boolean compareAndSet(final double expect, final double update) {
        return this.get(this.compareAndSetAsync(expect, update));
    }
    
    @Override
    public RFuture<Boolean> compareAndSetAsync(final double expect, final double update) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('get', KEYS[1]);if (value == false and tonumber(ARGV[1]) == 0) or (tonumber(value) == tonumber(ARGV[1])) then redis.call('set', KEYS[1], ARGV[2]); return 1 else return 0 end", (List<Object>)Collections.singletonList(this.getRawName()), BigDecimal.valueOf(expect).toPlainString(), BigDecimal.valueOf(update).toPlainString());
    }
    
    @Override
    public double decrementAndGet() {
        return this.get(this.decrementAndGetAsync());
    }
    
    @Override
    public RFuture<Double> decrementAndGetAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.INCRBYFLOAT, this.getRawName(), -1);
    }
    
    @Override
    public double get() {
        return this.get(this.getAsync());
    }
    
    @Override
    public double getAndDelete() {
        return this.get(this.getAndDeleteAsync());
    }
    
    @Override
    public RFuture<Double> getAndDeleteAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_DOUBLE, "local currValue = redis.call('get', KEYS[1]); redis.call('del', KEYS[1]); return currValue; ", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    public RFuture<Double> getAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.GET_DOUBLE, this.getRawName());
    }
    
    @Override
    public double getAndAdd(final double delta) {
        return this.get(this.getAndAddAsync(delta));
    }
    
    @Override
    public RFuture<Double> getAndAddAsync(final double delta) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, new RedisStrictCommand<Object>("INCRBYFLOAT", (Convertor<Object>)new Convertor<Double>() {
            @Override
            public Double convert(final Object obj) {
                return Double.valueOf(obj.toString()) - delta;
            }
        }), this.getRawName(), BigDecimal.valueOf(delta).toPlainString());
    }
    
    @Override
    public double getAndSet(final double newValue) {
        return this.get(this.getAndSetAsync(newValue));
    }
    
    @Override
    public RFuture<Double> getAndSetAsync(final double newValue) {
        return this.commandExecutor.writeAsync(this.getRawName(), DoubleCodec.INSTANCE, RedisCommands.GETSET_DOUBLE, this.getRawName(), BigDecimal.valueOf(newValue).toPlainString());
    }
    
    @Override
    public double incrementAndGet() {
        return this.get(this.incrementAndGetAsync());
    }
    
    @Override
    public RFuture<Double> incrementAndGetAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.INCRBYFLOAT, this.getRawName(), 1);
    }
    
    @Override
    public double getAndIncrement() {
        return this.getAndAdd(1.0);
    }
    
    @Override
    public RFuture<Double> getAndIncrementAsync() {
        return this.getAndAddAsync(1.0);
    }
    
    @Override
    public double getAndDecrement() {
        return this.getAndAdd(-1.0);
    }
    
    @Override
    public RFuture<Double> getAndDecrementAsync() {
        return this.getAndAddAsync(-1.0);
    }
    
    @Override
    public void set(final double newValue) {
        this.get(this.setAsync(newValue));
    }
    
    @Override
    public RFuture<Void> setAsync(final double newValue) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.SET, this.getRawName(), BigDecimal.valueOf(newValue).toPlainString());
    }
    
    @Override
    public boolean setIfLess(final double less, final double value) {
        return this.get(this.setIfLessAsync(less, value));
    }
    
    @Override
    public RFuture<Boolean> setIfLessAsync(final double less, final double value) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('get', KEYS[1]); currValue = currValue == false and 0 or tonumber(currValue);if currValue < tonumber(ARGV[1]) then redis.call('set', KEYS[1], ARGV[2]); return 1;end; return 0;", (List<Object>)Collections.singletonList(this.getRawName()), less, value);
    }
    
    @Override
    public boolean setIfGreater(final double greater, final double value) {
        return this.get(this.setIfGreaterAsync(greater, value));
    }
    
    @Override
    public RFuture<Boolean> setIfGreaterAsync(final double greater, final double value) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local currValue = redis.call('get', KEYS[1]); currValue = currValue == false and 0 or tonumber(currValue);if currValue > tonumber(ARGV[1]) then redis.call('set', KEYS[1], ARGV[2]); return 1;end; return 0;", (List<Object>)Collections.singletonList(this.getRawName()), greater, value);
    }
    
    @Override
    public String toString() {
        return Double.toString(this.get());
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
