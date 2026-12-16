// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.ByteArrayCodec;
import io.netty.buffer.ByteBufUtil;
import java.util.ArrayList;
import io.netty.util.TimerTask;
import io.netty.util.Timeout;
import java.util.concurrent.atomic.AtomicReference;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletableFuture;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.SemaphorePubSub;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPermitExpirableSemaphore;

public class RedissonPermitExpirableSemaphore extends RedissonExpirable implements RPermitExpirableSemaphore
{
    private static final Logger LOGGER;
    private final String channelName;
    private final SemaphorePubSub semaphorePubSub;
    private final String timeoutName;
    private final long nonExpirableTimeout = 922337203685477L;
    
    public RedissonPermitExpirableSemaphore(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
        this.timeoutName = RedissonObject.suffixName(this.getRawName(), "timeout");
        this.semaphorePubSub = commandExecutor.getConnectionManager().getSubscribeService().getSemaphorePubSub();
        this.channelName = RedissonObject.prefixName("redisson_sc", this.getRawName());
    }
    
    @Override
    public String acquire() throws InterruptedException {
        return this.acquire(-1L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public List<String> acquire(final int permits) throws InterruptedException {
        return this.acquire(permits, -1L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public String acquire(final long leaseTime, final TimeUnit timeUnit) throws InterruptedException {
        final List<String> ids = this.acquire(1, leaseTime, timeUnit);
        return getFirstOrNull(ids);
    }
    
    @Override
    public List<String> acquire(final int permits, final long leaseTime, final TimeUnit timeUnit) throws InterruptedException {
        List<String> ids = this.tryAcquire(permits, leaseTime, timeUnit);
        if (!ids.isEmpty() && !hasOnlyNearestTimeout(ids)) {
            return ids;
        }
        final CompletableFuture<RedissonLockEntry> future = this.subscribe();
        this.semaphorePubSub.timeout();
        final RedissonLockEntry entry = this.commandExecutor.getInterrupted(future);
        try {
            while (true) {
                ids = this.tryAcquire(permits, leaseTime, timeUnit);
                Long nearestTimeout;
                if (ids.isEmpty()) {
                    nearestTimeout = null;
                }
                else {
                    if (!hasOnlyNearestTimeout(ids)) {
                        break;
                    }
                    nearestTimeout = Long.parseLong(ids.get(0).substring(1)) - System.currentTimeMillis();
                }
                if (nearestTimeout != null) {
                    entry.getLatch().tryAcquire(permits, nearestTimeout, TimeUnit.MILLISECONDS);
                }
                else {
                    entry.getLatch().acquire(permits);
                }
            }
            return ids;
        }
        finally {
            this.unsubscribe(entry);
        }
    }
    
    @Override
    public RFuture<String> acquireAsync() {
        final CompletionStage<String> future = this.acquireAsync(1).thenApply((Function<? super Object, ? extends String>)RedissonPermitExpirableSemaphore::getFirstOrNull);
        return new CompletableFutureWrapper<String>(future);
    }
    
    @Override
    public RFuture<List<String>> acquireAsync(final int permits) {
        return this.acquireAsync(permits, -1L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public RFuture<String> acquireAsync(final long leaseTime, final TimeUnit timeUnit) {
        final CompletionStage<String> future = this.acquireAsync(1, leaseTime, timeUnit).thenApply((Function<? super Object, ? extends String>)RedissonPermitExpirableSemaphore::getFirstOrNull);
        return new CompletableFutureWrapper<String>(future);
    }
    
    @Override
    public RFuture<List<String>> acquireAsync(final int permits, final long leaseTime, final TimeUnit timeUnit) {
        final long timeoutDate = this.calcTimeout(leaseTime, timeUnit);
        final RFuture<List<String>> tryAcquireFuture = this.tryAcquireAsync(permits, timeoutDate);
        final CompletionStage<List<String>> f = tryAcquireFuture.thenCompose(ids -> {
            if (!ids.isEmpty() && !hasOnlyNearestTimeout(ids)) {
                return CompletableFuture.completedFuture(ids);
            }
            else {
                final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe();
                this.semaphorePubSub.timeout();
                return subscribeFuture.thenCompose(res -> this.acquireAsync(permits, res, leaseTime, timeUnit));
            }
        });
        f.whenComplete((r, e) -> {
            if (f.toCompletableFuture().isCancelled()) {
                tryAcquireFuture.whenComplete((ids, ex) -> {
                    if (!ids.isEmpty() && !hasOnlyNearestTimeout(ids)) {
                        this.releaseAsync(ids);
                    }
                });
            }
            return;
        });
        return new CompletableFutureWrapper<List<String>>(f);
    }
    
    private void tryAcquireAsync(final AtomicLong time, final int permits, final RedissonLockEntry entry, final CompletableFuture<List<String>> result, final long leaseTime, final TimeUnit timeUnit) {
        if (result.isDone()) {
            this.unsubscribe(entry);
            return;
        }
        if (time.get() <= 0L) {
            this.unsubscribe(entry);
            result.complete(Collections.emptyList());
            return;
        }
        final long timeoutDate = this.calcTimeout(leaseTime, timeUnit);
        final long curr = System.currentTimeMillis();
        final RFuture<List<String>> tryAcquireFuture = this.tryAcquireAsync(permits, timeoutDate);
        tryAcquireFuture.whenComplete((ids, e) -> {
            if (e != null) {
                this.unsubscribe(entry);
                result.completeExceptionally(e);
            }
            else {
                Long nearestTimeout;
                if (ids.isEmpty()) {
                    nearestTimeout = null;
                }
                else if (hasOnlyNearestTimeout(ids)) {
                    nearestTimeout = Long.parseLong(ids.get(0).substring(1)) - System.currentTimeMillis();
                }
                else {
                    this.unsubscribe(entry);
                    if (!result.complete(ids)) {
                        this.releaseAsync(ids);
                    }
                    return;
                }
                final long el = System.currentTimeMillis() - curr;
                time.addAndGet(-el);
                if (time.get() <= 0L) {
                    this.unsubscribe(entry);
                    result.complete(Collections.emptyList());
                }
                else {
                    final long current = System.currentTimeMillis();
                    if (entry.getLatch().tryAcquire()) {
                        this.tryAcquireAsync(time, permits, entry, result, leaseTime, timeUnit);
                    }
                    else {
                        final AtomicReference<Timeout> waitTimeoutFutureRef = new AtomicReference<Timeout>();
                        Timeout scheduledFuture;
                        if (nearestTimeout != null) {
                            scheduledFuture = this.getServiceManager().newTimeout((TimerTask)new TimerTask() {
                                final /* synthetic */ AtomicReference val$waitTimeoutFutureRef;
                                final /* synthetic */ long val$current;
                                final /* synthetic */ AtomicLong val$time;
                                final /* synthetic */ int val$permits;
                                final /* synthetic */ RedissonLockEntry val$entry;
                                final /* synthetic */ CompletableFuture val$result;
                                final /* synthetic */ long val$leaseTime;
                                final /* synthetic */ TimeUnit val$timeUnit;
                                
                                public void run(final Timeout timeout) throws Exception {
                                    if (this.val$waitTimeoutFutureRef.get() != null && !this.val$waitTimeoutFutureRef.get().cancel()) {
                                        return;
                                    }
                                    final long elapsed = System.currentTimeMillis() - this.val$current;
                                    this.val$time.addAndGet(-elapsed);
                                    RedissonPermitExpirableSemaphore.this.tryAcquireAsync(this.val$time, this.val$permits, this.val$entry, this.val$result, this.val$leaseTime, this.val$timeUnit);
                                }
                            }, nearestTimeout, TimeUnit.MILLISECONDS);
                        }
                        else {
                            scheduledFuture = null;
                        }
                        final Runnable listener = () -> {
                            if (waitTimeoutFutureRef.get() != null && !waitTimeoutFutureRef.get().cancel()) {
                                entry.getLatch().release();
                                return;
                            }
                            else if (scheduledFuture != null && !scheduledFuture.cancel()) {
                                entry.getLatch().release();
                                return;
                            }
                            else {
                                final long elapsed = System.currentTimeMillis() - current;
                                time.addAndGet(-elapsed);
                                this.tryAcquireAsync(time, permits, entry, result, leaseTime, timeUnit);
                                return;
                            }
                        };
                        entry.addListener(listener);
                        final long t = time.get();
                        final Timeout waitTimeoutFuture = this.getServiceManager().newTimeout((TimerTask)new TimerTask() {
                            final /* synthetic */ Timeout val$scheduledFuture;
                            final /* synthetic */ RedissonLockEntry val$entry;
                            final /* synthetic */ Runnable val$listener;
                            final /* synthetic */ long val$current;
                            final /* synthetic */ AtomicLong val$time;
                            final /* synthetic */ int val$permits;
                            final /* synthetic */ CompletableFuture val$result;
                            final /* synthetic */ long val$leaseTime;
                            final /* synthetic */ TimeUnit val$timeUnit;
                            
                            public void run(final Timeout timeout) throws Exception {
                                if (this.val$scheduledFuture != null && !this.val$scheduledFuture.cancel()) {
                                    return;
                                }
                                if (this.val$entry.removeListener(this.val$listener)) {
                                    final long elapsed = System.currentTimeMillis() - this.val$current;
                                    this.val$time.addAndGet(-elapsed);
                                    RedissonPermitExpirableSemaphore.this.tryAcquireAsync(this.val$time, this.val$permits, this.val$entry, this.val$result, this.val$leaseTime, this.val$timeUnit);
                                }
                            }
                        }, t, TimeUnit.MILLISECONDS);
                        waitTimeoutFutureRef.set(waitTimeoutFuture);
                    }
                }
            }
        });
    }
    
    private CompletableFuture<List<String>> acquireAsync(final int permits, final RedissonLockEntry entry, final long leaseTime, final TimeUnit timeUnit) {
        final long timeoutDate = this.calcTimeout(leaseTime, timeUnit);
        final CompletableFuture<List<String>> tryAcquireFuture = this.tryAcquireAsync(permits, timeoutDate).toCompletableFuture();
        return tryAcquireFuture.whenComplete((p, e) -> {
            if (e != null) {
                this.unsubscribe(entry);
            }
        }).thenCompose(ids -> {
            Long nearestTimeout;
            if (ids.isEmpty()) {
                nearestTimeout = null;
            }
            else if (hasOnlyNearestTimeout(ids)) {
                nearestTimeout = Long.parseLong(ids.get(0).substring(1)) - System.currentTimeMillis();
            }
            else {
                this.unsubscribe(entry);
                return CompletableFuture.completedFuture(ids);
            }
            if (entry.getLatch().tryAcquire(permits)) {
                return (CompletableFuture<List>)this.acquireAsync(permits, entry, leaseTime, timeUnit);
            }
            else {
                final CompletableFuture<List<String>> res = new CompletableFuture<List<String>>();
                Timeout scheduledFuture;
                if (nearestTimeout != null) {
                    scheduledFuture = this.getServiceManager().newTimeout(timeout -> {
                        final CompletableFuture<List<String>> r = this.acquireAsync(permits, entry, leaseTime, timeUnit);
                        this.commandExecutor.transfer(r, res);
                    }, nearestTimeout, TimeUnit.MILLISECONDS);
                }
                else {
                    scheduledFuture = null;
                }
                final Runnable listener = () -> {
                    if (scheduledFuture != null && !scheduledFuture.cancel()) {
                        entry.getLatch().release();
                        return;
                    }
                    else {
                        final CompletableFuture<List<String>> r = this.acquireAsync(permits, entry, leaseTime, timeUnit);
                        this.commandExecutor.transfer(r, res);
                        return;
                    }
                };
                entry.addListener(listener);
                return (CompletableFuture<List>)res;
            }
        });
    }
    
    @Override
    public String tryAcquire() {
        final List<String> ids = this.tryAcquire(1);
        return getFirstOrNull(ids);
    }
    
    @Override
    public List<String> tryAcquire(final int permits) {
        final List<String> ids = this.tryAcquire(permits, -1L, TimeUnit.MILLISECONDS);
        if (hasOnlyNearestTimeout(ids)) {
            return Collections.emptyList();
        }
        return ids;
    }
    
    private List<String> tryAcquire(final int permits, final long leaseTime, final TimeUnit timeUnit) {
        final long timeoutDate = this.calcTimeout(leaseTime, timeUnit);
        return this.get(this.tryAcquireAsync(permits, timeoutDate));
    }
    
    private long calcTimeout(final long leaseTime, final TimeUnit timeUnit) {
        if (leaseTime != -1L) {
            return System.currentTimeMillis() + timeUnit.toMillis(leaseTime);
        }
        return 922337203685477L;
    }
    
    @Override
    public RFuture<String> tryAcquireAsync() {
        final CompletionStage<String> future = this.tryAcquireAsync(1).thenApply((Function<? super Object, ? extends String>)RedissonPermitExpirableSemaphore::getFirstOrNull);
        return new CompletableFutureWrapper<String>(future);
    }
    
    @Override
    public RFuture<List<String>> tryAcquireAsync(final int permits) {
        final CompletableFuture<List<String>> future = this.tryAcquireAsync(permits, 922337203685477L).toCompletableFuture().thenApply(ids -> {
            if (hasOnlyNearestTimeout(ids)) {
                return null;
            }
            else {
                return (List<String>)(List<String>)ids;
            }
        });
        future.whenComplete((ids, e) -> {
            if (future.isCancelled() && !ids.isEmpty() && !hasOnlyNearestTimeout(ids)) {
                this.releaseAsync(ids);
            }
            return;
        });
        return new CompletableFutureWrapper<List<String>>(future);
    }
    
    private RFuture<List<String>> tryAcquireAsync(final int permits, final long timeoutDate) {
        if (permits < 0) {
            throw new IllegalArgumentException("Permits amount can't be negative");
        }
        final List<String> ids = new ArrayList<String>(permits);
        for (int i = 0; i < permits; ++i) {
            ids.add(this.getServiceManager().generateId());
        }
        return this.getServiceManager().execute(() -> {
            final RFuture<List<String>> future = this.tryAcquireAsync(ids, timeoutDate);
            return this.commandExecutor.handleNoSync((CompletionStage<List<String>>)future, () -> this.releaseAsync(ids));
        });
    }
    
    private RFuture<List<String>> tryAcquireAsync(final List<String> ids, final long timeoutDate) {
        final List<Object> params = new ArrayList<Object>();
        params.add(ids.size());
        params.add(timeoutDate);
        params.add(System.currentTimeMillis());
        params.add(922337203685477L);
        params.add(this.getSubscribeService().getPublishCommand());
        for (final String permitId : ids) {
            params.add(ByteBufUtil.decodeHexDump((CharSequence)permitId));
        }
        final CompletionStage<List<String>> future = this.commandExecutor.syncedEvalNoRetry(this.getRawName(), ByteArrayCodec.INSTANCE, RedisCommands.EVAL_STRING, "local expiredIds = redis.call('zrangebyscore', KEYS[2], 0, ARGV[3], 'limit', 0, ARGV[1]); if #expiredIds > 0 then redis.call('zrem', KEYS[2], unpack(expiredIds)); local value = redis.call('incrby', KEYS[1], #expiredIds); if tonumber(value) > 0 then redis.call(ARGV[5], KEYS[3], value); end;end; local value = redis.call('get', KEYS[1]); if (value ~= false and tonumber(value) >= tonumber(ARGV[1])) then redis.call('decrby', KEYS[1], ARGV[1]); for i = 6, #ARGV, 1 do redis.call('zadd', KEYS[2], ARGV[2], ARGV[i]); end; local ttl = redis.call('pttl', KEYS[1]); if ttl > 0 then redis.call('pexpire', KEYS[2], ttl); end; return 'OK'; end; local v = redis.call('zrange', KEYS[2], 0, 0, 'WITHSCORES'); if v[1] ~= nil and v[2] ~= ARGV[4] then return ':' .. tostring(v[2]); end return nil;", Arrays.asList(this.getRawName(), this.timeoutName, this.channelName), params.toArray()).thenApply(result -> {
            if (result == null) {
                return Collections.emptyList();
            }
            else if (result.equals("OK")) {
                return ids;
            }
            else {
                return (List<Object>)Collections.singletonList(result);
            }
        });
        return new CompletableFutureWrapper<List<String>>(future);
    }
    
    @Override
    public RFuture<String> tryAcquireAsync(final long waitTime, final TimeUnit unit) {
        final CompletionStage<String> future = this.tryAcquireAsync(1, waitTime, -1L, unit).thenApply((Function<? super Object, ? extends String>)RedissonPermitExpirableSemaphore::getFirstOrNull);
        return new CompletableFutureWrapper<String>(future);
    }
    
    @Override
    public String tryAcquire(final long waitTime, final long leaseTime, final TimeUnit unit) throws InterruptedException {
        final List<String> ids = this.tryAcquire(1, waitTime, leaseTime, unit);
        return getFirstOrNull(ids);
    }
    
    @Override
    public RFuture<String> tryAcquireAsync(final long waitTime, final long leaseTime, final TimeUnit unit) {
        final CompletionStage<String> future = this.tryAcquireAsync(1, waitTime, leaseTime, unit).thenApply((Function<? super Object, ? extends String>)RedissonPermitExpirableSemaphore::getFirstOrNull);
        return new CompletableFutureWrapper<String>(future);
    }
    
    @Override
    public List<String> tryAcquire(final int permits, final long waitTime, final long leaseTime, final TimeUnit unit) throws InterruptedException {
        long time = unit.toMillis(waitTime);
        long current = System.currentTimeMillis();
        List<String> ids = this.tryAcquire(permits, leaseTime, unit);
        if (!ids.isEmpty() && !hasOnlyNearestTimeout(ids)) {
            return ids;
        }
        time -= System.currentTimeMillis() - current;
        if (time <= 0L) {
            return Collections.emptyList();
        }
        current = System.currentTimeMillis();
        final CompletableFuture<RedissonLockEntry> future = this.subscribe();
        RedissonLockEntry entry;
        try {
            entry = future.get(time, TimeUnit.MILLISECONDS);
        }
        catch (final ExecutionException e) {
            RedissonPermitExpirableSemaphore.LOGGER.error(e.getMessage(), (Throwable)e);
            return Collections.emptyList();
        }
        catch (final TimeoutException e2) {
            return Collections.emptyList();
        }
        try {
            time -= System.currentTimeMillis() - current;
            if (time <= 0L) {
                return Collections.emptyList();
            }
            while (true) {
                current = System.currentTimeMillis();
                ids = this.tryAcquire(permits, leaseTime, unit);
                Long nearestTimeout;
                if (ids.isEmpty()) {
                    nearestTimeout = null;
                }
                else {
                    if (!hasOnlyNearestTimeout(ids)) {
                        return ids;
                    }
                    nearestTimeout = Long.parseLong(ids.get(0).substring(1)) - System.currentTimeMillis();
                }
                time -= System.currentTimeMillis() - current;
                if (time <= 0L) {
                    return Collections.emptyList();
                }
                current = System.currentTimeMillis();
                if (nearestTimeout != null) {
                    entry.getLatch().tryAcquire(permits, Math.min(time, nearestTimeout), TimeUnit.MILLISECONDS);
                }
                else {
                    entry.getLatch().tryAcquire(permits, time, TimeUnit.MILLISECONDS);
                }
                final long elapsed = System.currentTimeMillis() - current;
                time -= elapsed;
                if (time <= 0L) {
                    return Collections.emptyList();
                }
            }
        }
        finally {
            this.unsubscribe(entry);
        }
    }
    
    @Override
    public RFuture<List<String>> tryAcquireAsync(final int permits, final long waitTime, final long leaseTime, final TimeUnit timeUnit) {
        final CompletableFuture<List<String>> result = new CompletableFuture<List<String>>();
        final AtomicLong time = new AtomicLong(timeUnit.toMillis(waitTime));
        final long curr = System.currentTimeMillis();
        final long timeoutDate = this.calcTimeout(leaseTime, timeUnit);
        this.tryAcquireAsync(permits, timeoutDate).whenComplete((ids, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
                return;
            }
            else if (!ids.isEmpty() && !hasOnlyNearestTimeout(ids)) {
                if (!result.complete(ids)) {
                    this.releaseAsync(ids);
                }
                return;
            }
            else {
                final long el = System.currentTimeMillis() - curr;
                time.addAndGet(-el);
                if (time.get() <= 0L) {
                    result.complete(Collections.emptyList());
                    return;
                }
                else {
                    final long current = System.currentTimeMillis();
                    final AtomicReference<Timeout> futureRef = new AtomicReference<Timeout>();
                    final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe();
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
                            this.tryAcquireAsync(time, permits, r, result, leaseTime, timeUnit);
                            return;
                        }
                    });
                    if (!subscribeFuture.isDone()) {
                        final Timeout scheduledFuture = this.getServiceManager().newTimeout((TimerTask)new TimerTask() {
                            final /* synthetic */ CompletableFuture val$subscribeFuture;
                            final /* synthetic */ CompletableFuture val$result;
                            
                            public void run(final Timeout timeout) throws Exception {
                                if (!this.val$subscribeFuture.isDone()) {
                                    this.val$result.complete(Collections.emptyList());
                                }
                            }
                        }, time.get(), TimeUnit.MILLISECONDS);
                        futureRef.set(scheduledFuture);
                    }
                    return;
                }
            }
        });
        return new CompletableFutureWrapper<List<String>>(result);
    }
    
    private CompletableFuture<RedissonLockEntry> subscribe() {
        return this.semaphorePubSub.subscribe();
    }
    
    private void unsubscribe(final RedissonLockEntry entry) {
        this.semaphorePubSub.unsubscribe();
    }
    
    @Override
    public String tryAcquire(final long waitTime, final TimeUnit unit) throws InterruptedException {
        final List<String> ids = this.tryAcquire(1, waitTime, -1L, unit);
        if (ids.isEmpty() || hasOnlyNearestTimeout(ids)) {
            return null;
        }
        return ids.get(0);
    }
    
    @Override
    public void release(final String permitId) {
        this.get(this.releaseAsync(permitId));
    }
    
    @Override
    public void release(final List<String> permitsIds) {
        this.get(this.releaseAsync(permitsIds));
    }
    
    @Override
    public boolean tryRelease(final String permitId) {
        return this.get(this.tryReleaseAsync(permitId));
    }
    
    @Override
    public int tryRelease(final List<String> permitsIds) {
        return this.get(this.tryReleaseAsync(permitsIds));
    }
    
    @Override
    public RFuture<Boolean> tryReleaseAsync(final String permitId) {
        if (permitId == null) {
            throw new IllegalArgumentException("permitId can't be null");
        }
        final byte[] id = ByteBufUtil.decodeHexDump((CharSequence)permitId);
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local expire = redis.call('zscore', KEYS[3], ARGV[1]);local removed = redis.call('zrem', KEYS[3], ARGV[1]);if tonumber(removed) ~= 1 then return 0;end;local value = redis.call('incrby', KEYS[1], ARGV[2]); redis.call(ARGV[4], KEYS[2], value); if tonumber(expire) <= tonumber(ARGV[3]) then return 0;end;return 1;", Arrays.asList(this.getRawName(), this.channelName, this.timeoutName), id, 1, System.currentTimeMillis(), this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public RFuture<Integer> tryReleaseAsync(final List<String> permitsIds) {
        if (permitsIds == null || permitsIds.isEmpty()) {
            throw new IllegalArgumentException("permitIds can't be null or empty");
        }
        final List<Object> params = new ArrayList<Object>(permitsIds.size() + 3);
        params.add(permitsIds.size());
        params.add(System.currentTimeMillis());
        params.add(this.getSubscribeService().getPublishCommand());
        for (final String permitId : permitsIds) {
            params.add(ByteBufUtil.decodeHexDump((CharSequence)permitId));
        }
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "for i = 4, #ARGV, 1 do local expire = redis.call('zscore', KEYS[3], ARGV[i]);if expire== false or tonumber(expire) <= tonumber(ARGV[2]) then return 0;end; end; local expiredIds = redis.call('zrangebyscore', KEYS[3], 0, ARGV[2], 'limit', 0, -1); if #expiredIds > 0 then redis.call('zrem', KEYS[3], unpack(expiredIds)); local value = redis.call('incrby', KEYS[1], #expiredIds); if tonumber(value) > 0 then redis.call(ARGV[3], KEYS[2], value); end; end; local keys = {}; for i = 4, #ARGV, 1 do table.insert(keys, ARGV[i]); end; local removed = redis.call('zrem', KEYS[3], unpack(keys)); redis.call('incrby', KEYS[1], removed); redis.call(ARGV[3], KEYS[2], removed); return removed;", Arrays.asList(this.getRawName(), this.channelName, this.timeoutName), params.toArray());
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        final List<Object> keys = Arrays.asList(this.getRawName(), this.timeoutName);
        return super.sizeInMemoryAsync(keys);
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.timeoutName);
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.timeoutName);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.getRawName(), this.timeoutName);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.timeoutName);
    }
    
    @Override
    public RFuture<Void> releaseAsync(final String permitId) {
        final CompletionStage<Void> f = this.tryReleaseAsync(permitId).handle((res, e) -> {
            if (e != null) {
                throw new CompletionException(e);
            }
            else if (res) {
                return null;
            }
            else {
                new(java.util.concurrent.CompletionException.class)();
                new IllegalArgumentException("Permit with id " + permitId + " has already been released or doesn't exist");
                final IllegalArgumentException cause;
                new CompletionException(cause);
                throw;
            }
        });
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public RFuture<Void> releaseAsync(final List<String> permitsIds) {
        final CompletionStage<Void> f = this.tryReleaseAsync(permitsIds).handle((res, e) -> {
            if (e != null) {
                throw new CompletionException(e);
            }
            else if (res == permitsIds.size()) {
                return null;
            }
            else {
                new(java.util.concurrent.CompletionException.class)();
                new IllegalArgumentException("Permits with ids " + permitsIds + " have already been released or don't exist");
                final IllegalArgumentException cause;
                new CompletionException(cause);
                throw;
            }
        });
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public int availablePermits() {
        return this.get(this.availablePermitsAsync());
    }
    
    @Override
    public int getPermits() {
        return this.get(this.getPermitsAsync());
    }
    
    @Override
    public int acquiredPermits() {
        return this.get(this.acquiredPermitsAsync());
    }
    
    @Override
    public RFuture<Integer> availablePermitsAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local expiredIds = redis.call('zrangebyscore', KEYS[2], 0, ARGV[1], 'limit', 0, -1); if #expiredIds > 0 then redis.call('zrem', KEYS[2], unpack(expiredIds)); local value = redis.call('incrby', KEYS[1], #expiredIds); if tonumber(value) > 0 then redis.call(ARGV[2], KEYS[3], value); end;return value; end; local ret = redis.call('get', KEYS[1]); return ret == false and 0 or ret;", Arrays.asList(this.getRawName(), this.timeoutName, this.channelName), System.currentTimeMillis(), this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public RFuture<Integer> getPermitsAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local expiredIds = redis.call('zrangebyscore', KEYS[2], 0, ARGV[1], 'limit', 0, -1); if #expiredIds > 0 then redis.call('zrem', KEYS[2], unpack(expiredIds)); local value = redis.call('incrby', KEYS[1], #expiredIds); if tonumber(value) > 0 then redis.call(ARGV[2], KEYS[3], value); end;end; local available = redis.call('get', KEYS[1]); if available == false then return 0 end;local acquired = redis.call('zcount', KEYS[2], 0, '+inf'); if acquired == false then return tonumber(available) end;return tonumber(available) + acquired;", Arrays.asList(this.getRawName(), this.timeoutName, this.channelName), System.currentTimeMillis(), this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public RFuture<Integer> acquiredPermitsAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local expiredIds = redis.call('zrangebyscore', KEYS[2], 0, ARGV[1], 'limit', 0, -1); if #expiredIds > 0 then redis.call('zrem', KEYS[2], unpack(expiredIds)); local value = redis.call('incrby', KEYS[1], #expiredIds); if tonumber(value) > 0 then redis.call(ARGV[2], KEYS[3], value); end;end; local acquired = redis.call('zcount', KEYS[2], 0, '+inf'); return acquired == false and 0 or acquired;", Arrays.asList(this.getRawName(), this.timeoutName, this.channelName), System.currentTimeMillis(), this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public boolean trySetPermits(final int permits) {
        return this.get(this.trySetPermitsAsync(permits));
    }
    
    @Override
    public void setPermits(final int permits) {
        this.get(this.setPermitsAsync(permits));
    }
    
    @Override
    public RFuture<Void> setPermitsAsync(final int permits) {
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_VOID, "local available = redis.call('get', KEYS[1]); if (available == false) then redis.call('set', KEYS[1], ARGV[1]); redis.call(ARGV[2], KEYS[2], ARGV[1]); return;end;local acquired = redis.call('zcount', KEYS[3], 0, '+inf'); local maximum = (acquired == false and 0 or acquired) + tonumber(available); if (maximum == tonumber(ARGV[1])) then return;end;redis.call('incrby', KEYS[1], tonumber(ARGV[1]) - maximum); redis.call(ARGV[2], KEYS[2], ARGV[1]);", Arrays.asList(this.getRawName(), this.channelName, this.timeoutName), permits, this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public RFuture<Boolean> trySetPermitsAsync(final int permits) {
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('get', KEYS[1]); if (value == false) then redis.call('set', KEYS[1], ARGV[1]); redis.call(ARGV[2], KEYS[2], ARGV[1]); return 1;end;return 0;", Arrays.asList(this.getRawName(), this.channelName), permits, this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public void addPermits(final int permits) {
        this.get(this.addPermitsAsync(permits));
    }
    
    @Override
    public RFuture<Void> addPermitsAsync(final int permits) {
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_VOID, "local value = redis.call('get', KEYS[1]); if (value == false) then value = 0;end;redis.call('set', KEYS[1], tonumber(value) + tonumber(ARGV[1])); if tonumber(ARGV[1]) > 0 then redis.call(ARGV[2], KEYS[2], ARGV[1]); end;", Arrays.asList(this.getRawName(), this.channelName), permits, this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public RFuture<Boolean> updateLeaseTimeAsync(final String permitId, final long leaseTime, final TimeUnit unit) {
        final long timeoutDate = this.calcTimeout(leaseTime, unit);
        final byte[] id = ByteBufUtil.decodeHexDump((CharSequence)permitId);
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local expiredIds = redis.call('zrangebyscore', KEYS[2], 0, ARGV[3], 'limit', 0, -1); if #expiredIds > 0 then redis.call('zrem', KEYS[2], unpack(expiredIds)); local value = redis.call('incrby', KEYS[1], #expiredIds); if tonumber(value) > 0 then redis.call(ARGV[4], KEYS[3], value); end;end; local value = redis.call('zscore', KEYS[2], ARGV[1]); if (value ~= false) then redis.call('zadd', KEYS[2], ARGV[2], ARGV[1]); return 1;end;return 0;", Arrays.asList(this.getRawName(), this.timeoutName, this.channelName), id, timeoutDate, System.currentTimeMillis(), this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public boolean updateLeaseTime(final String permitId, final long leaseTime, final TimeUnit unit) {
        return this.get(this.updateLeaseTimeAsync(permitId, leaseTime, unit));
    }
    
    @Override
    public RFuture<Long> getLeaseTimeAsync(final String permitId) {
        final byte[] id = ByteBufUtil.decodeHexDump((CharSequence)permitId);
        CompletionStage<Long> f = (CompletionStage<Long>)this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LONG, "local expiredIds = redis.call('zrangebyscore', KEYS[2], 0, ARGV[3], 'limit', 0, -1); if #expiredIds > 0 then redis.call('zrem', KEYS[2], unpack(expiredIds)); local value = redis.call('incrby', KEYS[1], #expiredIds); if tonumber(value) > 0 then redis.call(ARGV[4], KEYS[3], value); end;end; local value = redis.call('zscore', KEYS[2], ARGV[1]); if (value ~= false) then return tonumber(value) == tonumber(ARGV[2]) and -1 or tonumber(value) - tonumber(ARGV[3]);end;return 0;", Arrays.asList(this.getRawName(), this.timeoutName, this.channelName), id, 922337203685477L, System.currentTimeMillis(), this.getSubscribeService().getPublishCommand());
        f = f.handle((res, e) -> {
            if (e != null) {
                throw new CompletionException(e);
            }
            else if (res == 0L) {
                new(java.util.concurrent.CompletionException.class)();
                new IllegalArgumentException("Permit with id " + permitId + " has already been released or doesn't exist");
                final IllegalArgumentException cause;
                new CompletionException(cause);
                throw;
            }
            else {
                return res;
            }
        });
        return new CompletableFutureWrapper<Long>(f);
    }
    
    @Override
    public long getLeaseTime(final String permitId) {
        return this.get(this.getLeaseTimeAsync(permitId));
    }
    
    private static boolean hasOnlyNearestTimeout(final List<String> ids) {
        return ids.size() == 1 && ids.get(0).startsWith(":");
    }
    
    private static String getFirstOrNull(final List<String> ids) {
        if (ids.isEmpty()) {
            return null;
        }
        return ids.get(0);
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)RedissonPermitExpirableSemaphore.class);
    }
}
