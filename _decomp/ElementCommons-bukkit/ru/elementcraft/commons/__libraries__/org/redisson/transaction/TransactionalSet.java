// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.set.RemoveOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.set.MoveOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.set.AddOperation;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanIterator;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCollectionAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;

public class TransactionalSet<V> extends BaseTransactionalSet<V>
{
    private final RSet<V> set;
    private final String transactionId;
    
    public TransactionalSet(final CommandAsyncExecutor commandExecutor, final long timeout, final List<TransactionalOperation> operations, final RSet<V> set, final String transactionId) {
        super(commandExecutor, timeout, operations, set, transactionId);
        this.set = set;
        this.transactionId = transactionId;
    }
    
    @Override
    protected ScanResult<Object> scanIteratorSource(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        return ((ScanIterator)this.set).scanIterator(name, client, startPos, pattern, count);
    }
    
    @Override
    protected RFuture<Set<V>> readAllAsyncSource() {
        return this.set.readAllAsync();
    }
    
    @Override
    protected TransactionalOperation createAddOperation(final V value, final long threadId) {
        return new AddOperation(this.set, value, this.lockName, this.transactionId, threadId);
    }
    
    @Override
    protected MoveOperation createMoveOperation(final String destination, final V value, final long threadId) {
        return new MoveOperation(this.set, destination, threadId, value, this.transactionId);
    }
    
    @Override
    protected TransactionalOperation createRemoveOperation(final Object value, final long threadId) {
        return new RemoveOperation(this.set, value, this.lockName, this.transactionId, threadId);
    }
}
