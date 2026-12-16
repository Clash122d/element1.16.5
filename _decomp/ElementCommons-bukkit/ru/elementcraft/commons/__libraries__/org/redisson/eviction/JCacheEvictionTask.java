// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.eviction;

import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class JCacheEvictionTask extends EvictionTask
{
    private final String name;
    private final String timeoutSetName;
    private final String expiredChannelName;
    
    public JCacheEvictionTask(final String name, final String timeoutSetName, final String expiredChannelName, final CommandAsyncExecutor executor) {
        super(executor);
        this.name = name;
        this.timeoutSetName = timeoutSetName;
        this.expiredChannelName = expiredChannelName;
    }
    
    @Override
    String getName() {
        return this.name;
    }
    
    @Override
    CompletionStage<Integer> execute() {
        return (CompletionStage<Integer>)this.executor.evalWriteAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local expiredKeys = redis.call('zrangebyscore', KEYS[2], 0, ARGV[1], 'limit', 0, ARGV[2]); for i, k in ipairs(expiredKeys) do local v = redis.call('hget', KEYS[1], k);local msg = struct.pack('Lc0Lc0', string.len(tostring(k)), tostring(k), string.len(tostring(v)), tostring(v));redis.call('publish', KEYS[3], msg);end; if #expiredKeys > 0 then redis.call('zrem', KEYS[2], unpack(expiredKeys)); redis.call('hdel', KEYS[1], unpack(expiredKeys)); end; return #expiredKeys;", Arrays.asList(this.name, this.timeoutSetName, this.expiredChannelName), System.currentTimeMillis(), this.keysLimit);
    }
}
