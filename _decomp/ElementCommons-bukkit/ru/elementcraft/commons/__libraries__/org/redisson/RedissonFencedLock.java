// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import java.util.concurrent.atomic.AtomicBoolean;
import io.netty.util.TimerTask;
import io.netty.util.Timeout;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.CompletableFuture;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFencedLock;

public class RedissonFencedLock extends RedissonLock implements RFencedLock
{
    private final String tokenName;
    
    public RedissonFencedLock(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
        this.tokenName = RedissonObject.prefixName("redisson_lock_token", this.getRawName());
    }
    
    @Override
    public Long getToken() {
        return this.get(this.getTokenAsync());
    }
    
    @Override
    public RFuture<Long> getTokenAsync() {
        return this.commandExecutor.writeAsync(this.tokenName, StringCodec.INSTANCE, RedisCommands.GET_LONG, this.tokenName);
    }
    
    @Override
    public Long lockAndGetToken() {
        return this.get(this.lockAndGetTokenAsync());
    }
    
    @Override
    public RFuture<Long> lockAndGetTokenAsync() {
        return this.tryLockAndGetTokenAsync(-1L, -1L, null);
    }
    
    @Override
    public Long lockAndGetToken(final long leaseTime, final TimeUnit unit) {
        return this.get(this.lockAndGetTokenAsync());
    }
    
    @Override
    public RFuture<Long> lockAndGetTokenAsync(final long leaseTime, final TimeUnit unit) {
        return this.tryLockAndGetTokenAsync(-1L, leaseTime, unit);
    }
    
