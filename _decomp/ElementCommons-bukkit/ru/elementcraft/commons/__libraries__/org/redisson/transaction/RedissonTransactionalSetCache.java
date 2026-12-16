// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetCache;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.eviction.EvictionScheduler;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetCache;

public class RedissonTransactionalSetCache<V> extends RedissonSetCache<V>
{
    private final TransactionalSetCache<V> transactionalSet;
    private final AtomicBoolean executed;
    
    public RedissonTransactionalSetCache(final CommandAsyncExecutor commandExecutor, final String name, final List<TransactionalOperation> operations, final long timeout, final AtomicBoolean executed, final String transactionId) {
        super(null, commandExecutor, name, null);
        this.executed = executed;
        final RedissonSetCache<V> innerSet = new RedissonSetCache<V>(null, commandExecutor, name, null);
        this.transactionalSet = new TransactionalSetCache<V>(commandExecutor, timeout, operations, innerSet, transactionId);
    }
    
    public RedissonTransactionalSetCache(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final List<TransactionalOperation> operations, final long timeout, final AtomicBoolean executed, final String transactionId) {
        super(null, commandExecutor, name, null);
        this.executed = executed;
        final RedissonSetCache<V> innerSet = new RedissonSetCache<V>(codec, null, commandExecutor, name, null);
        this.transactionalSet = new TransactionalSetCache<V>(commandExecutor, timeout, operations, innerSet, transactionId);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return this.transactionalSet.expireAsync(timeToLive, timeUnit, param, keys);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return this.transactionalSet.expireAtAsync(timestamp, param, keys);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.transactionalSet.clearExpireAsync();
    }
    
    @Override
    public RFuture<Boolean> moveAsync(final int database) {
        throw new UnsupportedOperationException("move method is not supported in transaction");
    }
    
    @Override
    public RFuture<Void> migrateAsync(final String host, final int port, final int database, final long timeout) {
        throw new UnsupportedOperationException("migrate method is not supported in transaction");
    }
    
    @Override
    public <KOut, VOut> RCollectionMapReduce<V, KOut, VOut> mapReduce() {
        throw new UnsupportedOperationException("mapReduce method is not supported in transaction");
    }
    
    @Override
    public ScanResult<Object> scanIterator(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        this.checkState();
        return this.transactionalSet.scanIterator(name, client, startPos, pattern, count);
    }
    
    @Override
    public RFuture<Boolean> containsAsync(final Object o) {
        this.checkState();
        return this.transactionalSet.containsAsync(o);
    }
    
    @Override
    public RFuture<Set<V>> readAllAsync() {
        this.checkState();
        return this.transactionalSet.readAllAsync();
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V e) {
        this.checkState();
        return this.transactionalSet.addAsync(e);
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V value, final long ttl, final TimeUnit unit) {
        this.checkState();
        return this.transactionalSet.addAsync(value, ttl, unit);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o) {
        this.checkState();
        return this.transactionalSet.removeAsync(o);
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        this.checkState();
        return this.transactionalSet.addAllAsync((Collection<?>)c);
    }
    
    @Override
    public RFuture<Boolean> retainAllAsync(final Collection<?> c) {
        this.checkState();
        return this.transactionalSet.retainAllAsync(c);
    }
    
    @Override
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        this.checkState();
        return this.transactionalSet.removeAllAsync(c);
    }
    
    @Override
    public RFuture<Boolean> unlinkAsync() {
        this.checkState();
        return this.transactionalSet.unlinkAsync();
    }
    
    @Override
    public RFuture<Boolean> touchAsync() {
        this.checkState();
        return this.transactionalSet.touchAsync();
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        this.checkState();
        return this.transactionalSet.deleteAsync();
    }
    
    protected void checkState() {
        if (this.executed.get()) {
            throw new IllegalStateException("Unable to execute operation. Transaction is in finished state!");
        }
    }
}
