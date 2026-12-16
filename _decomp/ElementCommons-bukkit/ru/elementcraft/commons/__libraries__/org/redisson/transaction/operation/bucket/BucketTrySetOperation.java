// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket;

import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLock;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalLock;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;

public class BucketTrySetOperation<V> extends TransactionalOperation
{
    private String transactionId;
    private Object value;
    private String lockName;
    private long timeToLive;
    private TimeUnit timeUnit;
    
    public BucketTrySetOperation(final String name, final String lockName, final Codec codec, final Object value, final long timeToLive, final TimeUnit timeUnit, final String transactionId, final long threadId) {
        this(name, lockName, codec, value, transactionId, threadId);
        this.timeToLive = timeToLive;
        this.timeUnit = timeUnit;
    }
    
    public BucketTrySetOperation(final String name, final String lockName, final Codec codec, final Object value, final String transactionId, final long threadId) {
        super(name, codec, threadId);
        this.value = value;
        this.lockName = lockName;
        this.transactionId = transactionId;
    }
    
    @Override
    public void commit(final CommandAsyncExecutor commandExecutor) {
        final RedissonBucket<V> bucket = new RedissonBucket<V>(this.codec, commandExecutor, this.name);
        if (this.timeToLive != 0L) {
            bucket.trySetAsync((V)this.value, this.timeToLive, this.timeUnit);
        }
        else {
            bucket.trySetAsync((V)this.value);
        }
        final RedissonLock lock = new RedissonTransactionalLock(commandExecutor, this.lockName, this.transactionId);
        lock.unlockAsync(this.getThreadId());
    }
    
    @Override
    public void rollback(final CommandAsyncExecutor commandExecutor) {
        final RedissonLock lock = new RedissonTransactionalLock(commandExecutor, this.lockName, this.transactionId);
        lock.unlockAsync(this.getThreadId());
    }
    
    public Object getValue() {
        return this.value;
    }
    
    public String getLockName() {
        return this.lockName;
    }
    
    public long getTimeToLive() {
        return this.timeToLive;
    }
    
    public TimeUnit getTimeUnit() {
        return this.timeUnit;
    }
}
