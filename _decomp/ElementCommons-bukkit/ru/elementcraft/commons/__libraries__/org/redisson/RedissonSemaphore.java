// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import java.time.Instant;
import java.util.Date;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.time.Duration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.TimeUnit;
import io.netty.util.TimerTask;
import io.netty.util.Timeout;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.SemaphorePubSub;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;

public class RedissonSemaphore extends RedissonExpirable implements RSemaphore
{
    private static final Logger LOGGER;
    private final SemaphorePubSub semaphorePubSub;
    
    public RedissonSemaphore(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
        this.semaphorePubSub = this.getSubscribeService().getSemaphorePubSub();
    }
    
    String getChannelName() {
        return getChannelName(this.getRawName());
    }
    
    public static String getChannelName(final String name) {
        return RedissonObject.prefixName("redisson_sc", name);
    }
    
    @Override
    public void acquire() throws InterruptedException {
        this.acquire(1);
    }
    
    @Override
    public void acquire(final int permits) throws InterruptedException {
        if (this.tryAcquire(permits)) {
            return;
        }
        final CompletableFuture<RedissonLockEntry> future = this.subscribe();
        this.semaphorePubSub.timeout();
        final RedissonLockEntry entry = this.commandExecutor.getInterrupted(future);
        try {
            while (!this.tryAcquire(permits)) {
                entry.getLatch().acquire();
            }
        }
        finally {
            this.unsubscribe(entry);
        }
    }
    
    @Override
    public RFuture<Void> acquireAsync() {
        return this.acquireAsync(1);
    }
    
