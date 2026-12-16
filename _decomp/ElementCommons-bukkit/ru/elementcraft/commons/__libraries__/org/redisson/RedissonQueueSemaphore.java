// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import io.netty.util.ReferenceCountUtil;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Collection;

public class RedissonQueueSemaphore extends RedissonSemaphore
{
    private String queueName;
    private Object value;
    private Collection<?> values;
    private Codec codec;
    
    public RedissonQueueSemaphore(final CommandAsyncExecutor commandExecutor, final String name, final Codec codec) {
        super(commandExecutor, name);
        this.codec = codec;
        this.name = name;
    }
    
    public void setQueueName(final String queueName) {
        this.queueName = queueName;
    }
    
    public void setValues(final Collection<?> values) {
        this.values = values;
    }
    
    public void setValue(final Object value) {
        this.value = value;
    }
    
    @Override
    public RFuture<Boolean> tryAcquireAsync(final int permits) {
        List<Object> params;
        if (this.values != null) {
            params = new ArrayList<Object>(this.values.size() + 1);
            params.add(this.values.size());
            for (final Object value : this.values) {
                this.encode(params, value);
            }
        }
        else {
            params = new ArrayList<Object>(2);
            params.add(1);
            this.encode(params, this.value);
        }
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('get', KEYS[1]); assert(value ~= false, 'Capacity of queue ' .. KEYS[1] .. ' has not been set'); if (tonumber(value) >= tonumber(ARGV[1])) then redis.call('decrby', KEYS[1], ARGV[1]); redis.call('rpush', KEYS[2], unpack(ARGV, 2, #ARGV));return 1; end; return 0;", Arrays.asList(this.getRawName(), this.queueName), params.toArray());
    }
    
    @Override
    public void encode(final Collection<?> params, final Object value) {
        try {
            final Object v = this.commandExecutor.encode(this.codec, value);
            params.add(v);
        }
        catch (final Exception e) {
            final Object v;
            params.forEach(v -> ReferenceCountUtil.safeRelease(v));
            throw e;
        }
    }
}
