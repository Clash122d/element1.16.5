// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.IntegerReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapValueDecoder;
import org.slf4j.LoggerFactory;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.renewal.LockRenewalScheduler;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;

public abstract class RedissonBaseLock extends RedissonExpirable implements RLock
{
    private static final Logger log;
    final String id;
    final String entryName;
    final LockRenewalScheduler renewalScheduler;
    private static final RedisCommand<Integer> HGET;
    
    public RedissonBaseLock(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
        this.id = this.getServiceManager().getId();
        this.entryName = this.id + ":" + name;
        this.renewalScheduler = this.getServiceManager().getRenewalScheduler();
    }
    
    protected String getEntryName() {
        return this.entryName;
    }
    
    protected String getLockName(final long threadId) {
        return this.id + ":" + threadId;
    }
    
    protected void scheduleExpirationRenewal(final long threadId) {
        this.renewalScheduler.renewLock(this.getRawName(), threadId, this.getLockName(threadId));
    }
    
    protected void cancelExpirationRenewal(final Long threadId, final Boolean unlockResult) {
        this.renewalScheduler.cancelLockRenewal(this.getRawName(), threadId);
    }
    
    protected final <T> RFuture<T> evalWriteSyncedNoRetryAsync(final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        return this.commandExecutor.syncedEvalNoRetry(key, codec, evalCommandType, script, keys, params);
    }
    
    protected void acquireFailed(final long waitTime, final TimeUnit unit, final long threadId) {
        this.commandExecutor.get(this.acquireFailedAsync(waitTime, unit, threadId));
    }
    
    protected void trySuccessFalse(final long currentThreadId, final CompletableFuture<Boolean> result) {
        this.acquireFailedAsync(-1L, null, currentThreadId).whenComplete((res, e) -> {
            if (e == null) {
                result.complete(false);
            }
            else {
                result.completeExceptionally(e);
            }
        });
    }
    
    protected CompletableFuture<Void> acquireFailedAsync(final long waitTime, final TimeUnit unit, final long threadId) {
        return CompletableFuture.completedFuture((Void)null);
    }
    
    @Override
    public Condition newCondition() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean isLocked() {
        return this.isExists();
    }
    
    @Override
    public RFuture<Boolean> isLockedAsync() {
        return this.isExistsAsync();
    }
    
    @Override
    public boolean isHeldByCurrentThread() {
        return this.isHeldByThread(Thread.currentThread().getId());
    }
    
    @Override
    public boolean isHeldByThread(final long threadId) {
        return this.get(this.isHeldByThreadAsync(threadId));
    }
    
    @Override
    public RFuture<Boolean> isHeldByThreadAsync(final long threadId) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.HEXISTS, this.getRawName(), this.getLockName(threadId));
    }
    
    @Override
    public RFuture<Integer> getHoldCountAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedissonBaseLock.HGET, this.getRawName(), this.getLockName(Thread.currentThread().getId()));
    }
    
    @Override
    public int getHoldCount() {
        return this.get(this.getHoldCountAsync());
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.forceUnlockAsync();
    }
    
    @Override
    public RFuture<Void> unlockAsync() {
        final long threadId = Thread.currentThread().getId();
        return this.unlockAsync(threadId);
    }
    
    @Override
    public RFuture<Void> unlockAsync(final long threadId) {
        return this.getServiceManager().execute(() -> this.unlockAsync0(threadId));
    }
    
    private RFuture<Void> unlockAsync0(final long threadId) {
        final CompletionStage<Boolean> future = this.unlockInnerAsync(threadId);
        final CompletionStage<Void> f = future.handle((res, e) -> {
            this.cancelExpirationRenewal(threadId, res);
            if (e != null) {
                if (e instanceof CompletionException) {
                    throw (CompletionException)e;
                }
                else {
                    throw new CompletionException(e);
                }
            }
            else if (res == null) {
                new IllegalMonitorStateException("attempt to unlock lock, not locked by current thread by node id: " + this.id + " thread-id: " + threadId);
                final IllegalMonitorStateException ex;
                final IllegalMonitorStateException cause = ex;
                throw new CompletionException(cause);
            }
            else {
                return null;
            }
        });
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public void unlock() {
        try {
            this.get(this.unlockAsync(Thread.currentThread().getId()));
        }
        catch (final RedisException e) {
            if (e.getCause() instanceof IllegalMonitorStateException) {
                throw (IllegalMonitorStateException)e.getCause();
            }
            throw e;
        }
    }
    
    @Override
    public boolean forceUnlock() {
        return this.get(this.forceUnlockAsync());
    }
    
    String getUnlockLatchName(final String requestId) {
        return RedissonObject.prefixName("redisson_unlock_latch", this.getRawName()) + ":" + requestId;
    }
    
    protected abstract RFuture<Boolean> unlockInnerAsync(final long p0, final String p1, final int p2);
    
    protected final RFuture<Boolean> unlockInnerAsync(final long threadId) {
        final String id = this.getServiceManager().generateId();
        final MasterSlaveServersConfig config = this.getServiceManager().getConfig();
        int timeout = (config.getTimeout() + config.getRetryInterval()) * config.getRetryAttempts();
        timeout = Math.max(timeout, 1);
        final RFuture<Boolean> r = this.unlockInnerAsync(threadId, id, timeout);
        final CompletionStage<Boolean> ff = r.thenApply(v -> {
            CommandAsyncExecutor ce = this.commandExecutor;
            if (ce instanceof CommandBatchService) {
                ce = new CommandBatchService(this.commandExecutor);
            }
            ce.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.DEL, this.getUnlockLatchName(id));
            if (ce instanceof CommandBatchService) {
                ((CommandBatchService)ce).executeAsync();
            }
            return v;
        });
        return new CompletableFutureWrapper<Boolean>(ff);
    }
    
    @Override
    public RFuture<Void> lockAsync() {
        return this.lockAsync(-1L, null);
    }
    
    @Override
    public RFuture<Void> lockAsync(final long leaseTime, final TimeUnit unit) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.lockAsync(leaseTime, unit, currentThreadId);
    }
    
    @Override
    public RFuture<Void> lockAsync(final long currentThreadId) {
        return this.lockAsync(-1L, null, currentThreadId);
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync() {
        return this.tryLockAsync(Thread.currentThread().getId());
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final TimeUnit unit) {
        return this.tryLockAsync(waitTime, -1L, unit);
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final long leaseTime, final TimeUnit unit) {
        final long currentThreadId = Thread.currentThread().getId();
        return this.tryLockAsync(waitTime, leaseTime, unit, currentThreadId);
    }
    
    protected final <T> CompletionStage<T> handleNoSync(final long threadId, final CompletionStage<T> ttlRemainingFuture) {
        return this.commandExecutor.handleNoSync(ttlRemainingFuture, () -> this.unlockInnerAsync(threadId));
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        throw new UnsupportedOperationException();
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RedissonBaseLock.class);
        HGET = new RedisCommand<Integer>("HGET", (MultiDecoder<Integer>)new MapValueDecoder(), new IntegerReplayConvertor(0));
    }
}