    private <T> RFuture<List<Long>> tryAcquireAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId) {
        RFuture<List<Long>> ttlRemainingFuture;
        if (leaseTime > 0L) {
            ttlRemainingFuture = this.tryLockInnerAsync(leaseTime, unit, threadId);
        }
        else {
            ttlRemainingFuture = this.tryLockInnerAsync(this.internalLockLeaseTime, TimeUnit.MILLISECONDS, threadId);
        }
        final CompletionStage<List<Long>> f = ttlRemainingFuture.thenApply(res -> {
            final Long ttl = res.get(0);
            if (ttl == -1L) {
                if (leaseTime > 0L) {
                    this.internalLockLeaseTime = unit.toMillis(leaseTime);
                }
                else {
                    this.scheduleExpirationRenewal(threadId);
                }
            }
            return res;
        });
        return new CompletableFutureWrapper<List<Long>>(f);
    }
    
    RFuture<List<Long>> tryLockInnerAsync(final long leaseTime, final TimeUnit unit, final long threadId) {
        return this.commandExecutor.syncedEvalNoRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LONG_LIST, "if (redis.call('exists', KEYS[1]) == 0 or (redis.call('hexists', KEYS[1], ARGV[2]) == 1)) then local token = redis.call('incr', KEYS[2]);redis.call('hincrby', KEYS[1], ARGV[2], 1); redis.call('pexpire', KEYS[1], ARGV[1]); return {-1, token}; end; return {redis.call('pttl', KEYS[1]), -1};", Arrays.asList(this.getRawName(), this.tokenName), unit.toMillis(leaseTime), this.getLockName(threadId));
    }
    
    @Override
    public Long tryLockAndGetToken() {
        return this.get(this.tryLockAndGetTokenAsync());
    }
    
    @Override
    public RFuture<Long> tryLockAndGetTokenAsync() {
        return this.tryLockAndGetTokenAsync(-1L, null);
    }
    
    @Override
    public Long tryLockAndGetToken(final long waitTime, final long leaseTime, final TimeUnit unit) {
        return this.get(this.tryLockAndGetTokenAsync(waitTime, leaseTime, unit));
    }
    
    @Override
    public RFuture<Long> tryLockAndGetTokenAsync(final long waitTime, final long leaseTime, final TimeUnit unit) {
        return this.tryLockAndGetTokenAsync(waitTime, leaseTime, unit, Thread.currentThread().getId());
    }
    
    @Override
    public Long tryLockAndGetToken(final long waitTime, final TimeUnit unit) {
        return this.get(this.tryLockAndGetTokenAsync(waitTime, unit));
    }
    
    @Override
    public RFuture<Long> tryLockAndGetTokenAsync(final long waitTime, final TimeUnit unit) {
        return this.tryLockAndGetTokenAsync(waitTime, -1L, unit);
    }
    
    public RFuture<Long> tryLockAndGetTokenAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long currentThreadId) {
        final CompletableFuture<Long> result = new CompletableFuture<Long>();
        AtomicLong time;
        if (waitTime < 0L) {
            time = new AtomicLong(Long.MAX_VALUE);
        }
        else {
            time = new AtomicLong(unit.toMillis(waitTime));
        }
        final long currentTime = System.currentTimeMillis();
        final RFuture<List<Long>> ttlFuture = this.tryAcquireAsync(waitTime, leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((res, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
                return;
            }
            else {
                final Long ttl = res.get(0);
                if (ttl == -1L) {
                    if (!result.complete(res.get(1))) {
                        this.unlockAsync(currentThreadId);
                    }
                    return;
                }
                else {
                    final long el = System.currentTimeMillis() - currentTime;
                    time.addAndGet(-el);
                    if (time.get() <= 0L) {
                        result.complete(null);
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
                            final Timeout scheduledFuture = this.commandExecutor.getServiceManager().newTimeout((TimerTask)new TimerTask() {
                                final /* synthetic */ CompletableFuture val$subscribeFuture;
                                final /* synthetic */ CompletableFuture val$result;
                                
                                public void run(final Timeout timeout) throws Exception {
                                    if (!this.val$subscribeFuture.isDone()) {
                                        this.val$subscribeFuture.cancel(false);
                                        this.val$result.complete(null);
                                    }
                                }
                            }, time.get(), TimeUnit.MILLISECONDS);
                            futureRef.set(scheduledFuture);
                        }
                        return;
                    }
                }
            }
        });
        return new CompletableFutureWrapper<Long>(result);
    }
    
    private void tryLockAsync(final AtomicLong time, final long waitTime, final long leaseTime, final TimeUnit unit, final RedissonLockEntry entry, final CompletableFuture<Long> result, final long currentThreadId) {
        if (result.isDone()) {
            this.unsubscribe(entry, currentThreadId);
            return;
        }
        if (time.get() <= 0L) {
            this.unsubscribe(entry, currentThreadId);
            result.complete(null);
            return;
        }
        final long curr = System.currentTimeMillis();
        final RFuture<List<Long>> ttlFuture = this.tryAcquireAsync(waitTime, leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((res, e) -> {
            if (e != null) {
                this.unsubscribe(entry, currentThreadId);
                result.completeExceptionally(e);
            }
            else {
                final Long ttl = res.get(0);
                if (ttl == -1L) {
                    this.unsubscribe(entry, currentThreadId);
                    if (!result.complete(res.get(1))) {
                        this.unlockAsync(currentThreadId);
                    }
                }
                else {
                    final long el = System.currentTimeMillis() - curr;
                    time.addAndGet(-el);
                    if (time.get() <= 0L) {
                        this.unsubscribe(entry, currentThreadId);
                        result.complete(null);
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
                            if (ttl < time.get()) {
                                t = ttl;
                            }
                            if (!executed.get()) {
                                final Timeout scheduledFuture = this.commandExecutor.getServiceManager().newTimeout(timeout -> {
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
            }
        });
    }
    
    @Override
     <T> RFuture<T> tryLockInnerAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long threadId, final RedisStrictCommand<T> command) {
        return this.commandExecutor.syncedEvalNoRetry(this.getRawName(), LongCodec.INSTANCE, command, "if ((redis.call('exists', KEYS[1]) == 0) or (redis.call('hexists', KEYS[1], ARGV[2]) == 1)) then redis.call('incr', KEYS[2]);redis.call('hincrby', KEYS[1], ARGV[2], 1); redis.call('pexpire', KEYS[1], ARGV[1]); return nil; end; return redis.call('pttl', KEYS[1]);", Arrays.asList(this.getRawName(), this.tokenName), unit.toMillis(leaseTime), this.getLockName(threadId));
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.tokenName);
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.getRawName(), this.tokenName);
        return super.sizeInMemoryAsync(keys);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.tokenName);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.getRawName(), this.tokenName);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.tokenName);
    }
}
