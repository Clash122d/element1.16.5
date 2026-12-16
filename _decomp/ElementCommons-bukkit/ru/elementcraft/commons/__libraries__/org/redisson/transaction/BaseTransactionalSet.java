// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.ExpireAtOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.ExpireOperation;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.ClearExpireOperation;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.set.MoveOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;
import java.util.concurrent.CompletionStage;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.DeleteOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TouchOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.UnlinkOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCollectionAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.HashValue;
import java.util.Map;

public abstract class BaseTransactionalSet<V> extends BaseTransactionalObject
{
    static final Object NULL;
    private final long timeout;
    final Map<HashValue, Object> state;
    final List<TransactionalOperation> operations;
    final RCollectionAsync<V> set;
    final RObject object;
    final String name;
    Boolean deleted;
    boolean hasExpiration;
    
    public BaseTransactionalSet(final CommandAsyncExecutor commandExecutor, final long timeout, final List<TransactionalOperation> operations, final RCollectionAsync<V> set, final String transactionId) {
        super(transactionId, BaseTransactionalObject.getLockName(((RObject)set).getName()), commandExecutor);
        this.state = new HashMap<HashValue, Object>();
        this.timeout = timeout;
        this.operations = operations;
        this.set = set;
        this.object = (RObject)set;
        this.name = this.object.getName();
    }
    
    private HashValue toHash(final Object value) {
        final ByteBuf state = ((RedissonObject)this.set).encode(value);
        try {
            return new HashValue(Hash.hash128(state));
        }
        finally {
            state.release();
        }
    }
    
    public RFuture<Boolean> isExistsAsync() {
        if (this.deleted != null) {
            return new CompletableFutureWrapper<Boolean>(!this.deleted);
        }
        return this.set.isExistsAsync();
    }
    
    public RFuture<Boolean> unlinkAsync() {
        final long currentThreadId = Thread.currentThread().getId();
        return this.deleteAsync(new UnlinkOperation(this.name, null, this.lockName, currentThreadId, this.transactionId));
    }
    
    public RFuture<Boolean> touchAsync() {
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(this.timeout, () -> {
            if (this.deleted != null && this.deleted) {
                this.operations.add(new TouchOperation(this.name, null, this.lockName, currentThreadId, this.transactionId));
                return new CompletableFutureWrapper(false);
            }
            else {
                return (CompletionStage<V>)this.set.isExistsAsync().thenApply(exists -> {
                    this.operations.add(new TouchOperation(this.name, null, this.lockName, currentThreadId, this.transactionId));
                    if (!exists) {
                        return Boolean.valueOf(this.isExists());
                    }
                    else {
                        return Boolean.valueOf(true);
                    }
                });
            }
        }, this.getWriteLock());
    }
    
    public RFuture<Boolean> deleteAsync() {
        final long currentThreadId = Thread.currentThread().getId();
        return this.deleteAsync(new DeleteOperation(this.name, null, this.lockName, this.transactionId, currentThreadId));
    }
    
    protected RFuture<Boolean> deleteAsync(final TransactionalOperation operation) {
        return this.executeLocked(this.timeout, () -> {
            if (this.deleted != null) {
                this.operations.add(operation);
                final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
                result.complete(!this.deleted);
                this.deleted = true;
                return result;
            }
            else {
                return this.set.isExistsAsync().thenApply(res -> {
                    this.operations.add(operation);
                    this.state.replaceAll((k, v) -> BaseTransactionalSet.NULL);
                    this.deleted = true;
                    return res;
                });
            }
        }, this.getWriteLock());
    }
    
    public RFuture<Boolean> containsAsync(final Object value) {
        for (final Object val : this.state.values()) {
            if (val != BaseTransactionalSet.NULL && this.isEqual(val, value)) {
                return new CompletableFutureWrapper<Boolean>(true);
            }
        }
        return this.set.containsAsync(value);
    }
    