    @Override
    public RFuture<Void> acquireAsync(final int permits) {
        final CompletableFuture<Void> result = new CompletableFuture<Void>();
        final RFuture<Boolean> tryAcquireFuture = this.tryAcquireAsync(permits);
        tryAcquireFuture.whenComplete((res, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
                return;
            }
            else if (res) {
                if (!result.complete(null)) {
                    this.releaseAsync(permits);
                }
                return;
            }
            else {
                final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe();
                this.semaphorePubSub.timeout();
                subscribeFuture.whenComplete((r, e1) -> {
                    if (e1 != null) {
                        result.completeExceptionally(e1);
                    }
                    else {
                        this.acquireAsync(permits, r, result);
                    }
                });
                return;
            }
        });
        return new CompletableFutureWrapper<Void>(result);
    }
    
    private void tryAcquireAsync(final AtomicLong time, final int permits, final RedissonLockEntry entry, final CompletableFuture<Boolean> result) {
        if (result.isDone()) {
            this.unsubscribe(entry);
            return;
        }
        if (time.get() <= 0L) {
            this.unsubscribe(entry);
            result.complete(false);
            return;
        }
        final long curr = System.currentTimeMillis();
        final RFuture<Boolean> tryAcquireFuture = this.tryAcquireAsync(permits);
        tryAcquireFuture.whenComplete((res, e) -> {
            if (e != null) {
                this.unsubscribe(entry);
                result.completeExceptionally(e);
            }
            else if (res) {
                this.unsubscribe(entry);
                if (!result.complete(true)) {
                    this.releaseAsync(permits);
                }
            }
            else {
                final long el = System.currentTimeMillis() - curr;
                time.addAndGet(-el);
                if (time.get() <= 0L) {
                    this.unsubscribe(entry);
                    result.complete(false);
                }
                else {
                    final long current = System.currentTimeMillis();
                    if (entry.getLatch().tryAcquire()) {
                        this.tryAcquireAsync(time, permits, entry, result);
                    }
                    else {
                        final AtomicBoolean executed = new AtomicBoolean();
                        final AtomicReference<Timeout> futureRef = new AtomicReference<Timeout>();
                        final Runnable listener = () -> {
                            executed.set(true);
                            if (futureRef.get() != null && !futureRef.get().cancel()) {
                                entry.getLatch().release();
                                return;
                            }
                            else {
                                final long elapsed = System.currentTimeMillis() - current;
                                time.addAndGet(-elapsed);
                                this.tryAcquireAsync(time, permits, entry, result);
                                return;
                            }
                        };
                        entry.addListener(listener);
                        final long t = time.get();
                        if (!executed.get()) {
                            final Timeout scheduledFuture = this.commandExecutor.getServiceManager().newTimeout((TimerTask)new TimerTask() {
                                final /* synthetic */ RedissonLockEntry val$entry;
                                final /* synthetic */ Runnable val$listener;
                                final /* synthetic */ long val$current;
                                final /* synthetic */ AtomicLong val$time;
                                final /* synthetic */ int val$permits;
                                final /* synthetic */ CompletableFuture val$result;
                                
                                public void run(final Timeout timeout) throws Exception {
                                    if (this.val$entry.removeListener(this.val$listener)) {
                                        final long elapsed = System.currentTimeMillis() - this.val$current;
                                        this.val$time.addAndGet(-elapsed);
                                        RedissonSemaphore.this.tryAcquireAsync(this.val$time, this.val$permits, this.val$entry, this.val$result);
                                    }
                                }
                            }, t, TimeUnit.MILLISECONDS);
                            futureRef.set(scheduledFuture);
                        }
                    }
                }
            }
        });
    }
    
    private void acquireAsync(final int permits, final RedissonLockEntry entry, final CompletableFuture<Void> result) {
        if (result.isDone()) {
            this.unsubscribe(entry);
            return;
        }
        final RFuture<Boolean> tryAcquireFuture = this.tryAcquireAsync(permits);
        tryAcquireFuture.whenComplete((res, e) -> {
            if (e != null) {
                this.unsubscribe(entry);
                result.completeExceptionally(e);
            }
            else if (res) {
                this.unsubscribe(entry);
                if (!result.complete(null)) {
                    this.releaseAsync(permits);
                }
            }
            else if (entry.getLatch().tryAcquire()) {
                this.acquireAsync(permits, entry, result);
            }
            else {
                entry.addListener(() -> this.acquireAsync(permits, entry, result));
            }
        });
    }
    
    @Override
    public boolean tryAcquire() {
        return this.tryAcquire(1);
    }
    
    @Override
    public boolean tryAcquire(final int permits) {
        return this.get(this.tryAcquireAsync(permits));
    }
    
    @Override
    public RFuture<Boolean> tryAcquireAsync() {
        return this.tryAcquireAsync(1);
    }
    
    @Override
    public RFuture<Boolean> tryAcquireAsync(final int permits) {
        if (permits < 0) {
            throw new IllegalArgumentException("Permits amount can't be negative");
        }
        if (permits == 0) {
            return new CompletableFutureWrapper<Boolean>(true);
        }
        return this.commandExecutor.getServiceManager().execute(() -> {
            final RFuture<Boolean> future = this.tryAcquireAsync0(permits);
            return this.commandExecutor.handleNoSync((CompletionStage<Boolean>)future, () -> this.releaseAsync(permits));
        });
    }
    
    private RFuture<Boolean> tryAcquireAsync0(final int permits) {
        return this.commandExecutor.syncedEvalNoRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('get', KEYS[1]); if (value ~= false and tonumber(value) >= tonumber(ARGV[1])) then local val = redis.call('decrby', KEYS[1], ARGV[1]); return 1; end; return 0;", (List<Object>)Collections.singletonList(this.getRawName()), permits);
    }
    
    @Override
    public RFuture<Boolean> tryAcquireAsync(final long waitTime, final TimeUnit unit) {
        return this.tryAcquireAsync(1, waitTime, unit);
    }
    
    @Override
    public boolean tryAcquire(final Duration waitTime) throws InterruptedException {
        return this.tryAcquire(1, waitTime);
    }
    
    @Override
    public boolean tryAcquire(final int permits, final Duration waitTime) throws InterruptedException {
        RedissonSemaphore.LOGGER.debug("trying to acquire, permits: {}, waitTime: {}, name: {}", new Object[] { permits, waitTime, this.getName() });
        long time = waitTime.toMillis();
        long current = System.currentTimeMillis();
        if (this.tryAcquire(permits)) {
            RedissonSemaphore.LOGGER.debug("acquired, permits: {}, waitTime: {}, name: {}", new Object[] { permits, waitTime, this.getName() });
            return true;
        }
        time -= System.currentTimeMillis() - current;
        if (time <= 0L) {
            RedissonSemaphore.LOGGER.debug("unable to acquire, permits: {}, name: {}", (Object)permits, (Object)this.getName());
            return false;
        }
        current = System.currentTimeMillis();
        final CompletableFuture<RedissonLockEntry> future = this.subscribe();
        RedissonLockEntry entry;
        try {
            entry = future.get(time, TimeUnit.MILLISECONDS);
        }
        catch (final ExecutionException e) {
            RedissonSemaphore.LOGGER.error(e.getMessage(), (Throwable)e);
            return false;
        }
        catch (final TimeoutException | CancellationException e2) {
            RedissonSemaphore.LOGGER.debug("unable to subscribe for permits acquisition, permits: {}, name: {}", (Object)permits, (Object)this.getName());
            return false;
        }
        try {
            time -= System.currentTimeMillis() - current;
            if (time <= 0L) {
                RedissonSemaphore.LOGGER.debug("unable to acquire, permits: {}, name: {}", (Object)permits, (Object)this.getName());
                return false;
            }
            do {
                current = System.currentTimeMillis();
                if (this.tryAcquire(permits)) {
                    RedissonSemaphore.LOGGER.debug("acquired, permits: {}, wait-time: {}, name: {}", new Object[] { permits, waitTime, this.getName() });
                    return true;
                }
                time -= System.currentTimeMillis() - current;
                if (time <= 0L) {
                    RedissonSemaphore.LOGGER.debug("unable to acquire, permits: {}, name: {}", (Object)permits, (Object)this.getName());
                    return false;
                }
                current = System.currentTimeMillis();
                RedissonSemaphore.LOGGER.debug("wait for acquisition, permits: {}, wait-time(ms): {}, name: {}", new Object[] { permits, time, this.getName() });
                entry.getLatch().tryAcquire(time, TimeUnit.MILLISECONDS);
                time -= System.currentTimeMillis() - current;
            } while (time > 0L);
            RedissonSemaphore.LOGGER.debug("unable to acquire, permits: {}, name: {}", (Object)permits, (Object)this.getName());
            return false;
        }
        finally {
            this.unsubscribe(entry);
        }
    }
    
    @Override
    public RFuture<Boolean> tryAcquireAsync(final Duration waitTime) {
        return this.tryAcquireAsync(1, waitTime);
    }
    
    @Override
    public RFuture<Boolean> tryAcquireAsync(final int permits, final Duration waitTime) {
        final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
        final AtomicLong time = new AtomicLong(waitTime.toMillis());
        final long curr = System.currentTimeMillis();
        final RFuture<Boolean> tryAcquireFuture = this.tryAcquireAsync(permits);
        tryAcquireFuture.whenComplete((res, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
                return;
            }
            else if (res) {
                if (!result.complete(true)) {
                    this.releaseAsync(permits);
                }
                return;
            }
            else {
                final long elap = System.currentTimeMillis() - curr;
                time.addAndGet(-elap);
                if (time.get() <= 0L) {
                    result.complete(false);
                    return;
                }
                else {
                    final long current = System.currentTimeMillis();
                    final CompletableFuture<RedissonLockEntry> subscribeFuture = this.subscribe();
                    this.semaphorePubSub.timeout();
                    subscribeFuture.whenComplete((r, ex) -> {
                        if (ex != null) {
                            result.completeExceptionally(ex);
                        }
                        else {
                            final long elapsed = System.currentTimeMillis() - current;
                            time.addAndGet(-elapsed);
                            if (time.get() < 0L) {
                                this.unsubscribe(r);
                                result.complete(false);
                            }
                            else {
                                this.tryAcquireAsync(time, permits, r, result);
                            }
                        }
                    });
                    return;
                }
            }
        });
        return new CompletableFutureWrapper<Boolean>(result);
    }
    
    @Override
    public boolean tryAcquire(final int permits, final long waitTime, final TimeUnit unit) throws InterruptedException {
        return this.tryAcquire(permits, Duration.ofMillis(unit.toMillis(waitTime)));
    }
    
    @Override
    public RFuture<Boolean> tryAcquireAsync(final int permits, final long waitTime, final TimeUnit unit) {
        return this.tryAcquireAsync(permits, Duration.ofMillis(unit.toMillis(waitTime)));
    }
    
    private CompletableFuture<RedissonLockEntry> subscribe() {
        return this.semaphorePubSub.subscribe();
    }
    
    private void unsubscribe(final RedissonLockEntry entry) {
        this.semaphorePubSub.unsubscribe();
    }
    
    @Override
    public boolean tryAcquire(final long time, final TimeUnit unit) throws InterruptedException {
        return this.tryAcquire(1, time, unit);
    }
    
    @Override
    public void release() {
        this.release(1);
    }
    
    @Override
    public void release(final int permits) {
        this.get(this.releaseAsync(permits));
    }
    
    @Override
    public RFuture<Void> releaseAsync() {
        return this.releaseAsync(1);
    }
    
    @Override
    public RFuture<Void> releaseAsync(final int permits) {
        if (permits < 0) {
            throw new IllegalArgumentException("Permits amount can't be negative");
        }
        if (permits == 0) {
            return new CompletableFutureWrapper<Void>((Void)null);
        }
        final RFuture<Void> future = this.commandExecutor.syncedEvalNoRetry(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_VOID, "local value = redis.call('incrby', KEYS[1], ARGV[1]); redis.call(ARGV[2], KEYS[2], value); ", Arrays.asList(this.getRawName(), this.getChannelName()), permits, this.getSubscribeService().getPublishCommand());
        if (RedissonSemaphore.LOGGER.isDebugEnabled()) {
            future.thenAccept(o -> RedissonSemaphore.LOGGER.debug("released, permits: {}, name: {}", (Object)permits, (Object)this.getName()));
        }
        return future;
    }
    
    @Override
    public int drainPermits() {
        return this.get(this.drainPermitsAsync());
    }
    
    @Override
    public RFuture<Integer> drainPermitsAsync() {
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_INTEGER, "local value = redis.call('get', KEYS[1]); if (value == false) then return 0; end; redis.call('set', KEYS[1], 0); return value;", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    public int availablePermits() {
        return this.get(this.availablePermitsAsync());
    }
    
    @Override
    public RFuture<Integer> availablePermitsAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GET_INTEGER, this.getRawName());
    }
    
    @Override
    public boolean trySetPermits(final int permits) {
        return this.get(this.trySetPermitsAsync(permits));
    }
    
    @Override
    public RFuture<Boolean> trySetPermitsAsync(final int permits) {
        final RFuture<Boolean> future = this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('get', KEYS[1]); if (value == false) then redis.call('set', KEYS[1], ARGV[1]); redis.call(ARGV[2], KEYS[2], ARGV[1]); return 1;end;return 0;", Arrays.asList(this.getRawName(), this.getChannelName()), permits, this.getSubscribeService().getPublishCommand());
        if (RedissonSemaphore.LOGGER.isDebugEnabled()) {
            future.thenAccept(r -> {
                if (r) {
                    RedissonSemaphore.LOGGER.debug("permits set, permits: {}, name: {}", (Object)permits, (Object)this.getName());
                }
                else {
                    RedissonSemaphore.LOGGER.debug("unable to set permits, permits: {}, name: {}", (Object)permits, (Object)this.getName());
                }
                return;
            });
        }
        return future;
    }
    
    @Override
    public boolean trySetPermits(final int permits, final Duration timeToLive) {
        return this.get(this.trySetPermitsAsync(permits, timeToLive));
    }
    
    @Override
    public RFuture<Boolean> trySetPermitsAsync(final int permits, final Duration timeToLive) {
        final RFuture<Boolean> future = this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('get', KEYS[1]); if (value == false) then redis.call('set', KEYS[1], ARGV[1], 'px', ARGV[3]); redis.call(ARGV[2], KEYS[2], ARGV[1]); return 1;end;return 0;", Arrays.asList(this.getRawName(), this.getChannelName()), permits, this.getSubscribeService().getPublishCommand(), timeToLive.toMillis());
        if (RedissonSemaphore.LOGGER.isDebugEnabled()) {
            future.thenAccept(r -> {
                if (r) {
                    RedissonSemaphore.LOGGER.debug("permits set, permits: {}, name: {}", (Object)permits, (Object)this.getName());
                }
                else {
                    RedissonSemaphore.LOGGER.debug("unable to set permits, permits: {}, name: {}", (Object)permits, (Object)this.getName());
                }
                return;
            });
        }
        return future;
    }
    
    @Override
    public void addPermits(final int permits) {
        this.get(this.addPermitsAsync(permits));
    }
    
    @Override
    public RFuture<Void> addPermitsAsync(final int permits) {
        return this.commandExecutor.syncedEvalWithRetry(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_VOID, "local value = redis.call('get', KEYS[1]); if (value == false) then value = 0;end;redis.call('set', KEYS[1], value + ARGV[1]); redis.call(ARGV[2], KEYS[2], value + ARGV[1]); ", Arrays.asList(this.getRawName(), this.getChannelName()), permits, this.getSubscribeService().getPublishCommand());
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)RedissonSemaphore.class);
    }
}
