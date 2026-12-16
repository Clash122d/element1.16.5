// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapCacheFastPutIfAbsentOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapCachePutOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapCacheFastPutOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.map.MapCachePutIfAbsentOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class BaseTransactionalMapCache<K, V> extends BaseTransactionalMap<K, V>
{
    public BaseTransactionalMapCache(final CommandAsyncExecutor commandExecutor, final long timeout, final List<TransactionalOperation> operations, final RMap<K, V> map, final String transactionId) {
        super(commandExecutor, timeout, operations, map, transactionId);
    }
    
    public RFuture<V> putIfAbsentAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        final long threadId = Thread.currentThread().getId();
        return this.putIfAbsentOperationAsync(key, value, new MapCachePutIfAbsentOperation(this.map, key, value, ttl, ttlUnit, maxIdleTime, maxIdleUnit, this.transactionId, threadId));
    }
    
    public RFuture<Boolean> fastPutOperationAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        final long threadId = Thread.currentThread().getId();
        return this.fastPutOperationAsync(key, value, new MapCacheFastPutOperation(this.map, key, value, ttl, ttlUnit, maxIdleTime, maxIdleUnit, this.transactionId, threadId));
    }
    
    public RFuture<V> putOperationAsync(final K key, final V value, final long ttlTimeout, final long maxIdleTimeout, final long maxIdleDelta, final long ttlTimeoutDelta) {
        final long threadId = Thread.currentThread().getId();
        return this.putOperationAsync(key, value, new MapCachePutOperation(this.map, key, value, ttlTimeoutDelta, TimeUnit.MILLISECONDS, maxIdleDelta, TimeUnit.MILLISECONDS, this.transactionId, threadId));
    }
    
    public RFuture<Boolean> fastPutIfAbsentAsync(final K key, final V value, final long ttl, final TimeUnit ttlUnit, final long maxIdleTime, final TimeUnit maxIdleUnit) {
        final long threadId = Thread.currentThread().getId();
        return this.fastPutIfAbsentOperationAsync(key, value, new MapCacheFastPutIfAbsentOperation(this.map, key, value, ttl, ttlUnit, maxIdleTime, maxIdleUnit, this.transactionId, threadId));
    }
}
