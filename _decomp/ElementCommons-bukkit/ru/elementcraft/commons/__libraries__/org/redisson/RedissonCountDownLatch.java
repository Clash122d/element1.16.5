// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import io.netty.util.TimerTask;
import java.util.concurrent.CompletionStage;
import io.netty.util.Timeout;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.CountDownLatchPubSub;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RCountDownLatch;

public class RedissonCountDownLatch extends RedissonObject implements RCountDownLatch
{
    private static final Logger LOGGER;
    private final CountDownLatchPubSub pubSub;
    private final String id;
    
    protected RedissonCountDownLatch(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
        this.id = commandExecutor.getServiceManager().getId();
        this.pubSub = commandExecutor.getConnectionManager().getSubscribeService().getCountDownLatchPubSub();
    }
    
    @Override
    public void await() throws InterruptedException {
        if (this.getCount() == 0L) {
            return;
        }
        final CompletableFuture<RedissonCountDownLatchEntry> future = this.subscribe();
        final RedissonCountDownLatchEntry entry = this.commandExecutor.getInterrupted(future);
        try {
            while (this.getCount() > 0L) {
                entry.getLatch().await();
            }
        }
        finally {
            this.unsubscribe(entry);
        }
    }
    
    private CompletableFuture<Void> await(final RedissonCountDownLatchEntry entry) {
        final CompletableFuture<Long> countFuture = this.getCountAsync().toCompletableFuture();
        return countFuture.whenComplete((r, e) -> {
            if (e != null) {
                this.unsubscribe(entry);
            }
        }).thenCompose(r -> {
            if (r == 0L) {
                this.unsubscribe(entry);
                return CompletableFuture.completedFuture((Object)null);
            }
            else {
                final CompletableFuture<Void> future = new CompletableFuture<Void>();
                entry.addListener(() -> this.await(entry).whenComplete((res, e) -> {
                    if (e != null) {
                        future.completeExceptionally(e);
                    }
                    else {
                        future.complete(res);
                    }
                }));
                return (CompletableFuture<Object>)future;
            }
        });
    }
    
