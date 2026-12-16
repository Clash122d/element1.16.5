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

public class MultimapEvictionTask extends EvictionTask
{
    private final String name;
    private final String timeoutSetName;
    
    public MultimapEvictionTask(final String name, final String timeoutSetName, final CommandAsyncExecutor executor) {
        super(executor);
        this.name = name;
        this.timeoutSetName = timeoutSetName;
    }
    
    @Override
    String getName() {
        return this.name;
    }
    
    @Override
    CompletionStage<Integer> execute() {
        return (CompletionStage<Integer>)this.executor.evalWriteAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local expiredKeys = redis.call('zrangebyscore', KEYS[2], 0, ARGV[1], 'limit', 0, ARGV[2]); if #expiredKeys > 0 then redis.call('zrem', KEYS[2], unpack(expiredKeys)); local values = redis.call('hmget', KEYS[1], unpack(expiredKeys)); local keys = {}; for i, v in ipairs(values) do if v ~= false then local name = '{' .. KEYS[1] .. '}:' .. v; table.insert(keys, name); end;end; if #keys > 0 then redis.call('del', unpack(keys)); end; redis.call('hdel', KEYS[1], unpack(expiredKeys)); end; return #expiredKeys;", Arrays.asList(this.name, this.timeoutSetName), System.currentTimeMillis(), this.keysLimit);
    }
}
