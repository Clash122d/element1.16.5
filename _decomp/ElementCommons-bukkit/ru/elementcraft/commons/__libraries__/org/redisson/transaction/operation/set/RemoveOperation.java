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

public class RemoveOperation extends SetOperation
{
    private String readLockName;
    private Object value;
    
    public RemoveOperation(final RObject set, final Object value, final String readLockName, final String transactionId, final long threadId) {
        this(set.getName(), set.getCodec(), readLockName, value, transactionId, threadId);
    }
    
    public RemoveOperation(final String name, final Codec codec, final String readLockName, final Object value, final String transactionId, final long threadId) {
        super(name, codec, transactionId, threadId);
        this.value = value;
        this.readLockName = readLockName;
    }
    
    @Override
    public void commit(final CommandAsyncExecutor commandExecutor) {
        final RSet<Object> set = new RedissonSet<Object>(this.codec, commandExecutor, this.name, null);
        set.removeAsync(this.value);
        this.getLock(set, commandExecutor, this.value).unlockAsync(this.threadId);
        this.getReadLock(this.readLockName, commandExecutor).unlockAsync(this.threadId);
    }
    
    @Override
    public void rollback(final CommandAsyncExecutor commandExecutor) {
        final RSet<Object> set = new RedissonSet<Object>(this.codec, commandExecutor, this.name, null);
        this.getLock(set, commandExecutor, this.value).unlockAsync(this.threadId);
        this.getReadLock(this.readLockName, commandExecutor).unlockAsync(this.threadId);
    }
    
    public Object getValue() {
        return this.value;
    }
}