    @Override
    public RFuture<Void> awaitAsync() {
        final CompletableFuture<Long> countFuture = this.getCountAsync().toCompletableFuture();
        final CompletableFuture<Void> f = countFuture.thenCompose(r -> this.subscribe()).thenCompose(res -> this.await(res));
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public boolean await(final long time, final TimeUnit unit) throws InterruptedException {
        long remainTime = unit.toMillis(time);
        long current = System.currentTimeMillis();
        if (this.getCount() == 0L) {
            return true;
        }
        final CompletableFuture<RedissonCountDownLatchEntry> promise = this.subscribe();
        try {
            promise.toCompletableFuture().get(time, unit);
        }
        catch (final ExecutionException e) {
            RedissonCountDownLatch.LOGGER.error(e.getMessage(), (Throwable)e);
            return false;
        }
        catch (final TimeoutException | CancellationException e2) {
            return false;
        }
        try {
            remainTime -= System.currentTimeMillis() - current;
            if (remainTime <= 0L) {
                return false;
            }
            while (this.getCount() > 0L) {
                if (remainTime <= 0L) {
                    return false;
                }
                current = System.currentTimeMillis();
                promise.join().getLatch().await(remainTime, TimeUnit.MILLISECONDS);
                remainTime -= System.currentTimeMillis() - current;
            }
            return true;
        }
        finally {
            this.unsubscribe(promise.join());
        }
    }
    
    @Override
    public RFuture<Boolean> awaitAsync(final long waitTime, final TimeUnit unit) {
        final AtomicLong time = new AtomicLong(unit.toMillis(waitTime));
        final long currentTime = System.currentTimeMillis();
        final CompletableFuture<Long> countFuture = this.getCountAsync().toCompletableFuture();
        final CompletableFuture<Boolean> f = countFuture.thenCompose(r -> {
            final long el = System.currentTimeMillis() - currentTime;
            time.addAndGet(-el);
            if (time.get() <= 0L) {
                return CompletableFuture.completedFuture(false);
            }
            else {
                final long current = System.currentTimeMillis();
                final CompletableFuture<RedissonCountDownLatchEntry> subscribeFuture = this.subscribe();
                this.pubSub.timeout();
                return subscribeFuture.thenCompose(entry -> {
                    final long elapsed = System.currentTimeMillis() - current;
                    time.addAndGet(-elapsed);
                    return this.await(time, entry);
                });
            }
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    private CompletableFuture<Boolean> await(final AtomicLong time, final RedissonCountDownLatchEntry entry) {
        if (time.get() <= 0L) {
            this.unsubscribe(entry);
            return CompletableFuture.completedFuture(false);
        }
        final long curr = System.currentTimeMillis();
        final CompletableFuture<Long> countFuture = this.getCountAsync().toCompletableFuture();
        return countFuture.whenComplete((r, e) -> {
            if (e != null) {
                this.unsubscribe(entry);
            }
        }).thenCompose(r -> {
            if (r == 0L) {
                this.unsubscribe(entry);
                return CompletableFuture.completedFuture(true);
            }
            else {
                final long el = System.currentTimeMillis() - curr;
                time.addAndGet(-el);
                if (time.get() <= 0L) {
                    this.unsubscribe(entry);
                    return CompletableFuture.completedFuture(false);
                }
                else {
                    final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
                    final long current = System.currentTimeMillis();
                    final AtomicBoolean executed = new AtomicBoolean();
                    final AtomicReference<Timeout> futureRef = new AtomicReference<Timeout>();
                    final Runnable listener = () -> {
                        executed.set(true);
                        if (futureRef.get() != null) {
                            futureRef.get().cancel();
                        }
                        final long elapsed = System.currentTimeMillis() - current;
                        time.addAndGet(-elapsed);
                        this.commandExecutor.transfer(this.await(time, entry), future);
                        return;
                    };
                    entry.addListener(listener);
                    if (!executed.get()) {
                        final Timeout timeoutFuture = this.commandExecutor.getServiceManager().newTimeout((TimerTask)new TimerTask() {
                            final /* synthetic */ RedissonCountDownLatchEntry val$entry;
                            final /* synthetic */ Runnable val$listener;
                            final /* synthetic */ long val$current;
                            final /* synthetic */ AtomicLong val$time;
                            final /* synthetic */ CompletableFuture val$future;
                            
                            public void run(final Timeout timeout) throws Exception {
                                if (this.val$entry.removeListener(this.val$listener)) {
                                    final long elapsed = System.currentTimeMillis() - this.val$current;
                                    this.val$time.addAndGet(-elapsed);
                                    RedissonCountDownLatch.this.commandExecutor.transfer(RedissonCountDownLatch.this.await(this.val$time, this.val$entry), (CompletableFuture<Object>)this.val$future);
                                }
                            }
                        }, time.get(), TimeUnit.MILLISECONDS);
                        futureRef.set(timeoutFuture);
                    }
                    return future;
                }
            }
        });
    }
    
    private CompletableFuture<RedissonCountDownLatchEntry> subscribe() {
        return this.pubSub.subscribe();
    }
    
    private void unsubscribe(final RedissonCountDownLatchEntry entry) {
        this.pubSub.unsubscribe();
    }
    
    @Override
    public void countDown() {
        this.get(this.countDownAsync());
    }
    
    @Override
    public RFuture<Void> countDownAsync() {
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local v = redis.call('decr', KEYS[1]);if v <= 0 then redis.call('del', KEYS[1]) end;if v == 0 then redis.call(ARGV[2], KEYS[2], ARGV[1]) end;", Arrays.asList(this.getRawName(), this.getChannelName()), CountDownLatchPubSub.ZERO_COUNT_MESSAGE, this.getSubscribeService().getPublishCommand());
    }
    
    private String getEntryName() {
        return this.id + this.getRawName();
    }
    
    private String getChannelName() {
        return "redisson_countdownlatch__channel__{" + this.getRawName() + "}";
    }
    
    @Override
    public long getCount() {
        return this.get(this.getCountAsync());
    }
    
    @Override
    public RFuture<Long> getCountAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GET_LONG, this.getRawName());
    }
    
    @Override
    public boolean trySetCount(final long count) {
        return this.get(this.trySetCountAsync(count));
    }
    
    @Override
    public RFuture<Boolean> trySetCountAsync(final long count) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('exists', KEYS[1]) == 0 then redis.call('set', KEYS[1], ARGV[2]); redis.call(ARGV[3], KEYS[2], ARGV[1]); return 1 else return 0 end", Arrays.asList(this.getRawName(), this.getChannelName()), CountDownLatchPubSub.NEW_COUNT_MESSAGE, count, this.getSubscribeService().getPublishCommand());
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('del', KEYS[1]) == 1 then redis.call(ARGV[2], KEYS[2], ARGV[1]); return 1 else return 0 end", Arrays.asList(this.getRawName(), this.getChannelName()), CountDownLatchPubSub.NEW_COUNT_MESSAGE, this.getSubscribeService().getPublishCommand());
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)RedissonCountDownLatch.class);
    }
}
