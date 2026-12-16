// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.set;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;

public class MoveOperation extends SetOperation
{
    private String destinationName;
    private Object value;
    
    public MoveOperation(final RObject set, final String destinationName, final long threadId, final Object value, final String transactionId) {
        this(set.getName(), set.getCodec(), destinationName, threadId, value, transactionId);
    }
    
    public MoveOperation(final String name, final Codec codec, final String destinationName, final long threadId, final Object value, final String transactionId) {
        super(name, codec, transactionId, threadId);
        this.destinationName = destinationName;
        this.value = value;
    }
    
    @Override
    public void commit(final CommandAsyncExecutor commandExecutor) {
        final RSet<Object> set = new RedissonSet<Object>(this.codec, commandExecutor, this.name, null);
        final RSet<Object> destinationSet = new RedissonSet<Object>(this.codec, commandExecutor, this.destinationName, null);
        set.moveAsync(destinationSet.getName(), this.value);
        this.getLock(destinationSet, commandExecutor, this.value).unlockAsync(this.threadId);
        this.getLock(set, commandExecutor, this.value).unlockAsync(this.threadId);
    }
    
    @Override
    public void rollback(final CommandAsyncExecutor commandExecutor) {
        final RSet<Object> set = new RedissonSet<Object>(this.codec, commandExecutor, this.name, null);
        final RSet<Object> destinationSet = new RedissonSet<Object>(this.codec, commandExecutor, this.destinationName, null);
        this.getLock(destinationSet, commandExecutor, this.value).unlockAsync(this.threadId);
        this.getLock(set, commandExecutor, this.value).unlockAsync(this.threadId);
    }
    
    public String getDestinationName() {
        return this.destinationName;
    }
    
    public Object getValue() {
        return this.value;
    }
    
    @Override
    public long getThreadId() {
        return this.threadId;
    }
}
