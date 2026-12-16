// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import io.netty.util.Timeout;
import java.util.concurrent.atomic.AtomicReference;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisTimeoutException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.LockPubSub;
import org.slf4j.Logger;

public class RedissonLock extends RedissonBaseLock
{
    private static final Logger LOGGER;
    protected long internalLockLeaseTime;
    protected final LockPubSub pubSub;
    final CommandAsyncExecutor commandExecutor;
    
    public RedissonLock(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
        this.commandExecutor = commandExecutor;
        this.internalLockLeaseTime = this.getServiceManager().getCfg().getLockWatchdogTimeout();
        this.pubSub = commandExecutor.getConnectionManager().getSubscribeService().getLockPubSub();
    }
    
    public RedissonLock(final String name, final CommandAsyncExecutor commandExecutor) {
        this(commandExecutor, name);
        this.name = name;
    }
    
    String getChannelName() {
        return RedissonObject.prefixName("redisson_lock__channel", this.getRawName());
    }
    
    @Override
    String getUnlockLatchName(final String requestId) {
        return RedissonObject.prefixName("redisson_unlock_latch", this.getRawName()) + ":" + requestId;
    }
    
    @Override
    public void lock() {
        try {
            this.lock(-1L, null, false);
        }
        catch (final InterruptedException e) {
            throw new IllegalStateException();
        }
    }
    
    @Override
    public void lock(final long leaseTime, final TimeUnit unit) {
        try {
            this.lock(leaseTime, unit, false);
        }
        catch (final InterruptedException e) {
            throw new IllegalStateException();
        }
    }
    
    @Override
    public void lockInterruptibly() throws InterruptedException {
        this.lock(-1L, null, true);
    }
    
    @Override
    public void lockInterruptibly(final long leaseTime, final TimeUnit unit) throws InterruptedException {
        this.lock(leaseTime, unit, true);
    }
    
    private void lock(final long leaseTime, final TimeUnit unit, final boolean interruptibly) throws InterruptedException {
        final long threadId = Thread.currentThread().getId();
        Long ttl = this.tryAcquire(-1L, leaseTime, unit, threadId);
        if (ttl == null) {
            return;
        }
        final CompletableFuture<RedissonLockEntry> future = this.subscribe(threadId);
        this.pubSub.timeout();
        Label_0084: {
            if (interruptibly) {
                final RedissonLockEntry entry = this.commandExecutor.getInterrupted(future);
                break Label_0084;
            }
            final RedissonLockEntry entry = this.commandExecutor.get(future);
            try {
                while (true) {
                    ttl = this.tryAcquire(-1L, leaseTime, unit, threadId);
                    if (ttl == null) {
                        break;
                    }
                    if (ttl >= 0L) {
                        try {
                            entry.getLatch().tryAcquire(ttl, TimeUnit.MILLISECONDS);
                        }
                        catch (final InterruptedException e) {
                            if (interruptibly) {
                                throw e;
                            }
                            entry.getLatch().tryAcquire(ttl, TimeUnit.MILLISECONDS);
                        }
                    }
                    else if (interruptibly) {
                        entry.getLatch().acquire();
                    }
                    else {
                        entry.getLatch().acquireUninterruptibly();
                    }
                }
            }
            finally {
                this.unsubscribe(entry, threadId);
            }
        }
    }
    
    private Long tryAcquire(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId) {
        return this.get(this.tryAcquireAsync0(waitTime, leaseTime, unit, threadId));
    }
    
    private RFuture<Long> tryAcquireAsync0(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId) {
        return this.getServiceManager().execute(() -> this.tryAcquireAsync(waitTime, leaseTime, unit, threadId));
    }
    
