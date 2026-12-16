// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.eviction;

import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class ScoredSetEvictionTask extends EvictionTask
{
    private final String name;
    private final long shiftInMilliseconds;
    
    public ScoredSetEvictionTask(final String name, final CommandAsyncExecutor executor, final long shiftInMilliseconds) {
        super(executor);
        this.name = name;
        this.shiftInMilliseconds = shiftInMilliseconds;
    }
    
    @Override
    String getName() {
        return this.name;
    }
    
    @Override
    CompletionStage<Integer> execute() {
        return (CompletionStage<Integer>)this.executor.writeAsync(this.name, LongCodec.INSTANCE, RedisCommands.ZREMRANGEBYSCORE, this.name, 0, System.currentTimeMillis() - this.shiftInMilliseconds);
    }
}
