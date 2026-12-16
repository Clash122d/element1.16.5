// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.IntegerReplayConvertor;
import java.util.concurrent.TimeUnit;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRingBuffer;

public class RedissonRingBuffer<V> extends RedissonQueue<V> implements RRingBuffer<V>
{
    private static final RedisStrictCommand<Integer> GET_INTEGER;
    private final String settingsName;
    
    public RedissonRingBuffer(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name, redisson);
        this.settingsName = RedissonObject.prefixName("redisson_rb", this.getRawName());
    }
    
    public RedissonRingBuffer(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name, redisson);
        this.settingsName = RedissonObject.prefixName("redisson_rb", this.getRawName());
    }
    
    @Override
    public RFuture<Boolean> trySetCapacityAsync(final int capacity) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.SETNX, this.settingsName, capacity);
    }
    
    @Override
    public boolean trySetCapacity(final int capacity) {
        return this.get(this.trySetCapacityAsync(capacity));
    }
    
    @Override
    public RFuture<Void> setCapacityAsync(final int capacity) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_VOID, "redis.call('set', KEYS[2], ARGV[1]); local len = redis.call('llen', KEYS[1]); if len > tonumber(ARGV[1]) then redis.call('ltrim', KEYS[1], len - tonumber(ARGV[1]), -1); end; ", Arrays.asList(this.getRawName(), this.settingsName), capacity);
    }
    
    @Override
    public void setCapacity(final int capacity) {
        this.get(this.setCapacityAsync(capacity));
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V e) {
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local limit = redis.call('get', KEYS[2]); assert(limit ~= false, 'RingBuffer capacity is not defined'); local size = redis.call('rpush', KEYS[1], ARGV[1]); if size > tonumber(limit) then redis.call('lpop', KEYS[1]); end; return 1; ", Arrays.asList(this.getRawName(), this.settingsName), this.encode(e));
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final List<Object> args = new ArrayList<Object>(c.size());
        this.encode(args, c);
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local limit = redis.call('get', KEYS[2]); assert(limit ~= false, 'RingBuffer capacity is not defined'); local size = 0; for i=1, #ARGV,5000 do size = redis.call('rpush', KEYS[1], unpack(ARGV, i, math.min(i+4999, #ARGV))); end; local extraSize = size - tonumber(limit); if extraSize > 0 then redis.call('ltrim', KEYS[1], extraSize, -1); end; return 1; ", Arrays.asList(this.getRawName(), this.settingsName), args.toArray());
    }
    
    @Override
    public int remainingCapacity() {
        return this.get(this.remainingCapacityAsync());
    }
    
    @Override
    public RFuture<Integer> remainingCapacityAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local limit = redis.call('get', KEYS[2]); assert(limit ~= false, 'RingBuffer capacity is not defined'); local size = redis.call('llen', KEYS[1]); return math.max(tonumber(limit) - size, 0); ", Arrays.asList(this.getRawName(), this.settingsName), new Object[0]);
    }
    
    @Override
    public RFuture<Integer> capacityAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedissonRingBuffer.GET_INTEGER, this.settingsName);
    }
    
    @Override
    public int capacity() {
        return this.get(this.capacityAsync());
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.settingsName);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.getRawName(), this.settingsName);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.settingsName);
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.settingsName);
    }
    
    static {
        GET_INTEGER = new RedisStrictCommand<Integer>("GET", new IntegerReplayConvertor(0));
    }
}
