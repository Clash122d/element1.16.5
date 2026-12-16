// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import io.netty.util.Timeout;
import java.util.concurrent.CompletableFuture;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.LockOptions;

public final class RedissonSpinLock extends RedissonBaseLock
{
    protected long internalLockLeaseTime;
    protected final LockOptions.BackOff backOff;
    final CommandAsyncExecutor commandExecutor;
    
    RedissonSpinLock(final CommandAsyncExecutor commandExecutor, final String name, final LockOptions.BackOff backOff) {
        super(commandExecutor, name);
        this.commandExecutor = commandExecutor;
        this.internalLockLeaseTime = this.getServiceManager().getCfg().getLockWatchdogTimeout();
        this.backOff = backOff;
    }
    
    @Override
    public void lock() {
        try {
            this.lockInterruptibly(-1L, null);
        }
        catch (final InterruptedException e) {
            throw new IllegalStateException();
        }
    }
    
    @Override
    public void lock(final long leaseTime, final TimeUnit unit) {
        try {
            this.lockInterruptibly(leaseTime, unit);
        }
        catch (final InterruptedException e) {
            throw new IllegalStateException();
        }
    }
    
    @Override
    public void lockInterruptibly() throws InterruptedException {
        this.lockInterruptibly(-1L, null);
    }
    
    @Override
    public void lockInterruptibly(final long leaseTime, final TimeUnit unit) throws InterruptedException {
        final long threadId = Thread.currentThread().getId();
        Long ttl = this.tryAcquire(leaseTime, unit, threadId);
        if (ttl == null) {
            return;
        }
        final LockOptions.BackOffPolicy backOffPolicy = this.backOff.create();
        while (ttl != null) {
            final long nextSleepPeriod = backOffPolicy.getNextSleepPeriod();
            Thread.sleep(nextSleepPeriod);
            ttl = this.tryAcquire(leaseTime, unit, threadId);
        }
    }
    
    private Long tryAcquire(final long leaseTime, final TimeUnit unit, final long threadId) {
        return this.get(this.tryAcquireAsync(leaseTime, unit, threadId));
    }
    
    private <T> RFuture<Long> tryAcquireAsync(final long leaseTime, final TimeUnit unit, final long threadId) {
        if (leaseTime > 0L) {
            final RFuture<Long> acquiredFuture = this.tryLockInnerAsync(leaseTime, unit, threadId, RedisCommands.EVAL_LONG);
            final CompletionStage<Long> s = this.handleNoSync(threadId, acquiredFuture);
            return new CompletableFutureWrapper<Long>(s);
        }
        RFuture<Long> ttlRemainingFuture = this.tryLockInnerAsync(this.internalLockLeaseTime, TimeUnit.MILLISECONDS, threadId, RedisCommands.EVAL_LONG);
        final CompletionStage<Long> s = this.handleNoSync(threadId, ttlRemainingFuture);
        ttlRemainingFuture = new CompletableFutureWrapper<Long>(s);
        ttlRemainingFuture.thenAccept(ttlRemaining -> {
            if (ttlRemaining == null) {
                this.scheduleExpirationRenewal(threadId);
            }
            return;
        });
        return ttlRemainingFuture;
    }
    
    @Override
    public boolean tryLock() {
        return this.get(this.tryLockAsync());
    }
    
     <T> RFuture<T> tryLockInnerAsync(final long leaseTime, final TimeUnit unit, final long threadId, final RedisStrictCommand<T> command) {
        this.internalLockLeaseTime = unit.toMillis(leaseTime);
        return this.commandExecutor.syncedEvalNoRetry(this.getRawName(), LongCodec.INSTANCE, command, "if (redis.call('exists', KEYS[1]) == 0) then redis.call('hincrby', KEYS[1], ARGV[2], 1); redis.call('pexpire', KEYS[1], ARGV[1]); return nil; end; if (redis.call('hexists', KEYS[1], ARGV[2]) == 1) then redis.call('hincrby', KEYS[1], ARGV[2], 1); redis.call('pexpire', KEYS[1], ARGV[1]); return nil; end; return redis.call('pttl', KEYS[1]);", (List<Object>)Collections.singletonList(this.getRawName()), this.internalLockLeaseTime, this.getLockName(threadId));
    }
    