    protected abstract ScanResult<Object> scanIteratorSource(final String p0, final RedisClient p1, final String p2, final String p3, final int p4);
    
    protected ScanResult<Object> scanIterator(final String name, final RedisClient client, final String startPos, final String pattern, final int count) {
        final ScanResult<Object> res = this.scanIteratorSource(name, client, startPos, pattern, count);
        final Map<HashValue, Object> newstate = new HashMap<HashValue, Object>(this.state);
        final Iterator<Object> iterator = res.getValues().iterator();
        while (iterator.hasNext()) {
            final Object entry = iterator.next();
            final Object value = newstate.remove(this.toHash(entry));
            if (value == BaseTransactionalSet.NULL) {
                iterator.remove();
            }
        }
        if ("0".equals(startPos)) {
            for (final Map.Entry<HashValue, Object> entry2 : newstate.entrySet()) {
                if (entry2.getValue() == BaseTransactionalSet.NULL) {
                    continue;
                }
                res.getValues().add(entry2.getValue());
            }
        }
        return res;
    }
    
    protected abstract RFuture<Set<V>> readAllAsyncSource();
    
    public RFuture<Set<V>> readAllAsync() {
        final RFuture<Set<V>> future = this.readAllAsyncSource();
        final CompletionStage<Set<V>> f = future.thenApply(res -> {
            final Map<HashValue, Object> newstate = new HashMap<HashValue, Object>(this.state);
            final Iterator<V> iterator = res.iterator();
            while (iterator.hasNext()) {
                final V key = iterator.next();
                final Object value = newstate.remove(this.toHash(key));
                if (value == BaseTransactionalSet.NULL) {
                    iterator.remove();
                }
            }
            newstate.values().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Object value2 = iterator2.next();
                if (value2 == BaseTransactionalSet.NULL) {
                    continue;
                }
                else {
                    res.add(value2);
                }
            }
            return res;
        });
        return new CompletableFutureWrapper<Set<V>>(f);
    }
    
    public RFuture<Boolean> addAsync(final V value) {
        final long threadId = Thread.currentThread().getId();
        final TransactionalOperation operation = this.createAddOperation(value, threadId);
        return this.addAsync(value, operation);
    }
    
    public RFuture<Boolean> addAsync(final V value, final TransactionalOperation operation) {
        return this.executeLocked(value, () -> {
            final HashValue keyHash = this.toHash(value);
            final Object entry = this.state.get(keyHash);
            if (entry != null) {
                this.operations.add(operation);
                this.state.put(keyHash, value);
                if (this.deleted != null) {
                    this.deleted = false;
                }
                return CompletableFuture.completedFuture(entry == BaseTransactionalSet.NULL);
            }
            else {
                return this.set.containsAsync(value).thenApply(res -> {
                    this.operations.add(operation);
                    this.state.put(keyHash, value);
                    if (this.deleted != null) {
                        this.deleted = false;
                    }
                    return Boolean.valueOf(!res);
                });
            }
        });
    }
    
    protected abstract TransactionalOperation createAddOperation(final V p0, final long p1);
    
    public RFuture<V> removeRandomAsync() {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> removeRandomAsync(final int amount) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Boolean> moveAsync(final String destination, final V value) {
        final RSet<V> destinationSet = new RedissonSet<V>(this.object.getCodec(), this.commandExecutor, destination, null);
        final RLock destinationLock = this.getLock(destinationSet, value);
        final RLock lock = this.getLock(this.set, value);
        final List<RLock> locks = Arrays.asList(destinationLock, lock);
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(this.timeout, () -> {
            final HashValue keyHash = this.toHash(value);
            final Object currentValue = this.state.get(keyHash);
            if (currentValue != null) {
                this.operations.add(this.createMoveOperation(destination, value, threadId));
                if (currentValue == BaseTransactionalSet.NULL) {
                    return CompletableFuture.completedFuture(false);
                }
                else {
                    this.state.put(keyHash, BaseTransactionalSet.NULL);
                    return CompletableFuture.completedFuture(true);
                }
            }
            else {
                return this.set.containsAsync(value).thenApply(r -> {
                    this.operations.add(this.createMoveOperation(destination, value, threadId));
                    if (r) {
                        this.state.put(keyHash, BaseTransactionalSet.NULL);
                    }
                    return r;
                });
            }
        }, locks);
    }
    
    protected abstract MoveOperation createMoveOperation(final String p0, final V p1, final long p2);
    
    private RLock getLock(final RCollectionAsync<V> set, final V value) {
        final String lockName = ((RedissonObject)set).getLockByValue(value, "lock");
        return new RedissonTransactionalLock(this.commandExecutor, lockName, this.transactionId);
    }
    
    public RFuture<Boolean> removeAsync(final Object value) {
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(value, () -> {
            final HashValue keyHash = this.toHash(value);
            final Object currentValue = this.state.get(keyHash);
            if (currentValue != null) {
                this.operations.add(this.createRemoveOperation(value, threadId));
                if (currentValue == BaseTransactionalSet.NULL) {
                    return CompletableFuture.completedFuture(false);
                }
                else {
                    this.state.put(keyHash, BaseTransactionalSet.NULL);
                    return CompletableFuture.completedFuture(true);
                }
            }
            else {
                return this.set.containsAsync(value).thenApply(res -> {
                    this.operations.add(this.createRemoveOperation(value, threadId));
                    if (res) {
                        this.state.put(keyHash, BaseTransactionalSet.NULL);
                    }
                    return res;
                });
            }
        });
    }
    
    protected abstract TransactionalOperation createRemoveOperation(final Object p0, final long p1);
    
    public RFuture<Boolean> containsAllAsync(final Collection<?> c) {
        final List<Object> coll = new ArrayList<Object>(c);
        final Iterator<Object> iterator = coll.iterator();
        while (iterator.hasNext()) {
            final Object value = iterator.next();
            for (final Object val : this.state.values()) {
                if (val != BaseTransactionalSet.NULL && this.isEqual(val, value)) {
                    iterator.remove();
                    break;
                }
            }
        }
        return this.set.containsAllAsync(coll);
    }
    
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(() -> this.containsAllAsync(c).thenApply(res -> {
            c.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final V value = iterator.next();
                this.operations.add(this.createAddOperation(value, threadId));
                final HashValue keyHash = this.toHash(value);
                this.state.put(keyHash, value);
            }
            if (this.deleted != null) {
                this.deleted = false;
            }
            return Boolean.valueOf(!res);
        }), c);
    }
    
    public RFuture<Boolean> retainAllAsync(final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(() -> this.containsAllAsync(c).thenApply(res -> {
            c.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Object value = iterator.next();
                this.operations.add(this.createRemoveOperation(value, threadId));
                final HashValue keyHash = this.toHash(value);
                this.state.put(keyHash, BaseTransactionalSet.NULL);
            }
            return Boolean.valueOf(!res);
        }), c);
    }
    
    public RFuture<Integer> unionAsync(final String... names) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Integer> diffAsync(final String... names) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Integer> intersectionAsync(final String... names) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readSortAsync(final SortOrder order) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readSortAsync(final SortOrder order, final int offset, final int count) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readSortAsync(final String byPattern, final SortOrder order) {
        throw new UnsupportedOperationException();
    }
    
    public <T> RFuture<Collection<T>> readSortAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readSortAlphaAsync(final SortOrder order) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readSortAlphaAsync(final SortOrder order, final int offset, final int count) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readSortAlphaAsync(final String byPattern, final SortOrder order) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readSortAlphaAsync(final String byPattern, final SortOrder order, final int offset, final int count) {
        throw new UnsupportedOperationException();
    }
    
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order) {
        throw new UnsupportedOperationException();
    }
    
    public <T> RFuture<Collection<T>> readSortAlphaAsync(final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Integer> sortToAsync(final String destName, final String byPattern, final List<String> getPatterns, final SortOrder order, final int offset, final int count) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readUnionAsync(final String... names) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readDiffAsync(final String... names) {
        throw new UnsupportedOperationException();
    }
    
    public RFuture<Set<V>> readIntersectionAsync(final String... names) {
        throw new UnsupportedOperationException();
    }
    
    private boolean isEqual(final Object value, final Object oldValue) {
        final ByteBuf valueBuf = ((RedissonObject)this.set).encode(value);
        final ByteBuf oldValueBuf = ((RedissonObject)this.set).encode(oldValue);
        try {
            return valueBuf.equals((Object)oldValueBuf);
        }
        finally {
            valueBuf.release();
            oldValueBuf.release();
        }
    }
    
    protected <R> RFuture<R> executeLocked(final Object value, final Supplier<CompletionStage<R>> runnable) {
        final RLock lock = this.getLock((RCollectionAsync<Object>)this.set, value);
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(threadId, this.timeout, () -> this.executeLocked(threadId, this.timeout, (Supplier<CompletionStage<Object>>)runnable, lock), this.getReadLock());
    }
    
    protected <R> RFuture<R> executeLocked(final Supplier<CompletionStage<R>> runnable, final Collection<?> values) {
        final List<RLock> locks = new ArrayList<RLock>(values.size());
        for (final Object value : values) {
            final RLock lock = this.getLock((RCollectionAsync<Object>)this.set, value);
            locks.add(lock);
        }
        return this.executeLocked(this.timeout, runnable, locks);
    }
    
    public RFuture<Boolean> clearExpireAsync() {
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(this.timeout, () -> {
            if (this.hasExpiration) {
                this.operations.add(new ClearExpireOperation(this.name, null, this.lockName, currentThreadId, this.transactionId));
                this.hasExpiration = false;
                return CompletableFuture.completedFuture(true);
            }
            else {
                return this.set.remainTimeToLiveAsync().thenApply(res -> {
                    this.operations.add(new ClearExpireOperation(this.name, null, this.lockName, currentThreadId, this.transactionId));
                    this.hasExpiration = false;
                    return Boolean.valueOf(res > 0L);
                });
            }
        }, this.getWriteLock());
    }
    
    private boolean isExists() {
        final boolean notExists = this.state.values().stream().noneMatch(v -> v != BaseTransactionalSet.NULL);
        return !notExists;
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(this.timeout, () -> {
            if (this.isExists()) {
                this.operations.add(new ExpireOperation(this.name, null, this.lockName, currentThreadId, this.transactionId, timeToLive, timeUnit, param, keys));
                this.hasExpiration = true;
                return CompletableFuture.completedFuture(true);
            }
            else {
                return this.isExistsAsync().thenApply(res -> {
                    this.operations.add(new ExpireOperation(this.name, null, this.lockName, currentThreadId, this.transactionId, timeToLive, timeUnit, param, keys));
                    this.hasExpiration = res;
                    return res;
                });
            }
        }, this.getWriteLock());
    }
    
    public RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(this.timeout, () -> {
            if (this.isExists()) {
                this.operations.add(new ExpireAtOperation(this.name, null, this.lockName, currentThreadId, this.transactionId, timestamp, param, keys));
                this.hasExpiration = true;
                return CompletableFuture.completedFuture(true);
            }
            else {
                return this.isExistsAsync().thenApply(res -> {
                    this.operations.add(new ExpireAtOperation(this.name, null, this.lockName, currentThreadId, this.transactionId, timestamp, param, keys));
                    this.hasExpiration = res;
                    return res;
                });
            }
        }, this.getWriteLock());
    }
    
    static {
        NULL = new Object();
    }
}
