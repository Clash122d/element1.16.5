// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCountDownLatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import java.util.Collection;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce.RMapReduce;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.WriteBehindService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;

public class RedissonTransactionalMap<K, V> extends RedissonMap<K, V>
{
    private final BaseTransactionalMap<K, V> transactionalMap;
    private final AtomicBoolean executed;
    
    public RedissonTransactionalMap(final CommandAsyncExecutor commandExecutor, final List<TransactionalOperation> operations, final long timeout, final AtomicBoolean executed, final RMap<K, V> innerMap, final String transactionId) {
        super(innerMap.getCodec(), commandExecutor, innerMap.getName(), null, null, null);
        this.executed = executed;
        this.transactionalMap = new BaseTransactionalMap<K, V>(commandExecutor, timeout, operations, innerMap, transactionId);
    }
    
    public RedissonTransactionalMap(final CommandAsyncExecutor commandExecutor, final String name, final List<TransactionalOperation> operations, final long timeout, final AtomicBoolean executed, final String transactionId) {
        super(commandExecutor, name, null, null, null);
        this.executed = executed;
        final RedissonMap<K, V> innerMap = new RedissonMap<K, V>(commandExecutor, name, null, null, null);
        this.transactionalMap = new BaseTransactionalMap<K, V>(commandExecutor, timeout, operations, innerMap, transactionId);
    }
    
