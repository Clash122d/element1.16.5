// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.set;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import java.util.concurrent.TimeUnit;

public class AddCacheOperation extends SetOperation
{
    private Object value;
    private long ttl;
    private TimeUnit timeUnit;
    
    public AddCacheOperation(final RObject set, final Object value, final String transactionId, final long threadId) {
        this(set, value, 0L, null, transactionId, threadId);
    }
    
    public AddCacheOperation(final RObject set, final Object value, final long ttl, final TimeUnit timeUnit, final String transactionId, final long threadId) {
        this(set.getName(), set.getCodec(), value, ttl, timeUnit, transactionId, threadId);
    }
    
    public AddCacheOperation(final String name, final Codec codec, final Object value, final long ttl, final TimeUnit timeUnit, final String transactionId, final long threadId) {
        super(name, codec, transactionId, threadId);
        this.value = value;
        this.timeUnit = timeUnit;
        this.ttl = ttl;
    }
    
    @Override
    public void commit(final CommandAsyncExecutor commandExecutor) {
        final RSetCache<Object> set = new RedissonSetCache<Object>(this.codec, null, commandExecutor, this.name, null);
        if (this.timeUnit != null) {
            set.addAsync(this.value, this.ttl, this.timeUnit);
        }
        else {
            set.addAsync(this.value);
        }
        this.getLock(set, commandExecutor, this.value).unlockAsync(this.threadId);
    }
    
    @Override
    public void rollback(final CommandAsyncExecutor commandExecutor) {
        final RSetCache<Object> set = new RedissonSetCache<Object>(this.codec, null, commandExecutor, this.name, null);
        this.getLock(set, commandExecutor, this.value).unlockAsync(this.threadId);
    }
    
    public Object getValue() {
        return this.value;
    }
    
    public TimeUnit getTimeUnit() {
        return this.timeUnit;
    }
    
    public long getTTL() {
        return this.ttl;
    }
}
