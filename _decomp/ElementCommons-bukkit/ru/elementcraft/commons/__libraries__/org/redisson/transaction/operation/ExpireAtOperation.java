// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLock;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalLock;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class ExpireAtOperation extends TransactionalOperation
{
    private String writeLockName;
    private String lockName;
    private String transactionId;
    private long timestamp;
    private String param;
    private String[] keys;
    
    public ExpireAtOperation(final String name) {
        this(name, null, 0L, null, 0L, null, (String[])null);
    }
    
    public ExpireAtOperation(final String name, final String lockName, final long threadId, final String transactionId, final long timestamp, final String param, final String... keys) {
        super(name, null, threadId);
        this.lockName = lockName;
        this.transactionId = transactionId;
        this.timestamp = timestamp;
        this.param = param;
        this.keys = keys;
    }
    
    public ExpireAtOperation(final String name, final String lockName, final String writeLockName, final long threadId, final String transactionId, final long timestamp, final String param, final String... keys) {
        super(name, null, threadId);
        this.lockName = lockName;
        this.transactionId = transactionId;
        this.timestamp = timestamp;
        this.param = param;
        this.keys = keys;
        this.writeLockName = writeLockName;
    }
    
    @Override
    public void commit(final CommandAsyncExecutor commandExecutor) {
        final RedissonBucketExtended bucket = new RedissonBucketExtended(commandExecutor, this.name);
        bucket.expireAtAsync(this.timestamp, this.param, this.keys);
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
    
    public static final class RedissonBucketExtended extends RedissonBucket
    {
        public RedissonBucketExtended(final CommandAsyncExecutor connectionManager, final String name) {
            super(connectionManager, name);
        }
        
        @Override
        protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
            return super.expireAtAsync(timestamp, param, keys);
        }
    }
}