    private RFuture<Boolean> tryAcquireOnceAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId) {
        CompletionStage<Boolean> acquiredFuture;
        if (leaseTime > 0L) {
            acquiredFuture = this.tryLockInnerAsync(waitTime, leaseTime, unit, threadId, RedisCommands.EVAL_NULL_BOOLEAN);
        }
        else {
            acquiredFuture = this.tryLockInnerAsync(waitTime, this.internalLockLeaseTime, TimeUnit.MILLISECONDS, threadId, RedisCommands.EVAL_NULL_BOOLEAN);
        }
        acquiredFuture = this.handleNoSync(threadId, acquiredFuture);
        final CompletionStage<Boolean> f = acquiredFuture.thenApply(acquired -> {
            if (acquired) {
                if (leaseTime > 0L) {
                    this.internalLockLeaseTime = unit.toMillis(leaseTime);
                }
                else {
                    this.scheduleExpirationRenewal(threadId);
                }
            }
            return acquired;
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    private RFuture<Long> tryAcquireAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId) {
        RFuture<Long> ttlRemainingFuture;
        if (leaseTime > 0L) {
            ttlRemainingFuture = this.tryLockInnerAsync(waitTime, leaseTime, unit, threadId, RedisCommands.EVAL_LONG);
        }
        else {
            ttlRemainingFuture = this.tryLockInnerAsync(waitTime, this.internalLockLeaseTime, TimeUnit.MILLISECONDS, threadId, RedisCommands.EVAL_LONG);
        }
        final CompletionStage<Long> s = this.handleNoSync(threadId, ttlRemainingFuture);
        ttlRemainingFuture = new CompletableFutureWrapper<Long>(s);
        final CompletionStage<Long> f = ttlRemainingFuture.thenApply(ttlRemaining -> {
            if (ttlRemaining == null) {
                if (leaseTime > 0L) {
                    this.internalLockLeaseTime = unit.toMillis(leaseTime);
                }
                else {
                    this.scheduleExpirationRenewal(threadId);
                }
            }
            return ttlRemaining;
        });
        return new CompletableFutureWrapper<Long>(f);
    }
    
    @Override
    public boolean tryLock() {
        return this.get(this.tryLockAsync());
    }
    
     <T> RFuture<T> tryLockInnerAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId, final RedisStrictCommand<T> command) {
        return this.evalWriteSyncedNoRetryAsync(this.getRawName(), LongCodec.INSTANCE, command, "if ((redis.call('exists', KEYS[1]) == 0) or (redis.call('hexists', KEYS[1], ARGV[2]) == 1)) then redis.call('hincrby', KEYS[1], ARGV[2], 1); redis.call('pexpire', KEYS[1], ARGV[1]); return nil; end; return redis.call('pttl', KEYS[1]);", (List<Object>)Collections.singletonList(this.getRawName()), unit.toMillis(leaseTime), this.getLockName(threadId));
    }
    
    @Override
    public boolean tryLock(final long waitTime, final long leaseTime, final TimeUnit unit) throws InterruptedException {
        long time = unit.toMillis(waitTime);
        long current = System.currentTimeMillis();
        final long threadId = Thread.currentThread().getId();
        Long ttl = this.tryAcquire(waitTime, leaseTime, unit, threadId);
        if (ttl == null) {
            return true;
        }
        time -= System.currentTimeMillis() - current;
        if (time <= 0L) {
            this.acquireFailed(waitTime, unit, threadId);
            return false;
        }
        current = System.currentTimeMillis();
        final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe(threadId);
        try {
            subscribeFuture.get(time, TimeUnit.MILLISECONDS);
        }
        catch (final TimeoutException e) {
            if (!subscribeFuture.completeExceptionally(new RedisTimeoutException("Unable to acquire subscription lock after " + time + "ms. Try to increase 'subscriptionsPerConnection' and/or 'subscriptionConnectionPoolSize' parameters."))) {
                subscribeFuture.whenComplete((res, ex) -> {
                    if (ex == null) {
                        this.unsubscribe(res, threadId);
                    }
                    return;
                });
            }
            this.acquireFailed(waitTime, unit, threadId);
            return false;
        }
        catch (final ExecutionException e2) {
            RedissonLock.LOGGER.error(e2.getMessage(), (Throwable)e2);
            this.acquireFailed(waitTime, unit, threadId);
            return false;
        }
        try {
            time -= System.currentTimeMillis() - current;
            if (time <= 0L) {
                this.acquireFailed(waitTime, unit, threadId);
                return false;
            }
            while (true) {
                long currentTime = System.currentTimeMillis();
                ttl = this.tryAcquire(waitTime, leaseTime, unit, threadId);
                if (ttl == null) {
                    return true;
                }
                time -= System.currentTimeMillis() - currentTime;
                if (time <= 0L) {
                    this.acquireFailed(waitTime, unit, threadId);
                    return false;
                }
                currentTime = System.currentTimeMillis();
                if (ttl >= 0L && ttl < time) {
                    this.commandExecutor.getNow(subscribeFuture).getLatch().tryAcquire(ttl, TimeUnit.MILLISECONDS);
                }
                else {
                    this.commandExecutor.getNow(subscribeFuture).getLatch().tryAcquire(time, TimeUnit.MILLISECONDS);
                }
                time -= System.currentTimeMillis() - currentTime;
                if (time <= 0L) {
                    this.acquireFailed(waitTime, unit, threadId);
                    return false;
                }
            }
        }
        finally {
            this.unsubscribe(this.commandExecutor.getNow(subscribeFuture), threadId);
        }
    }
    
    protected CompletableFuture<RedissonLockEntry> subscribe(final long threadId) {
        return this.pubSub.subscribe();
    }
    
    protected void unsubscribe(final RedissonLockEntry entry, final long threadId) {
        this.pubSub.unsubscribe();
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
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if (redis.call('del', KEYS[1]) == 1) then redis.call(ARGV[2], KEYS[2], ARGV[1]); return 1 else return 0 end", Arrays.asList(this.getRawName(), this.getChannelName()), LockPubSub.UNLOCK_MESSAGE, this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    protected RFuture<Boolean> unlockInnerAsync(final long threadId, final String requestId, final int timeout) {
        return this.evalWriteSyncedNoRetryAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local val = redis.call('get', KEYS[3]); if val ~= false then return tonumber(val);end; if (redis.call('hexists', KEYS[1], ARGV[3]) == 0) then return nil;end; local counter = redis.call('hincrby', KEYS[1], ARGV[3], -1); if (counter > 0) then redis.call('pexpire', KEYS[1], ARGV[2]); redis.call('set', KEYS[3], 0, 'px', ARGV[5]); return 0; else redis.call('del', KEYS[1]); redis.call(ARGV[4], KEYS[2], ARGV[1]); redis.call('set', KEYS[3], 1, 'px', ARGV[5]); return 1; end; ", Arrays.asList(this.getRawName(), this.getChannelName(), this.getUnlockLatchName(requestId)), LockPubSub.UNLOCK_MESSAGE, this.internalLockLeaseTime, this.getLockName(threadId), this.getSubscribeService().getPublishCommand(), timeout);
    }
    
    @Override
    public RFuture<Void> lockAsync(final long leaseTime, final TimeUnit unit, final long currentThreadId) {
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        final RFuture<Long> ttlFuture = this.tryAcquireAsync0(-1L, leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((ttl, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
                return;
            }
            else if (ttl == null) {
                if (!result.complete(null)) {
                    this.unlockAsync(currentThreadId);
                }
                return;
            }
            else {
                final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe(currentThreadId);
                this.pubSub.timeout();
                subscribeFuture.whenComplete((res, ex) -> {
                    if (ex != null) {
                        result.completeExceptionally(ex);
                    }
                    else {
                        this.lockAsync(leaseTime, unit, res, result, currentThreadId);
                    }
                });
                return;
            }
        });
        return new CompletableFutureWrapper<Void>(result);
    }
    
    private void lockAsync(final long leaseTime, final TimeUnit unit, final RedissonLockEntry entry, final CompletableFuture<Void> result, final long currentThreadId) {
        final RFuture<Long> ttlFuture = this.tryAcquireAsync0(-1L, leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((ttl, e) -> {
            if (e != null) {
                this.unsubscribe(entry, currentThreadId);
                result.completeExceptionally(e);
            }
            else if (ttl == null) {
                this.unsubscribe(entry, currentThreadId);
                if (!result.complete(null)) {
                    this.unlockAsync(currentThreadId);
                }
            }
            else if (entry.getLatch().tryAcquire()) {
                this.lockAsync(leaseTime, unit, entry, result, currentThreadId);
            }
            else {
                final AtomicReference<Timeout> futureRef = new AtomicReference<Timeout>();
                final Runnable listener = () -> {
                    if (futureRef.get() != null) {
                        futureRef.get().cancel();
                    }
                    this.lockAsync(leaseTime, unit, entry, result, currentThreadId);
                    return;
                };
                entry.addListener(listener);
                if (ttl >= 0L) {
                    final Timeout scheduledFuture = this.getServiceManager().newTimeout(timeout -> {
                        if (entry.removeListener(listener)) {
                            this.lockAsync(leaseTime, unit, entry, result, currentThreadId);
                        }
                    }, ttl, TimeUnit.MILLISECONDS);
                    futureRef.set(scheduledFuture);
                }
            }
        });
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long threadId) {
        return this.getServiceManager().execute(() -> this.tryAcquireOnceAsync(-1L, -1L, null, threadId));
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long currentThreadId) {
        final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
        final AtomicLong time = new AtomicLong(unit.toMillis(waitTime));
        final long currentTime = System.currentTimeMillis();
        final RFuture<Long> ttlFuture = this.tryAcquireAsync0(waitTime, leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((ttl, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
                return;
            }
            else if (ttl == null) {
                if (!result.complete(true)) {
                    this.unlockAsync(currentThreadId);
                }
                return;
            }
            else {
                final long el = System.currentTimeMillis() - currentTime;
                time.addAndGet(-el);
                if (time.get() <= 0L) {
                    this.trySuccessFalse(currentThreadId, result);
                    return;
                }
                else {
                    final long current = System.currentTimeMillis();
                    final AtomicReference<Timeout> futureRef = new AtomicReference<Timeout>();
                    final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe(currentThreadId);
                    this.pubSub.timeout();
                    subscribeFuture.whenComplete((r, ex) -> {
                        if (ex != null) {
                            result.completeExceptionally(ex);
                            return;
                        }
                        else {
                            if (futureRef.get() != null) {
                                futureRef.get().cancel();
                            }
                            final long elapsed = System.currentTimeMillis() - current;
                            time.addAndGet(-elapsed);
                            this.tryLockAsync(time, waitTime, leaseTime, unit, r, result, currentThreadId);
                            return;
                        }
                    });
                    if (!subscribeFuture.isDone()) {
                        final Timeout scheduledFuture = this.getServiceManager().newTimeout(timeout -> {
                            if (!subscribeFuture.isDone()) {
                                subscribeFuture.cancel(false);
                                this.trySuccessFalse(currentThreadId, result);
                            }
                        }, time.get(), TimeUnit.MILLISECONDS);
                        futureRef.set(scheduledFuture);
                    }
                    return;
                }
            }
        });
        return new CompletableFutureWrapper<Boolean>(result);
    }
    
    private void tryLockAsync(final AtomicLong time, final long waitTime, final long leaseTime, final TimeUnit unit, final RedissonLockEntry entry, final CompletableFuture<Boolean> result, final long currentThreadId) {
        if (result.isDone()) {
            this.unsubscribe(entry, currentThreadId);
            return;
        }
        if (time.get() <= 0L) {
            this.unsubscribe(entry, currentThreadId);
            this.trySuccessFalse(currentThreadId, result);
            return;
        }
        final long curr = System.currentTimeMillis();
        final RFuture<Long> ttlFuture = this.tryAcquireAsync0(waitTime, leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((ttl, e) -> {
            if (e != null) {
                this.unsubscribe(entry, currentThreadId);
                result.completeExceptionally(e);
            }
            else if (ttl == null) {
                this.unsubscribe(entry, currentThreadId);
                if (!result.complete(true)) {
                    this.unlockAsync(currentThreadId);
                }
            }
            else {
                final long el = System.currentTimeMillis() - curr;
                time.addAndGet(-el);
                if (time.get() <= 0L) {
                    this.unsubscribe(entry, currentThreadId);
                    this.trySuccessFalse(currentThreadId, result);
                }
                else {
                    final long current = System.currentTimeMillis();
                    if (entry.getLatch().tryAcquire()) {
                        this.tryLockAsync(time, waitTime, leaseTime, unit, entry, result, currentThreadId);
                    }
                    else {
                        final AtomicBoolean executed = new AtomicBoolean();
                        final AtomicReference<Timeout> futureRef = new AtomicReference<Timeout>();
                        final Runnable listener = () -> {
                            executed.set(true);
                            if (futureRef.get() != null) {
                                futureRef.get().cancel();
                            }
                            final long elapsed = System.currentTimeMillis() - current;
                            time.addAndGet(-elapsed);
                            this.tryLockAsync(time, waitTime, leaseTime, unit, entry, result, currentThreadId);
                            return;
                        };
                        entry.addListener(listener);
                        long t = time.get();
                        if (ttl >= 0L && ttl < time.get()) {
                            t = ttl;
                        }
                        if (!executed.get()) {
                            final Timeout scheduledFuture = this.getServiceManager().newTimeout(timeout -> {
                                if (entry.removeListener(listener)) {
                                    final long elapsed = System.currentTimeMillis() - current;
                                    time.addAndGet(-elapsed);
                                    this.tryLockAsync(time, waitTime, leaseTime, unit, entry, result, currentThreadId);
                                }
                            }, t, TimeUnit.MILLISECONDS);
                            futureRef.set(scheduledFuture);
                        }
                    }
                }
            }
        });
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)RedissonLock.class);
    }
}
