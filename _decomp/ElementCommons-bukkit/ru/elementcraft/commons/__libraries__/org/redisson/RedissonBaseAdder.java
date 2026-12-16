// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import java.util.Iterator;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.AdderEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import org.slf4j.Logger;

public abstract class RedissonBaseAdder<T extends Number> extends RedissonExpirable
{
    private static final Logger log;
    private static final String CLEAR_MSG = "0";
    private static final String SUM_MSG = "1";
    private final RedissonClient redisson;
    private final RTopic topic;
    private final int listenerId;
    
    public RedissonBaseAdder(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name);
        if (this.getSubscribeService().isShardingSupported()) {
            this.topic = RedissonShardedTopic.createRaw(StringCodec.INSTANCE, commandExecutor, RedissonObject.suffixName(this.getRawName(), "adder-topic"));
        }
        else {
            this.topic = RedissonTopic.createRaw(StringCodec.INSTANCE, commandExecutor, RedissonObject.suffixName(this.getRawName(), "adder-topic"));
        }
        this.redisson = redisson;
        final AdderEntry entry = this.getServiceManager().getAddersUsage().computeIfAbsent(name, r -> new AdderEntry());
        entry.getUsage().incrementAndGet();
        this.listenerId = this.topic.addListener(String.class, (channel, msg) -> {
            final String[] parts = msg.split(":");
            final String id = parts[1];
            entry.getIds().add(id);
            if (parts[0].equals("1")) {
                final RFuture<T> addAndGetFuture = this.addAndGetAsync(id);
                addAndGetFuture.whenComplete((res, e) -> {
                    if (e != null) {
                        RedissonBaseAdder.log.error("Can't increase sum", e);
                        return;
                    }
                    else {
                        this.release(id, entry);
                        return;
                    }
                });
            }
            if (parts[0].equals("0")) {
                this.doReset();
                this.release(id, entry);
            }
        });
    }
    
    private void release(final String id, final AdderEntry entry) {
        final AtomicInteger counter = this.getServiceManager().getAddersCounter().computeIfAbsent(id, r -> new AtomicInteger());
        if (counter.incrementAndGet() == entry.getUsage().get() || entry.getUsage().get() == 0) {
            this.getServiceManager().getAddersCounter().remove(id);
            entry.getIds().remove(id);
            final RSemaphore semaphore = this.getSemaphore(id);
            semaphore.releaseAsync().whenComplete((r, ex) -> {
                if (ex != null) {
                    RedissonBaseAdder.log.error("Can't release semaphore", ex);
                }
            });
        }
    }
    
    protected abstract void doReset();
    
    public void reset() {
        this.get(this.resetAsync());
    }
    
    public void reset(final long timeout, final TimeUnit timeUnit) {
        this.get(this.resetAsync(timeout, timeUnit));
    }
    
    public RFuture<T> sumAsync() {
        final String id = this.getServiceManager().generateId();
        final RSemaphore semaphore = this.getSemaphore(id);
        final RFuture<Long> future = this.topic.publishAsync("1:" + id);
        final CompletionStage<T> f = future.thenCompose(r -> semaphore.acquireAsync(r.intValue())).thenCompose(r -> this.getAndDeleteAsync(id)).thenCompose(r -> semaphore.deleteAsync().thenApply(res -> r));
        return new CompletableFutureWrapper<T>(f);
    }
    
    private RSemaphore getSemaphore(final String id) {
        return this.redisson.getSemaphore(RedissonObject.suffixName(this.getRawName(), id + ":semaphore"));
    }
    
    protected String getCounterName(final String id) {
        return RedissonObject.suffixName(this.getRawName(), id + ":counter");
    }
    
    public RFuture<T> sumAsync(final long timeout, final TimeUnit timeUnit) {
        final String id = this.getServiceManager().generateId();
        final RSemaphore semaphore = this.getSemaphore(id);
        final RFuture<Long> future = this.topic.publishAsync("1:" + id);
        final CompletionStage<T> f = future.thenCompose(r -> this.tryAcquire(semaphore, timeout, timeUnit, r.intValue())).thenCompose(r -> this.getAndDeleteAsync(id)).thenCompose(r -> semaphore.deleteAsync().thenApply(res -> r));
        return new CompletableFutureWrapper<T>(f);
    }
    
    protected CompletionStage<Void> tryAcquire(final RSemaphore semaphore, final long timeout, final TimeUnit timeUnit, final int value) {
        return semaphore.tryAcquireAsync(value, timeout, timeUnit).handle((res, e) -> {
            if (e != null) {
                throw new CompletionException(e);
            }
            else if (res) {
                return null;
            }
            else {
                new CompletionException(new TimeoutException());
                throw;
            }
        });
    }
    
    public RFuture<Void> resetAsync() {
        final String id = this.getServiceManager().generateId();
        final RSemaphore semaphore = this.getSemaphore(id);
        final RFuture<Long> future = this.topic.publishAsync("0:" + id);
        final CompletionStage<Void> f = future.thenCompose(r -> semaphore.acquireAsync(r.intValue())).thenCompose(r -> semaphore.deleteAsync().thenApply(res -> null));
        return new CompletableFutureWrapper<Void>(f);
    }
    
    public RFuture<Void> resetAsync(final long timeout, final TimeUnit timeUnit) {
        final String id = this.getServiceManager().generateId();
        final RSemaphore semaphore = this.getSemaphore(id);
        final RFuture<Long> future = this.topic.publishAsync("0:" + id);
        final CompletionStage<Void> f = future.thenCompose(r -> this.tryAcquire(semaphore, timeout, timeUnit, r.intValue())).thenCompose(r -> semaphore.deleteAsync().thenApply(res -> null));
        return new CompletableFutureWrapper<Void>(f);
    }
    
    public void destroy() {
        this.topic.removeListener(this.listenerId);
        final AdderEntry entry = this.getServiceManager().getAddersUsage().get(this.name);
        if (entry != null && entry.getUsage().decrementAndGet() == 0) {
            for (final String id : entry.getIds()) {
                this.release(id, entry);
            }
            this.getServiceManager().getAddersUsage().remove(this.name, entry);
        }
    }
    
    protected abstract RFuture<T> addAndGetAsync(final String p0);
    
    protected abstract RFuture<T> getAndDeleteAsync(final String p0);
    
    static {
        log = LoggerFactory.getLogger((Class)RedissonBaseAdder.class);
    }
}
