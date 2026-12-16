// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import java.util.concurrent.CompletionStage;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket.BucketTrySetOperation;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket.BucketSetOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket.BucketGetAndDeleteOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket.BucketGetAndSetOperation;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.bucket.BucketCompareAndSetOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.DeleteOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.UnlinkOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TouchOperation;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.ClearExpireOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.ExpireAtOperation;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.ExpireOperation;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation.TransactionalOperation;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBucket;

public class RedissonTransactionalBucket<V> extends RedissonBucket<V>
{
    static final Object NULL;
    private long timeout;
    private final AtomicBoolean executed;
    private final List<TransactionalOperation> operations;
    private Object state;
    private boolean hasExpiration;
    private final String transactionId;
    
    public RedissonTransactionalBucket(final CommandAsyncExecutor commandExecutor, final long timeout, final String name, final List<TransactionalOperation> operations, final AtomicBoolean executed, final String transactionId) {
        super(commandExecutor, name);
        this.operations = operations;
        this.executed = executed;
        this.transactionId = transactionId;
        this.timeout = timeout;
    }
    
    public RedissonTransactionalBucket(final Codec codec, final CommandAsyncExecutor commandExecutor, final long timeout, final String name, final List<TransactionalOperation> operations, final AtomicBoolean executed, final String transactionId) {
        super(codec, commandExecutor, name);
        this.operations = operations;
        this.executed = executed;
        this.transactionId = transactionId;
        this.timeout = timeout;
    }
    