    public RedissonTransactionalMap(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final List<TransactionalOperation> operations, final long timeout, final AtomicBoolean executed, final String transactionId) {
        super(codec, commandExecutor, name, null, null, null);
        this.executed = executed;
        final RedissonMap<K, V> innerMap = new RedissonMap<K, V>(codec, commandExecutor, name, null, null, null);
        this.transactionalMap = new BaseTransactionalMap<K, V>(commandExecutor, timeout, operations, innerMap, transactionId);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return this.transactionalMap.expireAsync(timeToLive, timeUnit, param, keys);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return this.transactionalMap.expireAtAsync(timestamp, param, keys);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.transactionalMap.clearExpireAsync();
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
    public <KOut, VOut> RMapReduce<K, V, KOut, VOut> mapReduce() {
        throw new UnsupportedOperationException("mapReduce method is not supported in transaction");
    }
    
    @Override
    public ScanResult<Map.Entry<Object, Object>> scanIterator(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        this.checkState();
        return this.transactionalMap.scanIterator(name, client, startPos, pattern, count);
    }
    
    @Override
    public RFuture<Boolean> containsKeyAsync(final Object key) {
        this.checkState();
        return this.transactionalMap.containsKeyAsync(key);
    }
    
    @Override
    public RFuture<Boolean> containsValueAsync(final Object value) {
        this.checkState();
        return this.transactionalMap.containsValueAsync(value);
    }
    
    @Override
    protected RFuture<V> addAndGetOperationAsync(final K key, final Number value) {
        this.checkState();
        return this.transactionalMap.addAndGetOperationAsync(key, value);
    }
    
    @Override
    protected RFuture<V> putIfExistsOperationAsync(final K key, final V value) {
        this.checkState();
        return this.transactionalMap.putIfExistsOperationAsync(key, value);
    }
    
    @Override
    protected RFuture<V> putIfAbsentOperationAsync(final K key, final V value) {
        this.checkState();
        return this.transactionalMap.putIfAbsentOperationAsync(key, value);
    }
    
    @Override
    protected RFuture<V> putOperationAsync(final K key, final V value) {
        this.checkState();
        return this.transactionalMap.putOperationAsync(key, value);
    }
    
    @Override
    protected RFuture<Boolean> fastPutIfExistsOperationAsync(final K key, final V value) {
        this.checkState();
        return this.transactionalMap.fastPutIfExistsOperationAsync(key, value);
    }
    
    @Override
    protected RFuture<Boolean> fastPutIfAbsentOperationAsync(final K key, final V value) {
        this.checkState();
        return this.transactionalMap.fastPutIfAbsentOperationAsync(key, value);
    }
    
    @Override
    protected RFuture<Boolean> fastPutOperationAsync(final K key, final V value) {
        this.checkState();
        return this.transactionalMap.fastPutOperationAsync(key, value);
    }
    
    @Override
    protected RFuture<Long> fastRemoveOperationAsync(final K... keys) {
        this.checkState();
        return this.transactionalMap.fastRemoveOperationAsync(keys);
    }
    
    @Override
    public RFuture<Integer> valueSizeAsync(final K key) {
        this.checkState();
        return this.transactionalMap.valueSizeAsync(key);
    }
    
    @Override
    public RFuture<V> getOperationAsync(final K key) {
        this.checkState();
        return this.transactionalMap.getOperationAsync(key);
    }
    
    @Override
    public RFuture<Set<K>> readAllKeySetAsync() {
        this.checkState();
        return this.transactionalMap.readAllKeySetAsync();
    }
    
    @Override
    public RFuture<Set<Map.Entry<K, V>>> readAllEntrySetAsync() {
        this.checkState();
        return this.transactionalMap.readAllEntrySetAsync();
    }
    
    @Override
    public RFuture<Collection<V>> readAllValuesAsync() {
        this.checkState();
        return this.transactionalMap.readAllValuesAsync();
    }
    
    @Override
    public RFuture<Map<K, V>> readAllMapAsync() {
        this.checkState();
        return this.transactionalMap.readAllMapAsync();
    }
    
    @Override
    public RFuture<Map<K, V>> getAllOperationAsync(final Set<K> keys) {
        this.checkState();
        return this.transactionalMap.getAllOperationAsync(keys);
    }
    
    @Override
    protected RFuture<V> removeOperationAsync(final K key) {
        this.checkState();
        return this.transactionalMap.removeOperationAsync(key);
    }
    
    @Override
    public Set<K> keySet(final String pattern, final int count) {
        this.checkState();
        return this.transactionalMap.keySet(pattern, count);
    }
    
    @Override
    protected RFuture<Boolean> removeOperationAsync(final Object key, final Object value) {
        this.checkState();
        return this.transactionalMap.removeOperationAsync(key, value);
    }
    
    @Override
    protected RFuture<Void> putAllOperationAsync(final Map<? extends K, ? extends V> entries) {
        this.checkState();
        return this.transactionalMap.putAllOperationAsync(entries);
    }
    
    @Override
    protected RFuture<Boolean> replaceOperationAsync(final K key, final V oldValue, final V newValue) {
        this.checkState();
        return this.transactionalMap.replaceOperationAsync(key, oldValue, newValue);
    }
    
    @Override
    public RFuture<Boolean> touchAsync() {
        this.checkState();
        return this.transactionalMap.touchAsync(this.commandExecutor);
    }
    
    @Override
    public RFuture<Boolean> isExistsAsync() {
        this.checkState();
        return this.transactionalMap.isExistsAsync();
    }
    
    @Override
    public RFuture<Boolean> unlinkAsync() {
        return this.transactionalMap.unlinkAsync(this.commandExecutor);
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        this.checkState();
        return this.transactionalMap.deleteAsync(this.commandExecutor);
    }
    
    @Override
    protected RFuture<V> replaceOperationAsync(final K key, final V value) {
        this.checkState();
        return this.transactionalMap.replaceOperationAsync(key, value);
    }
    
    protected void checkState() {
        if (this.executed.get()) {
            throw new IllegalStateException("Unable to execute operation. Transaction is in finished state!");
        }
    }
    
    @Override
    public RFuture<Void> loadAllAsync(final boolean replaceExistingValues, final int parallelism) {
        throw new UnsupportedOperationException("loadAll method is not supported in transaction");
    }
    
    @Override
    public RFuture<Void> loadAllAsync(final Set<? extends K> keys, final boolean replaceExistingValues, final int parallelism) {
        throw new UnsupportedOperationException("loadAll method is not supported in transaction");
    }
    
    @Override
    public RLock getFairLock(final K key) {
        throw new UnsupportedOperationException("getFairLock method is not supported in transaction");
    }
    
    @Override
    public RCountDownLatch getCountDownLatch(final K key) {
        throw new UnsupportedOperationException("getCountDownLatch method is not supported in transaction");
    }
    
    @Override
    public RPermitExpirableSemaphore getPermitExpirableSemaphore(final K key) {
        throw new UnsupportedOperationException("getPermitExpirableSemaphore method is not supported in transaction");
    }
    
    @Override
    public RSemaphore getSemaphore(final K key) {
        throw new UnsupportedOperationException("getSemaphore method is not supported in transaction");
    }
    
    @Override
    public RLock getLock(final K key) {
        throw new UnsupportedOperationException("getLock method is not supported in transaction");
    }
    
    @Override
    public RReadWriteLock getReadWriteLock(final K key) {
        throw new UnsupportedOperationException("getReadWriteLock method is not supported in transaction");
    }
}
