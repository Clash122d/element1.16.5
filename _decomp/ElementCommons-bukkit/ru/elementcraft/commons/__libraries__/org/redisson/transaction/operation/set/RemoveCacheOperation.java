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

public class RemoveCacheOperation extends SetOperation
{
    private Object value;
    
    public RemoveCacheOperation(final RObject set, final Object value, final String transactionId, final long threadId) {
        this(set.getName(), set.getCodec(), value, transactionId, threadId);
    }
    
    public RemoveCacheOperation(final String name, final Codec codec, final Object value, final String transactionId, final long threadId) {
        super(name, codec, transactionId, threadId);
        this.value = value;
    }
    
    @Override
    public void commit(final CommandAsyncExecutor commandExecutor) {
        final RSetCache<Object> set = new RedissonSetCache<Object>(this.codec, null, commandExecutor, this.name, null);
        set.removeAsync(this.value);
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
}