    @Override
    protected RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        this.checkState();
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(() -> {
            if (this.state != null) {
                this.operations.add(new ExpireOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId, timeToLive, timeUnit, param, keys));
                this.hasExpiration = true;
                return CompletableFuture.completedFuture(this.state != RedissonTransactionalBucket.NULL);
            }
            else {
                return this.isExistsAsync().thenApply(res -> {
                    this.operations.add(new ExpireOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId, timeToLive, timeUnit, param, keys));
                    this.hasExpiration = res;
                    return res;
                });
            }
        });
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        this.checkState();
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(() -> {
            if (this.state != null) {
                this.operations.add(new ExpireAtOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId, timestamp, param, keys));
                this.hasExpiration = true;
                return CompletableFuture.completedFuture(this.state != RedissonTransactionalBucket.NULL);
            }
            else {
                return this.isExistsAsync().thenApply(res -> {
                    this.operations.add(new ExpireAtOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId, timestamp, param, keys));
                    this.hasExpiration = res;
                    return res;
                });
            }
        });
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        this.checkState();
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(() -> {
            if (this.hasExpiration) {
                this.operations.add(new ClearExpireOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId));
                this.hasExpiration = false;
                return CompletableFuture.completedFuture(true);
            }
            else {
                return this.remainTimeToLiveAsync().thenApply(res -> {
                    this.operations.add(new ClearExpireOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId));
                    this.hasExpiration = false;
                    return Boolean.valueOf(res > 0L);
                });
            }
        });
    }
    
    @Override
    public RFuture<Boolean> moveAsync(final int database) {
        throw new UnsupportedOperationException("moveAsync method is not supported in transaction");
    }
    
    @Override
    public RFuture<Void> migrateAsync(final String host, final int port, final int database, final long timeout) {
        throw new UnsupportedOperationException("migrateAsync method is not supported in transaction");
    }
    
    @Override
    public RFuture<Long> sizeAsync() {
        this.checkState();
        if (this.state == null) {
            return super.sizeAsync();
        }
        if (this.state == RedissonTransactionalBucket.NULL) {
            return new CompletableFutureWrapper<Long>(0L);
        }
        final ByteBuf buf = this.encode(this.state);
        final long size = buf.readableBytes();
        buf.release();
        return new CompletableFutureWrapper<Long>(size);
    }
    
    @Override
    public RFuture<Boolean> isExistsAsync() {
        this.checkState();
        if (this.state != null) {
            return new CompletableFutureWrapper<Boolean>(this.state != RedissonTransactionalBucket.NULL);
        }
        return super.isExistsAsync();
    }
    
    @Override
    public RFuture<Boolean> touchAsync() {
        this.checkState();
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(() -> {
            if (this.state != null) {
                this.operations.add(new TouchOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId));
                return CompletableFuture.completedFuture(this.state != RedissonTransactionalBucket.NULL);
            }
            else {
                return this.isExistsAsync().thenApply(res -> {
                    this.operations.add(new TouchOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId));
                    return res;
                });
            }
        });
    }
    
    @Override
    public RFuture<Boolean> unlinkAsync() {
        this.checkState();
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(() -> {
            if (this.state != null) {
                this.operations.add(new UnlinkOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId));
                if (this.state == RedissonTransactionalBucket.NULL) {
                    return CompletableFuture.completedFuture(false);
                }
                else {
                    this.state = RedissonTransactionalBucket.NULL;
                    return CompletableFuture.completedFuture(true);
                }
            }
            else {
                return this.isExistsAsync().thenApply(res -> {
                    this.operations.add(new UnlinkOperation(this.getName(), this.getLockName(), currentThreadId, this.transactionId));
                    this.state = RedissonTransactionalBucket.NULL;
                    return res;
                });
            }
        });
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        this.checkState();
        final long threadId = Thread.currentThread().getId();
        return this.executeLocked(() -> {
            if (this.state != null) {
                this.operations.add(new DeleteOperation(this.getName(), this.getLockName(), this.transactionId, threadId));
                if (this.state == RedissonTransactionalBucket.NULL) {
                    return CompletableFuture.completedFuture(false);
                }
                else {
                    this.state = RedissonTransactionalBucket.NULL;
                    return CompletableFuture.completedFuture(true);
                }
            }
            else {
                return this.isExistsAsync().thenApply(res -> {
                    this.operations.add(new DeleteOperation(this.getName(), this.getLockName(), this.transactionId, threadId));
                    this.state = RedissonTransactionalBucket.NULL;
                    return res;
                });
            }
        });
    }
    
    @Override
    public RFuture<V> getAsync() {
        this.checkState();
        if (this.state == null) {
            return super.getAsync();
        }
        if (this.state == RedissonTransactionalBucket.NULL) {
            return new CompletableFutureWrapper<V>((V)null);
        }
        return new CompletableFutureWrapper<V>((V)this.state);
    }
    
    @Override
    public RFuture<Boolean> compareAndSetAsync(final V expect, final V update) {
        this.checkState();
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(() -> {
            if (this.state != null) {
                this.operations.add(new BucketCompareAndSetOperation<Object>(this.getName(), this.getLockName(), this.getCodec(), expect, update, this.transactionId, currentThreadId));
                if ((this.state == RedissonTransactionalBucket.NULL && expect == null) || this.isEquals(this.state, expect)) {
                    this.state = Optional.ofNullable(update).orElse(RedissonTransactionalBucket.NULL);
                    return CompletableFuture.completedFuture(true);
                }
                else {
                    return CompletableFuture.completedFuture(false);
                }
            }
            else {
                return this.getAsync().thenApply(res -> {
                    this.operations.add(new BucketCompareAndSetOperation<Object>(this.getName(), this.getLockName(), this.getCodec(), expect, update, this.transactionId, currentThreadId));
                    if ((res == null && expect == null) || this.isEquals(res, expect)) {
                        this.state = Optional.ofNullable(update).orElse(RedissonTransactionalBucket.NULL);
                        return Boolean.valueOf(true);
                    }
                    else {
                        return Boolean.valueOf(false);
                    }
                });
            }
        });
    }
    
    @Override
    public RFuture<V> getAndSetAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        return this.getAndSet(value, new BucketGetAndSetOperation<Object>(this.getName(), this.getLockName(), this.getCodec(), value, timeToLive, timeUnit, this.transactionId));
    }
    
    @Override
    public RFuture<V> getAndSetAsync(final V value) {
        return this.getAndSet(value, new BucketGetAndSetOperation<Object>(this.getName(), this.getLockName(), this.getCodec(), value, this.transactionId));
    }
    
    private RFuture<V> getAndSet(final V newValue, final TransactionalOperation operation) {
        this.checkState();
        return this.executeLocked(() -> {
            if (this.state != null) {
                final Object prevValue = Optional.of(this.state).filter(s -> s != RedissonTransactionalBucket.NULL).orElse(null);
                this.operations.add(operation);
                this.state = Optional.ofNullable(newValue).orElse(RedissonTransactionalBucket.NULL);
                return CompletableFuture.completedFuture(prevValue);
            }
            else {
                return this.getAsync().thenApply(res -> {
                    this.state = Optional.ofNullable(newValue).orElse(RedissonTransactionalBucket.NULL);
                    this.operations.add(operation);
                    return res;
                });
            }
        });
    }
    
    @Override
    public RFuture<V> getAndDeleteAsync() {
        this.checkState();
        final long currentThreadId = Thread.currentThread().getId();
        return this.executeLocked(() -> {
            if (this.state != null) {
                final Object prevValue = Optional.of(this.state).filter(s -> s != RedissonTransactionalBucket.NULL).orElse(null);
                this.operations.add(new BucketGetAndDeleteOperation<Object>(this.getName(), this.getLockName(), this.getCodec(), this.transactionId, currentThreadId));
                this.state = RedissonTransactionalBucket.NULL;
                return CompletableFuture.completedFuture(prevValue);
            }
            else {
                return this.getAsync().thenApply(res -> {
                    this.state = RedissonTransactionalBucket.NULL;
                    this.operations.add(new BucketGetAndDeleteOperation<Object>(this.getName(), this.getLockName(), this.getCodec(), this.transactionId, currentThreadId));
                    return res;
                });
            }
        });
    }
    
    @Override
    public RFuture<Void> setAsync(final V newValue) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.setAsync(newValue, new BucketSetOperation(this.getName(), this.getLockName(), this.getCodec(), newValue, this.transactionId, currentThreadId));
    }
    
    private RFuture<Void> setAsync(final V newValue, final BucketSetOperation operation) {
        this.checkState();
        return this.executeLocked(() -> {
            this.hasExpiration = (operation.getTimeUnit() != null);
            this.operations.add(operation);
            this.state = Optional.ofNullable(newValue).orElse(RedissonTransactionalBucket.NULL);
            return CompletableFuture.completedFuture((Object)null);
        });
    }
    
    @Override
    public RFuture<Void> setAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.setAsync(value, new BucketSetOperation(this.getName(), this.getLockName(), this.getCodec(), value, timeToLive, timeUnit, this.transactionId, currentThreadId));
    }
    
    @Override
    public RFuture<Void> setAsync(final V value, final Duration duration) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.setAsync(value, new BucketSetOperation(this.getName(), this.getLockName(), this.getCodec(), value, duration.toMillis(), TimeUnit.MILLISECONDS, this.transactionId, currentThreadId));
    }
    
    @Override
    public RFuture<Boolean> trySetAsync(final V newValue) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.trySet(newValue, new BucketTrySetOperation(this.getName(), this.getLockName(), this.getCodec(), newValue, this.transactionId, currentThreadId));
    }
    
    @Override
    public RFuture<Boolean> trySetAsync(final V value, final long timeToLive, final TimeUnit timeUnit) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.trySet(value, new BucketTrySetOperation(this.getName(), this.getLockName(), this.getCodec(), value, timeToLive, timeUnit, this.transactionId, currentThreadId));
    }
    
    private RFuture<Boolean> trySet(final V newValue, final BucketTrySetOperation operation) {
        this.checkState();
        return this.executeLocked(() -> {
            if (this.state != null) {
                this.operations.add(operation);
                if (this.state == RedissonTransactionalBucket.NULL) {
                    this.state = Optional.ofNullable(newValue).orElse(RedissonTransactionalBucket.NULL);
                    this.hasExpiration = (operation.getTimeUnit() != null);
                    return CompletableFuture.completedFuture(true);
                }
                else {
                    return CompletableFuture.completedFuture(false);
                }
            }
            else {
                return this.getAsync().thenApply(res -> {
                    this.operations.add(operation);
                    if (res == null) {
                        this.hasExpiration = (operation.getTimeUnit() != null);
                        this.state = Optional.ofNullable(newValue).orElse(RedissonTransactionalBucket.NULL);
                        return Boolean.valueOf(true);
                    }
                    else {
                        return Boolean.valueOf(false);
                    }
                });
            }
        });
    }
    
    private boolean isEquals(final Object value, final Object oldValue) {
        final ByteBuf valueBuf = this.encode(value);
        final ByteBuf oldValueBuf = this.encode(oldValue);
        try {
            return valueBuf.equals((Object)oldValueBuf);
        }
        finally {
            valueBuf.readableBytes();
            oldValueBuf.readableBytes();
        }
    }
    
    protected <R> RFuture<R> executeLocked(final Supplier<CompletionStage<R>> runnable) {
        final RLock lock = this.getLock();
        final CompletionStage<R> f = lock.lockAsync(this.timeout, TimeUnit.MILLISECONDS).thenCompose(res -> runnable.get());
        return new CompletableFutureWrapper<R>(f);
    }
    
    private RLock getLock() {
        return new RedissonTransactionalLock(this.commandExecutor, this.getLockName(), this.transactionId);
    }
    
    private String getLockName() {
        return this.getName() + ":transaction_lock";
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