    @Override
    public boolean tryLock(final long waitTime, final long leaseTime, final TimeUnit unit) throws InterruptedException {
        final long time = unit.toMillis(waitTime);
        final long current = System.currentTimeMillis();
        final long threadId = Thread.currentThread().getId();
        Long ttl = this.tryAcquire(leaseTime, unit, threadId);
        if (ttl == null) {
            return true;
        }
        if (System.currentTimeMillis() - current >= time) {
            this.acquireFailed(waitTime, unit, threadId);
            return false;
        }
        final LockOptions.BackOffPolicy backOffPolicy = this.backOff.create();
        do {
            Thread.sleep(backOffPolicy.getNextSleepPeriod());
            ttl = this.tryAcquire(leaseTime, unit, threadId);
            if (ttl == null) {
                return true;
            }
        } while (System.currentTimeMillis() - current < time);
        this.acquireFailed(waitTime, unit, threadId);
        return false;
    }
    
    @Override
    public boolean tryLock(final long waitTime, final TimeUnit unit) throws InterruptedException {
        return this.tryLock(waitTime, -1L, unit);
    }
    
    @Override
    protected void cancelExpirationRenewal(final Long threadId, final Boolean unlockResult) {
        super.cancelExpirationRenewal(threadId, unlockResult);
        if (unlockResult == null || unlockResult) {
            this.internalLockLeaseTime = this.getServiceManager().getCfg().getLockWatchdogTimeout();
        }
    }
    
    @Override
    public RFuture<Boolean> forceUnlockAsync() {
        this.cancelExpirationRenewal(null, null);
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if (redis.call('del', KEYS[1]) == 1) then return 1 else return 0 end", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    protected RFuture<Boolean> unlockInnerAsync(final long threadId, final String requestId, final int timeout) {
        return this.evalWriteSyncedNoRetryAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local val = redis.call('get', KEYS[2]); if val ~= false then return tonumber(val);end; if (redis.call('hexists', KEYS[1], ARGV[2]) == 0) then return nil;end; local counter = redis.call('hincrby', KEYS[1], ARGV[2], -1); if (counter > 0) then redis.call('pexpire', KEYS[1], ARGV[1]); redis.call('set', KEYS[2], 0, 'px', ARGV[3]); return 0; else redis.call('del', KEYS[1]); redis.call('set', KEYS[2], 1, 'px', ARGV[3]); return 1; end; ", Arrays.asList(this.getRawName(), this.getUnlockLatchName(requestId)), this.internalLockLeaseTime, this.getLockName(threadId), timeout);
    }
    
    @Override
    public RFuture<Void> lockAsync(final long leaseTime, final TimeUnit unit, final long currentThreadId) {
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        final LockOptions.BackOffPolicy backOffPolicy = this.backOff.create();
        this.lockAsync(leaseTime, unit, currentThreadId, result, backOffPolicy);
        return new CompletableFutureWrapper<Void>(result);
    }
    
    private void lockAsync(final long leaseTime, final TimeUnit unit, final long currentThreadId, final CompletableFuture<Void> result, final LockOptions.BackOffPolicy backOffPolicy) {
        final RFuture<Long> ttlFuture = this.tryAcquireAsync(leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((ttl, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
            }
            else if (ttl == null) {
                if (!result.complete(null)) {
                    this.unlockAsync(currentThreadId);
                }
            }
            else {
                final long nextSleepPeriod = backOffPolicy.getNextSleepPeriod();
                this.getServiceManager().newTimeout(timeout -> this.lockAsync(leaseTime, unit, currentThreadId, result, backOffPolicy), nextSleepPeriod, TimeUnit.MILLISECONDS);
            }
        });
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long threadId) {
        final RFuture<Long> longRFuture = this.tryAcquireAsync(-1L, null, threadId);
        final CompletionStage<Boolean> f = longRFuture.thenApply(res -> res == null);
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long currentThreadId) {
        final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
        final LockOptions.BackOffPolicy backOffPolicy = this.backOff.create();
        this.tryLock(System.currentTimeMillis(), leaseTime, unit, currentThreadId, result, unit.toMillis(waitTime), backOffPolicy);
        return new CompletableFutureWrapper<Boolean>(result);
    }
    
    private void tryLock(final long startTime, final long leaseTime, final TimeUnit unit, final long currentThreadId, final CompletableFuture<Boolean> result, final long waitTime, final LockOptions.BackOffPolicy backOffPolicy) {
        final RFuture<Long> ttlFuture = this.tryAcquireAsync(leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((ttl, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
            }
            else if (ttl == null) {
                if (!result.complete(true)) {
                    this.unlockAsync(currentThreadId);
                }
            }
            else if (System.currentTimeMillis() - startTime >= waitTime) {
                this.trySuccessFalse(currentThreadId, result);
            }
            else {
                final long nextSleepPeriod = backOffPolicy.getNextSleepPeriod();
                this.getServiceManager().newTimeout(timeout -> this.tryLock(startTime, leaseTime, unit, currentThreadId, result, waitTime, backOffPolicy), nextSleepPeriod, TimeUnit.MILLISECONDS);
            }
        });
    }
}
