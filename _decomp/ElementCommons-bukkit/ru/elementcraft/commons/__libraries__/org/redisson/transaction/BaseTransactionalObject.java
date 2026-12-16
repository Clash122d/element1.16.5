// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMultiLock;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CompletionStage;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class BaseTransactionalObject
{
    final String transactionId;
    final String lockName;
    final CommandAsyncExecutor commandExecutor;
    
    public BaseTransactionalObject(final String transactionId, final String lockName, final CommandAsyncExecutor commandExecutor) {
        this.transactionId = transactionId;
        this.lockName = lockName;
        this.commandExecutor = commandExecutor;
    }
    
    public RFuture<Boolean> moveAsync(final int database) {
        throw new UnsupportedOperationException("move method is not supported in transaction");
    }
    
    public RFuture<Void> migrateAsync(final String host, final int port, final int database) {
        throw new UnsupportedOperationException("migrate method is not supported in transaction");
    }
    
    protected RLock getWriteLock() {
        return new RedissonTransactionalWriteLock(this.commandExecutor, this.lockName, this.transactionId);
    }
    
    protected RLock getReadLock() {
        return new RedissonTransactionalReadLock(this.commandExecutor, this.lockName, this.transactionId);
    }
    
    protected static String getLockName(final String name) {
        return name + ":transaction_lock";
    }
    
    protected <R> RFuture<R> executeLocked(final long timeout, final Supplier<CompletionStage<R>> runnable, final RLock lock) {
        return this.executeLocked(Thread.currentThread().getId(), timeout, runnable, lock);
    }
    
    protected <R> RFuture<R> executeLocked(final long threadId, final long timeout, final Supplier<CompletionStage<R>> runnable, final RLock lock) {
        final CompletionStage<R> f = lock.lockAsync(timeout, TimeUnit.MILLISECONDS, threadId).thenCompose(res -> runnable.get());
        return new CompletableFutureWrapper<R>(f);
    }
    
    protected <R> RFuture<R> executeLocked(final long timeout, final Supplier<CompletionStage<R>> runnable, final List<RLock> locks) {
        final RedissonMultiLock multiLock = new RedissonMultiLock((RLock[])locks.toArray(new RLock[0]));
        final long threadId = Thread.currentThread().getId();
        final CompletionStage<R> f = multiLock.lockAsync(timeout, TimeUnit.MILLISECONDS).thenCompose(res -> runnable.get()).whenComplete((r, e) -> {
            if (e != null) {
                multiLock.unlockAsync(threadId);
            }
            return;
        });
        return new CompletableFutureWrapper<R>(f);
    }
}
