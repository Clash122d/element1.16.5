// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.set;

import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalReadLock;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalLock;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;

public abstract class SetOperation extends TransactionalOperation
{
    private final String transactionId;
    
    public SetOperation(final String name, final Codec codec, final String transactionId) {
        super(name, codec);
        this.transactionId = transactionId;
    }
    
    public SetOperation(final String name, final Codec codec, final String transactionId, final long threadId) {
        super(name, codec, threadId);
        this.transactionId = transactionId;
    }
    
    protected RLock getLock(final RSetCache<?> setCache, final CommandAsyncExecutor commandExecutor, final Object value) {
        final String lockName = ((RedissonSetCache)setCache).getLockByValue(value, "lock");
        return new RedissonTransactionalLock(commandExecutor, lockName, this.transactionId);
    }
    
    protected RLock getLock(final RSet<?> setCache, final CommandAsyncExecutor commandExecutor, final Object value) {
        final String lockName = ((RedissonSet)setCache).getLockByValue(value, "lock");
        return new RedissonTransactionalLock(commandExecutor, lockName, this.transactionId);
    }
    
    protected RLock getReadLock(final String readLockName, final CommandAsyncExecutor commandExecutor) {
        return new RedissonTransactionalReadLock(commandExecutor, readLockName, this.transactionId);
    }
}
