// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket;

import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLock;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalLock;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;

public class BucketCompareAndSetOperation<V> extends TransactionalOperation
{
    private V expected;
    private V value;
    private String lockName;
    private String transactionId;
    
    public BucketCompareAndSetOperation(final String name, final String lockName, final Codec codec, final V expected, final V value, final String transactionId, final long threadId) {
        super(name, codec, threadId);
        this.expected = expected;
        this.value = value;
        this.lockName = lockName;
        this.transactionId = transactionId;
    }
    
    @Override
    public void commit(final CommandAsyncExecutor commandExecutor) {
        final RedissonBucket<V> bucket = new RedissonBucket<V>(this.codec, commandExecutor, this.name);
        bucket.compareAndSetAsync(this.expected, this.value);
        final RedissonLock lock = new RedissonTransactionalLock(commandExecutor, this.lockName, this.transactionId);
        lock.unlockAsync(this.getThreadId());
    }
    
    @Override
    public void rollback(final CommandAsyncExecutor commandExecutor) {
        final RedissonLock lock = new RedissonTransactionalLock(commandExecutor, this.lockName, this.transactionId);
        lock.unlockAsync(this.getThreadId());
    }
    
    public V getExpected() {
        return this.expected;
    }
    
    public V getValue() {
        return this.value;
    }
    
    public String getLockName() {
        return this.lockName;
    }
}
