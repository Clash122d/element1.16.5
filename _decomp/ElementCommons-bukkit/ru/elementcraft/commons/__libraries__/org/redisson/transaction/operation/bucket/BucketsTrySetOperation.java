// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.RedissonTransactionalLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBuckets;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBuckets;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;

public class BucketsTrySetOperation extends TransactionalOperation
{
    private String transactionId;
    private Map<String, Object> values;
    
    public BucketsTrySetOperation(final Codec codec, final Map<String, Object> values, final String transactionId) {
        super(null, codec);
        this.values = values;
        this.transactionId = transactionId;
    }
    
    @Override
    public void commit(final CommandAsyncExecutor commandExecutor) {
        final RBuckets bucket = new RedissonBuckets(this.codec, commandExecutor);
        bucket.trySetAsync(this.values);
        this.unlock(commandExecutor);
    }
    
    protected void unlock(final CommandAsyncExecutor commandExecutor) {
        for (final String key : this.values.keySet()) {
            final RLock lock = new RedissonTransactionalLock(commandExecutor, this.getLockName(key), this.transactionId);
            lock.unlockAsync();
        }
    }
    
    @Override
    public void rollback(final CommandAsyncExecutor commandExecutor) {
        this.unlock(commandExecutor);
    }
    
    public Map<String, Object> getValues() {
        return this.values;
    }
    
    private String getLockName(final String name) {
        return name + ":transaction_lock";
    }
}
