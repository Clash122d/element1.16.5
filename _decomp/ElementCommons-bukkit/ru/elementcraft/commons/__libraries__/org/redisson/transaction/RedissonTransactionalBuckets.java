// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMultiLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import java.util.ArrayList;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RKeys;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonKeys;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket.BucketsTrySetOperation;
import java.util.Iterator;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket.BucketSetOperation;
import java.util.concurrent.CompletionStage;
import java.util.Set;
import java.util.LinkedHashMap;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBuckets;

public class RedissonTransactionalBuckets extends RedissonBuckets
{
    static final Object NULL;
    private final long timeout;
    private final AtomicBoolean executed;
    private final List<TransactionalOperation> operations;
    private final Map<String, Object> state;
    private final String transactionId;
    
    public RedissonTransactionalBuckets(final CommandAsyncExecutor commandExecutor, final long timeout, final List<TransactionalOperation> operations, final AtomicBoolean executed, final String transactionId) {
        super(commandExecutor);
        this.state = new HashMap<String, Object>();
        this.timeout = timeout;
        this.operations = operations;
        this.executed = executed;
        this.transactionId = transactionId;
    }
    
    public RedissonTransactionalBuckets(final Codec codec, final CommandAsyncExecutor commandExecutor, final long timeout, final List<TransactionalOperation> operations, final AtomicBoolean executed, final String transactionId) {
        super(codec, commandExecutor);
        this.state = new HashMap<String, Object>();
        this.timeout = timeout;
        this.operations = operations;
        this.executed = executed;
        this.transactionId = transactionId;
    }
    
    @Override
    public <V> RFuture<Map<String, V>> getAsync(final String... keys) {
        this.checkState();
        if (keys.length == 0) {
            return new CompletableFutureWrapper<Map<String, V>>(Collections.emptyMap());
        }
        final Set<String> keysToLoad = new HashSet<String>();
        final Map<String, V> map = new LinkedHashMap<String, V>();
        for (final String key : keys) {
            final Object value = this.state.get(key);
            if (value != null) {
                if (value != RedissonTransactionalBuckets.NULL) {
                    map.put(key, (V)value);
                }
            }
            else {
                keysToLoad.add(key);
            }
        }
        if (keysToLoad.isEmpty()) {
            return new CompletableFutureWrapper<Map<String, V>>(map);
        }
        final CompletionStage<Map<String, V>> f = super.getAsync((String[])keysToLoad.toArray(new String[0])).thenApply(res -> {
            map.putAll(res);
            return map;
        });
        return new CompletableFutureWrapper<Map<String, V>>(f);
    }
    
    @Override
    public RFuture<Void> setAsync(final Map<String, ?> buckets) {
        this.checkState();
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(() -> {
            buckets.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<String, ?> entry = iterator.next();
                this.operations.add(new BucketSetOperation<Object>(entry.getKey(), this.getLockName(entry.getKey()), this.codec, entry.getValue(), this.transactionId, currentThreadId));
                if (entry.getValue() == null) {
                    this.state.put(entry.getKey(), RedissonTransactionalBuckets.NULL);
                }
                else {
                    this.state.put(entry.getKey(), entry.getValue());
                }
            }
            return CompletableFuture.completedFuture((Object)null);
        }, (Collection<String>)buckets.keySet());
    }
    
    @Override
    public RFuture<Boolean> trySetAsync(final Map<String, ?> buckets) {
        this.checkState();
        return this.executeLocked(() -> {
            final Set<String> keysToSet = new HashSet<String>();
            buckets.keySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String key = iterator.next();
                final Object value = this.state.get(key);
                if (value != null) {
                    if (value != RedissonTransactionalBuckets.NULL) {
                        this.operations.add(new BucketsTrySetOperation(this.codec, buckets, this.transactionId));
                        return CompletableFuture.completedFuture(false);
                    }
                    else {
                        continue;
                    }
                }
                else {
                    keysToSet.add(key);
                }
            }
            if (keysToSet.isEmpty()) {
                this.operations.add(new BucketsTrySetOperation(this.codec, buckets, this.transactionId));
                this.state.putAll(buckets);
                return CompletableFuture.completedFuture(true);
            }
            else {
                final RKeys keys = new RedissonKeys(this.commandExecutor);
                final String[] ks = keysToSet.toArray(new String[keysToSet.size()]);
                return keys.countExistsAsync(ks).thenApply(res -> {
                    this.operations.add(new BucketsTrySetOperation(this.codec, buckets, this.transactionId));
                    if (res == 0L) {
                        this.state.putAll(buckets);
                        return Boolean.valueOf(true);
                    }
                    else {
                        return Boolean.valueOf(false);
                    }
                });
            }
        }, buckets.keySet());
    }
    
    protected <R> RFuture<R> executeLocked(final Supplier<CompletionStage<R>> runnable, final Collection<String> keys) {
        final List<RLock> locks = new ArrayList<RLock>(keys.size());
        for (final String key : keys) {
            final RLock lock = this.getLock(key);
            locks.add(lock);
        }
        final RedissonMultiLock multiLock = new RedissonMultiLock((RLock[])locks.toArray(new RLock[0]));
        final long threadId = Thread.currentThread().getId();
        final CompletionStage<R> f = multiLock.lockAsync(this.timeout, TimeUnit.MILLISECONDS).thenCompose(res -> runnable.get()).whenComplete((r, e) -> {
            if (e != null) {
                multiLock.unlockAsync(threadId);
            }
            return;
        });
        return new CompletableFutureWrapper<R>(f);
    }
    
    private RLock getLock(final String name) {
        return new RedissonTransactionalLock(this.commandExecutor, this.getLockName(name), this.transactionId);
    }
    
    private String getLockName(final String name) {
        return name + ":transaction_lock";
    }
    
    protected void checkState() {
        if (this.executed.get()) {
            throw new IllegalStateException("Unable to execute operation. Transaction is in finished state!");
        }
    }
    
    static {
        NULL = new Object();
    }
}
