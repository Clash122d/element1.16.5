// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation;

import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeys;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalLock;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonKeys;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class UnlinkOperation extends TransactionalOperation
{
    private String writeLockName;
    private String lockName;
    private String transactionId;
    
    public UnlinkOperation(final String name) {
        this(name, null, 0L, null);
    }
    
    public UnlinkOperation(final String name, final String lockName, final long threadId, final String transactionId) {
        super(name, null, threadId);
        this.lockName = lockName;
        this.transactionId = transactionId;
    }
    
    public UnlinkOperation(final String name, final String lockName, final String writeLockName, final long threadId, final String transactionId) {
        this(name, lockName, threadId, transactionId);
        this.writeLockName = writeLockName;
    }
    
    @Override
    public void commit(final CommandAsyncExecutor commandExecutor) {
        final RKeys keys = new RedissonKeys(commandExecutor);
        keys.unlinkAsync(this.getName());
        if (this.lockName != null) {
            final RedissonLock lock = new RedissonTransactionalLock(commandExecutor, this.lockName, this.transactionId);
            lock.unlockAsync(this.getThreadId());
        }
        if (this.writeLockName != null) {
            final RedissonLock lock = new RedissonTransactionalWriteLock(commandExecutor, this.writeLockName, this.transactionId);
            lock.unlockAsync(this.getThreadId());
        }
    }
    
    @Override
    public void rollback(final CommandAsyncExecutor commandExecutor) {
        if (this.lockName != null) {
            final RedissonLock lock = new RedissonTransactionalLock(commandExecutor, this.lockName, this.transactionId);
            lock.unlockAsync(this.getThreadId());
        }
        if (this.writeLockName != null) {
            final RedissonLock lock = new RedissonTransactionalWriteLock(commandExecutor, this.writeLockName, this.transactionId);
            lock.unlockAsync(this.getThreadId());
        }
    }
    
    public String getLockName() {
        return this.lockName;
    }
}
