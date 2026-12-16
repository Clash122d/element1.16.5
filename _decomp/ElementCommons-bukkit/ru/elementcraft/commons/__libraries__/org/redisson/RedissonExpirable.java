// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Date;
import java.time.Duration;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExpirable;

abstract class RedissonExpirable extends RedissonObject implements RExpirable
{
    RedissonExpirable(final CommandAsyncExecutor commandAsyncExecutor, final String name) {
        super(commandAsyncExecutor, name);
    }
    
    RedissonExpirable(final Codec codec, final CommandAsyncExecutor commandAsyncExecutor, final String name) {
        super(codec, commandAsyncExecutor, name);
    }
    
    @Override
    public boolean expire(final long timeToLive, final TimeUnit timeUnit) {
        return this.get(this.expireAsync(timeToLive, timeUnit));
    }
    
    @Override
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit) {
        return this.expireAsync(timeToLive, timeUnit, "", this.getRawName());
    }
    
    @Override
    public boolean expireAt(final long timestamp) {
        return this.commandExecutor.get(this.expireAtAsync(timestamp));
    }
    
    @Override
    public RFuture<Boolean> expireAtAsync(final long timestamp) {
        return this.expireAtAsync(timestamp, "", this.getRawName());
    }
    
    @Override
    public boolean expire(final Instant instant) {
        return this.get(this.expireAsync(instant));
    }
    
    @Override
    public boolean expireIfSet(final Instant time) {
        return this.get(this.expireIfSetAsync(time));
    }
    
    @Override
    public RFuture<Boolean> expireIfSetAsync(final Instant time) {
        return this.expireAtAsync(time.toEpochMilli(), "XX", this.getRawName());
    }
    
    @Override
    public boolean expireIfNotSet(final Instant time) {
        return this.get(this.expireIfNotSetAsync(time));
    }
    
    @Override
    public RFuture<Boolean> expireIfNotSetAsync(final Instant time) {
        return this.expireAtAsync(time.toEpochMilli(), "NX", this.getRawName());
    }
    
    @Override
    public boolean expireIfGreater(final Instant time) {
        return this.get(this.expireIfGreaterAsync(time));
    }
    
    @Override
    public RFuture<Boolean> expireIfGreaterAsync(final Instant time) {
        return this.expireAtAsync(time.toEpochMilli(), "GT", this.getRawName());
    }
    
    @Override
    public boolean expireIfLess(final Instant time) {
        return this.get(this.expireIfLessAsync(time));
    }
    
    @Override
    public RFuture<Boolean> expireIfLessAsync(final Instant time) {
        return this.expireAtAsync(time.toEpochMilli(), "LT", this.getRawName());
    }
    
    @Override
    public RFuture<Boolean> expireAsync(final Instant instant) {
        return this.expireAtAsync(instant.toEpochMilli(), "", this.getRawName());
    }
    
    @Override
    public boolean expire(final Duration duration) {
        return this.get(this.expireAsync(duration));
    }
    
    @Override
    public RFuture<Boolean> expireAsync(final Duration duration) {
        return this.expireAsync(duration.toMillis(), TimeUnit.MILLISECONDS, "", this.getRawName());
    }
    
    @Override
    public boolean expireAt(final Date timestamp) {
        return this.expireAt(timestamp.getTime());
    }
    
    @Override
    public RFuture<Boolean> expireAtAsync(final Date timestamp) {
        return this.expireAtAsync(timestamp.getTime());
    }
    
    @Override
    public boolean expireIfSet(final Duration duration) {
        return this.get(this.expireIfSetAsync(duration));
    }
    
    @Override
    public RFuture<Boolean> expireIfSetAsync(final Duration duration) {
        return this.expireAsync(duration.toMillis(), TimeUnit.MILLISECONDS, "XX", this.getRawName());
    }
    
    @Override
    public boolean expireIfNotSet(final Duration duration) {
        return this.get(this.expireIfNotSetAsync(duration));
    }
    
    @Override
    public RFuture<Boolean> expireIfNotSetAsync(final Duration duration) {
        return this.expireAsync(duration.toMillis(), TimeUnit.MILLISECONDS, "NX", this.getRawName());
    }
    
    @Override
    public boolean expireIfGreater(final Duration duration) {
        return this.get(this.expireIfGreaterAsync(duration));
    }
    
    @Override
    public RFuture<Boolean> expireIfGreaterAsync(final Duration duration) {
        return this.expireAsync(duration.toMillis(), TimeUnit.MILLISECONDS, "GT", this.getRawName());
    }
    
    @Override
    public boolean expireIfLess(final Duration duration) {
        return this.get(this.expireIfLessAsync(duration));
    }
    
    @Override
    public RFuture<Boolean> expireIfLessAsync(final Duration duration) {
        return this.expireAsync(duration.toMillis(), TimeUnit.MILLISECONDS, "LT", this.getRawName());
    }
    
    @Override
    public boolean clearExpire() {
        return this.commandExecutor.get(this.clearExpireAsync());
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.PERSIST, this.getRawName());
    }
    
    @Override
    public long remainTimeToLive() {
        return this.commandExecutor.get(this.remainTimeToLiveAsync());
    }
    
    @Override
    public RFuture<Long> remainTimeToLiveAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.PTTL, this.getRawName());
    }
    
    @Override
    public long getExpireTime() {
        return this.get(this.getExpireTimeAsync());
    }
    
    @Override
    public RFuture<Long> getExpireTimeAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.PEXPIRETIME, this.getRawName());
    }
    
    protected RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local result = 0;for j = 1, #KEYS, 1 do local expireSet; if ARGV[2] ~= '' then expireSet = redis.call('pexpire', KEYS[j], ARGV[1], ARGV[2]); else expireSet = redis.call('pexpire', KEYS[j], ARGV[1]); end; if expireSet == 1 then result = expireSet;end; end; return result; ", (List<Object>)Arrays.asList(keys), timeUnit.toMillis(timeToLive), param);
    }
    
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local result = 0;for j = 1, #KEYS, 1 do local expireSet; if ARGV[2] ~= '' then expireSet = redis.call('pexpireat', KEYS[j], ARGV[1], ARGV[2]); else expireSet = redis.call('pexpireat', KEYS[j], ARGV[1]); end; if expireSet == 1 then result = expireSet;end; end; return result; ", (List<Object>)Arrays.asList(keys), timestamp, param);
    }
    
    protected RFuture<Boolean> clearExpireAsync(final String... keys) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local result = 0;for j = 1, #KEYS, 1 do local expireSet = redis.call('persist', KEYS[j]); if expireSet == 1 then result = expireSet;end; end; return result; ", (List<Object>)Arrays.asList(keys), new Object[0]);
    }
}
