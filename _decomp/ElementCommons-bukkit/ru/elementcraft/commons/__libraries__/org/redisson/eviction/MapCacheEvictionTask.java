// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.eviction;

import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.IntegerCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class MapCacheEvictionTask extends EvictionTask
{
    private final String name;
    private final String timeoutSetName;
    private final String maxIdleSetName;
    private final String expiredChannelName;
    private final String lastAccessTimeSetName;
    private final String executeTaskOnceLatchName;
    private boolean removeEmpty;
    private EvictionScheduler evictionScheduler;
    private String publishCommand;
    
    public MapCacheEvictionTask(final String name, final String timeoutSetName, final String maxIdleSetName, final String expiredChannelName, final String lastAccessTimeSetName, final CommandAsyncExecutor executor, final boolean removeEmpty, final EvictionScheduler evictionScheduler, final String publishCommand) {
        super(executor);
        this.name = name;
        this.timeoutSetName = timeoutSetName;
        this.maxIdleSetName = maxIdleSetName;
        this.expiredChannelName = expiredChannelName;
        this.lastAccessTimeSetName = lastAccessTimeSetName;
        this.executeTaskOnceLatchName = RedissonObject.prefixName("redisson__execute_task_once_latch", name);
        this.removeEmpty = removeEmpty;
        this.evictionScheduler = evictionScheduler;
        this.publishCommand = publishCommand;
    }
    
    @Override
    String getName() {
        return this.name;
    }
    
    @Override
    CompletionStage<Integer> execute() {
        final int latchExpireTime = Math.min(this.delay, 30);
        final RFuture<Integer> expiredFuture = this.executor.evalWriteNoRetryAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "if redis.call('setnx', KEYS[6], ARGV[4]) == 0 then return -1;end;redis.call('expire', KEYS[6], ARGV[3]); local expiredKeys1 = redis.call('zrangebyscore', KEYS[2], 0, ARGV[1], 'limit', 0, ARGV[2]); for i, key in ipairs(expiredKeys1) do local v = redis.call('hget', KEYS[1], key); if v ~= false then local t, val = struct.unpack('dLc0', v); local msg = struct.pack('Lc0Lc0', string.len(key), key, string.len(val), val); local listeners = redis.call(ARGV[5], KEYS[4], msg); if (listeners == 0) then break;end; end;end;for i=1, #expiredKeys1, 5000 do redis.call('zrem', KEYS[5], unpack(expiredKeys1, i, math.min(i+4999, table.getn(expiredKeys1)))); redis.call('zrem', KEYS[3], unpack(expiredKeys1, i, math.min(i+4999, table.getn(expiredKeys1)))); redis.call('zrem', KEYS[2], unpack(expiredKeys1, i, math.min(i+4999, table.getn(expiredKeys1)))); redis.call('hdel', KEYS[1], unpack(expiredKeys1, i, math.min(i+4999, table.getn(expiredKeys1)))); end; local expiredKeys2 = redis.call('zrangebyscore', KEYS[3], 0, ARGV[1], 'limit', 0, ARGV[2]); for i, key in ipairs(expiredKeys2) do local v = redis.call('hget', KEYS[1], key); if v ~= false then local t, val = struct.unpack('dLc0', v); local msg = struct.pack('Lc0Lc0', string.len(key), key, string.len(val), val); local listeners = redis.call(ARGV[5], KEYS[4], msg); if (listeners == 0) then break;end; end;end;for i=1, #expiredKeys2, 5000 do redis.call('zrem', KEYS[5], unpack(expiredKeys2, i, math.min(i+4999, table.getn(expiredKeys2)))); redis.call('zrem', KEYS[3], unpack(expiredKeys2, i, math.min(i+4999, table.getn(expiredKeys2)))); redis.call('zrem', KEYS[2], unpack(expiredKeys2, i, math.min(i+4999, table.getn(expiredKeys2)))); redis.call('hdel', KEYS[1], unpack(expiredKeys2, i, math.min(i+4999, table.getn(expiredKeys2)))); end; return #expiredKeys1 + #expiredKeys2;", Arrays.asList(this.name, this.timeoutSetName, this.maxIdleSetName, this.expiredChannelName, this.lastAccessTimeSetName, this.executeTaskOnceLatchName), System.currentTimeMillis(), this.keysLimit, latchExpireTime, 1, this.publishCommand);
        if (this.removeEmpty) {
            final CompletionStage<Integer> r = expiredFuture.thenCompose(removed -> {
                final RFuture<Integer> s = this.executor.readAsync(this.name, IntegerCodec.INSTANCE, RedisCommands.HLEN, this.name);
                return s.thenCompose(size -> {
                    if (size == 0) {
                        this.evictionScheduler.remove(this.name);
                        final RFuture<Long> f = this.executor.writeAsync(this.name, LongCodec.INSTANCE, RedisCommands.DEL, this.name);
                        return (CompletionStage<Object>)(CompletionStage<Object>)f.thenApply(res -> removed);
                    }
                    else {
                        return (CompletionStage<Object>)CompletableFuture.completedFuture(removed);
                    }
                });
            });
            return new CompletableFutureWrapper<Integer>(r);
        }
        return expiredFuture;
    }
}
