// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCountDownLatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RCollectionMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;

public class RedissonTransactionalSet<V> extends RedissonSet<V>
{
    private final TransactionalSet<V> transactionalSet;
    private final AtomicBoolean executed;
    
    public RedissonTransactionalSet(final CommandAsyncExecutor commandExecutor, final String name, final List<TransactionalOperation> operations, final long timeout, final AtomicBoolean executed, final String transactionId) {
        super(commandExecutor, name, null);
        this.executed = executed;
        final RedissonSet<V> innerSet = new RedissonSet<V>(commandExecutor, name, null);
        this.transactionalSet = new TransactionalSet<V>(commandExecutor, timeout, operations, innerSet, transactionId);
    }
    
    public RedissonTransactionalSet(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final List<TransactionalOperation> operations, final long timeout, final AtomicBoolean executed, final String transactionId) {
        super(codec, commandExecutor, name, null);
        this.executed = executed;
        final RedissonSet<V> innerSet = new RedissonSet<V>(codec, commandExecutor, name, null);
        this.transactionalSet = new TransactionalSet<V>(commandExecutor, timeout, operations, innerSet, transactionId);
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
    public RLock getFairLock(final V value) {
        throw new UnsupportedOperationException("getFairLock method is not supported in transaction");
    }
    
    @Override
    public RCountDownLatch getCountDownLatch(final V value) {
        throw new UnsupportedOperationException("getCountDownLatch method is not supported in transaction");
    }
    
    @Override
    public RPermitExpirableSemaphore getPermitExpirableSemaphore(final V value) {
        throw new UnsupportedOperationException("getPermitExpirableSemaphore method is not supported in transaction");
    }
    
    @Override
    public RSemaphore getSemaphore(final V value) {
        throw new UnsupportedOperationException("getSemaphore method is not supported in transaction");
    }
    
    @Override
    public RLock getLock(final V value) {
        throw new UnsupportedOperationException("getLock method is not supported in transaction");
    }
    
    @Override
    public RReadWriteLock getReadWriteLock(final V value) {
        throw new UnsupportedOperationException("getReadWriteLock method is not supported in transaction");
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
    public RFuture<V> removeRandomAsync() {
        this.checkState();
        return this.transactionalSet.removeRandomAsync();
    }
    
    @Override
    public RFuture<Set<V>> removeRandomAsync(final int amount) {
        this.checkState();
        return this.transactionalSet.removeRandomAsync(amount);
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o) {
        this.checkState();
        return this.transactionalSet.removeAsync(o);
    }
    
    @Override
    public RFuture<Boolean> moveAsync(final String destination, final V member) {
        this.checkState();
        return this.transactionalSet.moveAsync(destination, member);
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
    public RFuture<Integer> unionAsync(final String... names) {
        this.checkState();
        return this.transactionalSet.unionAsync(names);
    }
    
    @Override
    public RFuture<Integer> diffAsync(final String... names) {
        this.checkState();
        return this.transactionalSet.diffAsync(names);
    }
    
    @Override
    public RFuture<Integer> intersectionAsync(final String... names) {
        this.checkState();
        return this.transactionalSet.intersectionAsync(names);
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final SortOrder order) {
        this.checkState();
        return this.transactionalSet.readSortAsync(order);
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final SortOrder order, final int offset, final int count) {
        this.checkState();
        return this.transactionalSet.readSortAsync(order, offset, count);
    }
    
    @Override
    public RFuture<Set<V>> readSortAsync(final String byPattern, final SortOrder order) {
        this.checkState();
        return this.transactionalSet.readSortAsync(byPattern, order);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        this.checkState();
        return this.transactionalSet.readSortAsync(byPattern, getPatterns, order, offset, count);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final SortOrder order) {
        return this.transactionalSet.readSortAlphaAsync(order);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final SortOrder order, final int offset, final int count) {
        return this.transactionalSet.readSortAlphaAsync(order, offset, count);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final String byPattern, final SortOrder order) {
        return this.transactionalSet.readSortAlphaAsync(byPattern, order);
    }
    
    @Override
    public RFuture<Set<V>> readSortAlphaAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        return this.transactionalSet.readSortAlphaAsync(byPattern, order, offset, count);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        return this.transactionalSet.readSortAlphaAsync(byPattern, getPatterns, order);
    }
    
    @Override
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        return this.transactionalSet.readSortAlphaAsync(byPattern, getPatterns, order, offset, count);
    }
    
    @Override
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        this.checkState();
        return this.transactionalSet.sortToAsync(destName, byPattern, getPatterns, order, offset, count);
    }
    
    @Override
    public RFuture<Set<V>> readUnionAsync(final String... names) {
        this.checkState();
        return this.transactionalSet.readUnionAsync(names);
    }
    
    @Override
    public RFuture<Set<V>> readDiffAsync(final String... names) {
        this.checkState();
        return this.transactionalSet.readDiffAsync(names);
    }
    
    @Override
    public RFuture<Set<V>> readIntersectionAsync(final String... names) {
        this.checkState();
        return this.transactionalSet.readIntersectionAsync(names);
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
