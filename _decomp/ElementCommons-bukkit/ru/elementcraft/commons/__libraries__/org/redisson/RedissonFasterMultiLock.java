// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import io.netty.util.Timeout;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisTimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.LockPubSub;
import org.slf4j.Logger;

public class RedissonFasterMultiLock extends RedissonBaseLock
{
    private static final Logger LOGGER;
    protected long internalLockLeaseTime;
    private final LockPubSub pubSub;
    private final CommandAsyncExecutor commandExecutor;
    private final String key;
    private final Collection<String> fields;
    
    public RedissonFasterMultiLock(final CommandAsyncExecutor commandExecutor, final String group, final Collection<Object> values) {
        super(commandExecutor, group);
        this.commandExecutor = commandExecutor;
        this.pubSub = commandExecutor.getConnectionManager().getSubscribeService().getLockPubSub();
        this.internalLockLeaseTime = this.getServiceManager().getCfg().getLockWatchdogTimeout();
        this.key = group;
        this.fields = this.hashValues(values);
    }
    
    private Collection<String> hashValues(final Collection<Object> values) {
        return values.stream().map((Function<? super Object, ?>)this::hashValue).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toSet());
    }
    
    @Override
    public void lockInterruptibly(final long leaseTime, final TimeUnit unit) throws InterruptedException {
        this.lock(leaseTime, unit, true);
    }
    
    @Override
    public boolean tryLock(final long waitTime, final long leaseTime, final TimeUnit unit) throws InterruptedException {
        long time = unit.toMillis(waitTime);
        long current = System.currentTimeMillis();
        final long threadId = Thread.currentThread().getId();
        Long ttl = this.tryAcquire(leaseTime, unit, threadId);
        if (ttl == null) {
            return true;
        }
        time -= System.currentTimeMillis() - current;
        if (time <= 0L) {
            this.acquireFailed(waitTime, unit, threadId);
            return false;
        }
        current = System.currentTimeMillis();
        final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe();
        try {
            subscribeFuture.get(time, TimeUnit.MILLISECONDS);
        }
        catch (final TimeoutException e) {
            if (!subscribeFuture.completeExceptionally(new RedisTimeoutException("Unable to acquire subscription lock after " + time + "ms. Try to increase 'subscriptionsPerConnection' and/or 'subscriptionConnectionPoolSize' parameters."))) {
                subscribeFuture.whenComplete((res, ex) -> {
                    if (ex == null) {
                        this.unsubscribe(res);
                    }
                    return;
                });
            }
            this.acquireFailed(waitTime, unit, threadId);
            return false;
        }
        catch (final ExecutionException e2) {
            RedissonFasterMultiLock.LOGGER.error(e2.getMessage(), (Throwable)e2);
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
                ttl = this.tryAcquire(leaseTime, unit, threadId);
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
            this.unsubscribe(this.commandExecutor.getNow(subscribeFuture));
        }
    }
    
    private String hashValue(final Object key) {
        final ByteBuf objectState = this.encode(key);
        try {
            return Hash.hash128toBase64(objectState);
        }
        finally {
            objectState.release();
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
    
    private void lock(final long leaseTime, final TimeUnit unit, final boolean interruptible) throws InterruptedException {
        final long threadId = Thread.currentThread().getId();
        Long ttl = this.tryAcquire(leaseTime, unit, threadId);
        if (ttl == null) {
            return;
        }
        final CompletableFuture<RedissonLockEntry> future = this.subscribe();
        this.pubSub.timeout();
        Label_0079: {
            if (interruptible) {
                final RedissonLockEntry entry = this.commandExecutor.getInterrupted(future);
                break Label_0079;
            }
            final RedissonLockEntry entry = this.commandExecutor.get(future);
            try {
                while (true) {
                    ttl = this.tryAcquire(leaseTime, unit, threadId);
                    if (ttl == null) {
                        break;
                    }
                    if (ttl >= 0L) {
                        try {
                            entry.getLatch().tryAcquire(ttl, TimeUnit.MILLISECONDS);
                        }
                        catch (final InterruptedException e) {
                            if (interruptible) {
                                throw e;
                            }
                            entry.getLatch().tryAcquire(ttl, TimeUnit.MILLISECONDS);
                        }
                    }
                    else if (interruptible) {
                        entry.getLatch().acquire();
                    }
                    else {
                        entry.getLatch().acquireUninterruptibly();
                    }
                }
            }
            finally {
                this.unsubscribe(entry);
            }
        }
    }
    
    protected void unsubscribe(final RedissonLockEntry entry) {
        this.pubSub.unsubscribe();
    }
    
    protected CompletableFuture<RedissonLockEntry> subscribe() {
        return this.pubSub.subscribe();
    }
    
    String getChannelName() {
        return RedissonObject.prefixName("redisson_lock__channel", this.getRawName());
    }
    
    private RFuture<Long> tryAcquireAsync(final long leaseTime, final TimeUnit unit, final long threadId) {
        RFuture<Long> ttlRemainingFuture;
        if (leaseTime > 0L) {
            ttlRemainingFuture = this.tryLockInnerAsync(leaseTime, unit, threadId);
        }
        else {
            ttlRemainingFuture = this.tryLockInnerAsync(this.internalLockLeaseTime, TimeUnit.MILLISECONDS, threadId);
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
    
    private Long tryAcquire(final long leaseTime, final TimeUnit unit, final long threadId) {
        return this.get(this.tryAcquireAsync0(leaseTime, unit, threadId));
    }
    
    private RFuture<Long> tryAcquireAsync0(final long leaseTime, final TimeUnit unit, final long threadId) {
        return this.getServiceManager().execute(() -> this.tryAcquireAsync(leaseTime, unit, threadId));
    }
    
    private RFuture<Boolean> tryAcquireOnceAsync(final long leaseTime, final TimeUnit unit, final long threadId) {
        CompletionStage<Boolean> acquiredFuture;
        if (leaseTime > 0L) {
            acquiredFuture = this.tryLockOnceInnerAsync(leaseTime, unit, RedisCommands.EVAL_BOOLEAN, threadId);
        }
        else {
            acquiredFuture = this.tryLockOnceInnerAsync(this.internalLockLeaseTime, TimeUnit.MILLISECONDS, RedisCommands.EVAL_BOOLEAN, threadId);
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
    
    @Override
    protected void cancelExpirationRenewal(final Long threadId, final Boolean unlockResult) {
        this.renewalScheduler.cancelFastMultilockRenewl(this.getRawName(), threadId);
    }
    
    @Override
    protected void scheduleExpirationRenewal(final long threadId) {
        this.renewalScheduler.renewFastMultiLock(this.getRawName(), threadId, this.getLockName(threadId), this.fields);
    }
    
    private <T> RFuture<T> tryLockOnceInnerAsync(final long leaseTime, final TimeUnit unit, final RedisStrictCommand<T> command, final long threadId) {
        final List<String> params = new ArrayList<String>();
        params.add(String.valueOf(System.currentTimeMillis()));
        params.add(String.valueOf(unit.toMillis(leaseTime)));
        params.add(this.getLockName(threadId));
        params.addAll(this.fields);
        return this.commandExecutor.syncedEval(this.key, StringCodec.INSTANCE, command, "local currentTime = tonumber(ARGV[1]);local leaseTime = tonumber(ARGV[2]);local currentThread = ARGV[3];local keyExist = nil;if (redis.call('exists',KEYS[1]) > 0) then   keyExist = 1;   for i=4, #ARGV, 1 do        local lockThread = redis.call('hget', KEYS[1], ARGV[i]);        if(lockThread ~= false and currentThread ~= lockThread ) then            local expireFieldName = ARGV[i]..':'..lockThread..':expire_time'           local expireTime = redis.call('hget', KEYS[1], expireFieldName);           if( tonumber(expireTime) > currentTime and currentThread ~= lockThread) then                return 0;           end       end;    end; else   keyExist = 0;end;for i=4, #ARGV, 1 do    redis.call('hset', KEYS[1], ARGV[i], currentThread);    local expireFieldName = ARGV[i]..':'..currentThread..':expire_time'   local expireTime = redis.call('hget', KEYS[1], expireFieldName);    local newExpireTime = leaseTime + currentTime    if(expireTime == false or tonumber(expireTime) < newExpireTime ) then      redis.call('hset', KEYS[1], expireFieldName, newExpireTime);    end;   redis.call('HINCRBY', KEYS[1], ARGV[i]..':'..currentThread..':lock_count', 1); end; if(keyExist == 1) then   local expireTime = redis.call('pttl',KEYS[1]);   if(tonumber(expireTime) > 0 and leaseTime > tonumber(expireTime)) then       redis.call('pexpire',KEYS[1], leaseTime);   end;else    redis.call('pexpire',KEYS[1], leaseTime);end;return 1;", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    private RFuture<Long> tryLockInnerAsync(final long leaseTime, final TimeUnit unit, final long threadId) {
        final List<String> params = new ArrayList<String>();
        params.add(String.valueOf(unit.toMillis(leaseTime)));
        params.add(String.valueOf(System.currentTimeMillis()));
        params.add(this.getLockName(threadId));
        params.addAll(this.fields);
        return this.commandExecutor.syncedEval(this.key, StringCodec.INSTANCE, RedisCommands.EVAL_LONG, "local leaseTime = tonumber(ARGV[1]);local currentTime = tonumber(ARGV[2]);local currentThread = ARGV[3];local maxExpireTime = -1;local keyExist = nil;if (tonumber(redis.call('exists',KEYS[1])) > 0) then   keyExist = 1;   for i=4, #ARGV, 1 do        local lockThread = redis.call('hget', KEYS[1], ARGV[i]);        if(lockThread ~= false and lockThread ~= currentThread) then            local expireFieldName = ARGV[i]..':'..lockThread..':expire_time';           local expireTime = redis.call('hget', KEYS[1], expireFieldName);           if(expireTime ~= false and tonumber(expireTime) > currentTime ) then                if(tonumber(expireTime) > maxExpireTime) then                   maxExpireTime = tonumber(expireTime);               end;           end       end;    end; else   keyExist = 0;end;if( maxExpireTime ~= -1) then   return maxExpireTime-currentTime;end;for i=4, #ARGV, 1 do    redis.call('hset', KEYS[1], ARGV[i], currentThread);    local expireFieldName = ARGV[i]..':'..currentThread..':expire_time'   local expireTime = redis.call('hget', KEYS[1], expireFieldName);    local newExpireTime = leaseTime + currentTime    if(expireTime == false or tonumber(expireTime) < newExpireTime ) then      redis.call('hset', KEYS[1], expireFieldName, newExpireTime);    end;   redis.call('HINCRBY', KEYS[1], ARGV[i]..':'..currentThread..':lock_count', 1); end; if(keyExist == 1) then   local expireTime = redis.call('pttl',KEYS[1]);   if(tonumber(expireTime) > 0 and leaseTime > tonumber(expireTime)) then       redis.call('pexpire',KEYS[1], leaseTime);   end;else    redis.call('pexpire',KEYS[1], leaseTime);end;return nil;", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public boolean forceUnlock() {
        return this.get(this.forceUnlockAsync());
    }
    
    @Override
    public boolean isLocked() {
        return this.get(this.isLockedAsync());
    }
    
    @Override
    public boolean isHeldByThread(final long threadId) {
        return this.get(this.isHeldByThreadAsync(threadId));
    }
    
    @Override
    public boolean isHeldByCurrentThread() {
        return this.isHeldByThread(Thread.currentThread().getId());
    }
    
    @Override
    public int getHoldCount() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public long remainTimeToLive() {
        throw new UnsupportedOperationException();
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
    protected RFuture<Boolean> unlockInnerAsync(final long threadId, final String requestId, final int timeout) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.getLockName(threadId));
        params.add(LockPubSub.UNLOCK_MESSAGE);
        params.add(this.internalLockLeaseTime);
        params.add(this.getSubscribeService().getPublishCommand());
        params.add(timeout);
        params.add(System.currentTimeMillis());
        params.addAll(this.fields);
        return this.commandExecutor.syncedEval(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local val = redis.call('get', KEYS[3]); if val ~= false then    return tonumber(val);end; if(redis.call('exists', KEYS[1]) == 0) then   redis.call(ARGV[4], KEYS[2], ARGV[2]);    return nil;end;local lockName = ARGV[1];local hasFailed = 0;local allDeleted = 1;local hasDeleted = 0;local newExpireTime = tonumber(ARGV[3]) + tonumber(ARGV[6]);for i = 7,#ARGV,1 do   local expireTime = redis.call('hget', KEYS[1], ARGV[i]..':'..lockName..':expire_time');   if (expireTime ~= false and tonumber(expireTime) >= tonumber(ARGV[6])) then       if(tonumber(redis.call('hincrby', KEYS[1], ARGV[i]..':'..lockName..':lock_count',-1)) <= 0) then           redis.call('hdel',KEYS[1], ARGV[i]..':'..lockName..':expire_time');           redis.call('hdel',KEYS[1], ARGV[i]..':'..lockName..':lock_count');           redis.call('hdel',KEYS[1], ARGV[i]);           hasDeleted = 1;       else           if(tonumber(expireTime) < newExpireTime) then                redis.call('hset', KEYS[1], ARGV[i]..':'..lockName..':expire_time', newExpireTime);           end;           allDeleted = 0;       end;   else       allDeleted = 0;       hasFailed = 1;   end;end;if(hasFailed ~= 0) then   return nil;end;if(hasDeleted) then   redis.call(ARGV[4], KEYS[2], ARGV[2]); end;if(allDeleted == 1) then   redis.call('set', KEYS[3], 1, 'px', ARGV[5]); else    redis.call('set', KEYS[3], 0, 'px', ARGV[5]);    local expireTime = redis.call('pttl',KEYS[1]);   if(tonumber(ARGV[3]) > tonumber(expireTime)) then       redis.call('pexpire',KEYS[1], ARGV[3]);   end;end;return allDeleted;", Arrays.asList(this.getRawName(), this.getChannelName(), this.getUnlockLatchName(requestId)), params.toArray());
    }
    
    @Override
    public void lockInterruptibly() throws InterruptedException {
        this.lock(-1L, null, false);
    }
    
    @Override
    public boolean tryLock() {
        return this.get(this.tryLockAsync());
    }
    
    @Override
    public boolean tryLock(final long waitTime, final TimeUnit unit) throws InterruptedException {
        return this.tryLock(waitTime, -1L, unit);
    }
    
    @Override
    public RFuture<Boolean> forceUnlockAsync() {
        this.cancelExpirationRenewal(null, null);
        final List<Object> params = new ArrayList<Object>();
        params.add(LockPubSub.UNLOCK_MESSAGE);
        params.add(this.getSubscribeService().getPublishCommand());
        params.addAll(this.fields);
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local removeCount = 0;for i=3, #ARGV, 1 do     local lockName = redis.call('hget', KEYS[1], ARGV[i]);     local count = redis.call('HDEL', KEYS[1], ARGV[i]);     redis.call('HDEL', KEYS[1], ARGV[i]..':'..lockName..':expire_time');     redis.call('HDEL', KEYS[1], ARGV[i]..':'..lockName..':lock_count');     removeCount = removeCount+count;end; redis.call(ARGV[2], KEYS[2], ARGV[1]); return removeCount; ", Arrays.asList(this.getRawName(), this.getChannelName()), params.toArray());
    }
    
    @Override
    public RFuture<Void> unlockAsync() {
        return this.unlockAsync(Thread.currentThread().getId());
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
    public RFuture<Void> lockAsync(final long leaseTime, final TimeUnit unit, final long currentThreadId) {
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        final RFuture<Long> ttlFuture = this.tryLockInnerAsync(leaseTime, unit, currentThreadId);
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
                final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe();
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
    
    @Override
    public RFuture<Boolean> tryLockAsync() {
        return this.getServiceManager().execute(() -> this.tryAcquireOnceAsync(-1L, null, Thread.currentThread().getId()));
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long threadId) {
        return this.getServiceManager().execute(() -> this.tryAcquireOnceAsync(-1L, null, threadId));
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final TimeUnit unit) {
        return this.getServiceManager().execute(() -> this.tryLockAsync(waitTime, -1L, unit, Thread.currentThread().getId()));
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final long leaseTime, final TimeUnit unit) {
        return this.getServiceManager().execute(() -> this.tryLockAsync(waitTime, leaseTime, unit, Thread.currentThread().getId()));
    }
    
    @Override
    public RFuture<Boolean> tryLockAsync(final long waitTime, final long leaseTime, final TimeUnit unit, final long currentThreadId) {
        final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
        final AtomicLong time = new AtomicLong(unit.toMillis(waitTime));
        final long currentTime = System.currentTimeMillis();
        final RFuture<Long> ttlFuture = this.tryAcquireAsync0(leaseTime, unit, currentThreadId);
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
                    final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe();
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
                            this.tryLockAsync(time, leaseTime, unit, r, result, currentThreadId);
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
    
    @Override
    public RFuture<Boolean> isHeldByThreadAsync(final long threadId) {
        final List<String> params = new ArrayList<String>();
        params.add(String.valueOf(System.currentTimeMillis()));
        params.add(this.getLockName(threadId));
        params.addAll(this.fields);
        return this.commandExecutor.syncedEval(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local currentTime = tonumber(ARGV[1]);local currentThread = ARGV[2];if (redis.call('exists',KEYS[1]) > 0) then   for i=4, #ARGV, 1 do        local expireTime = redis.call('hget', KEYS[1], ARGV[i]..':'..currentThread..':expire_time');        if(expireTime == false or tonumber(expireTime) < currentTime) then            return 0;       end;   end; else   return 0;end;return 1;", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<Integer> getHoldCountAsync() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> isLockedAsync() {
        final List<String> params = new ArrayList<String>();
        params.add(String.valueOf(System.currentTimeMillis()));
        params.addAll(this.fields);
        return this.commandExecutor.syncedEval(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local currentTime = tonumber(ARGV[1]);for i = 2,#ARGV,1 do   local localThread = redis.call('hget', KEYS[1], ARGV[i]);   if(localThread ~= false) then       local expireTime = redis.call('hget', KEYS[1], ARGV[i]..':'..localThread..':expire_time');       if (expireTime ~= false and tonumber(expireTime) >= currentTime) then           return 1;       end;   end;end;return 0;", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<Long> remainTimeToLiveAsync() {
        throw new UnsupportedOperationException();
    }
    
    private void tryLockAsync(final AtomicLong time, final long leaseTime, final TimeUnit unit, final RedissonLockEntry entry, final CompletableFuture<Boolean> result, final long currentThreadId) {
        if (result.isDone()) {
            this.unsubscribe(entry);
            return;
        }
        if (time.get() <= 0L) {
            this.unsubscribe(entry);
            this.trySuccessFalse(currentThreadId, result);
            return;
        }
        final long curr = System.currentTimeMillis();
        final RFuture<Long> ttlFuture = this.tryLockInnerAsync(leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((ttl, e) -> {
            if (e != null) {
                this.unsubscribe(entry);
                result.completeExceptionally(e);
            }
            else if (ttl == null) {
                this.unsubscribe(entry);
                if (!result.complete(true)) {
                    this.unlockAsync(currentThreadId);
                }
            }
            else {
                final long el = System.currentTimeMillis() - curr;
                time.addAndGet(-el);
                if (time.get() <= 0L) {
                    this.unsubscribe(entry);
                    this.trySuccessFalse(currentThreadId, result);
                }
                else {
                    final long current = System.currentTimeMillis();
                    if (entry.getLatch().tryAcquire()) {
                        this.tryLockAsync(time, leaseTime, unit, entry, result, currentThreadId);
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
                            this.tryLockAsync(time, leaseTime, unit, entry, result, currentThreadId);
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
                                    this.tryLockAsync(time, leaseTime, unit, entry, result, currentThreadId);
                                }
                            }, t, TimeUnit.MILLISECONDS);
                            futureRef.set(scheduledFuture);
                        }
                    }
                }
            }
        });
    }
    
    private void lockAsync(final long leaseTime, final TimeUnit unit, final RedissonLockEntry entry, final CompletableFuture<Void> result, final long currentThreadId) {
        final RFuture<Long> ttlFuture = this.tryLockInnerAsync(leaseTime, unit, currentThreadId);
        ttlFuture.whenComplete((ttl, e) -> {
            if (e != null) {
                this.unsubscribe(entry);
                result.completeExceptionally(e);
            }
            else if (ttl == null) {
                this.unsubscribe(entry);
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
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)RedissonFasterMultiLock.class);
    }
}
