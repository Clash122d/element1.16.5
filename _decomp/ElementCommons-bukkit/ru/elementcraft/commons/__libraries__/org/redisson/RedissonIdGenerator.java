// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import io.netty.util.Timeout;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.CompletableFuture;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RIdGenerator;

public final class RedissonIdGenerator extends RedissonExpirable implements RIdGenerator
{
    final Logger log;
    private String allocationSizeName;
    private final AtomicLong start;
    private final AtomicLong counter;
    private final Queue<CompletableFuture<Long>> queue;
    private final AtomicBoolean isWorkerActive;
    
    RedissonIdGenerator(final CommandAsyncExecutor connectionManager, final String name) {
        super(connectionManager, name);
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.start = new AtomicLong();
        this.counter = new AtomicLong();
        this.queue = new ConcurrentLinkedQueue<CompletableFuture<Long>>();
        this.isWorkerActive = new AtomicBoolean();
        this.allocationSizeName = this.getAllocationSizeName(this.getRawName());
    }
    
    private String getAllocationSizeName(final String name) {
        return RedissonObject.suffixName(name, "allocation");
    }
    
    @Override
    public boolean tryInit(final long value, final long allocationSize) {
        return this.get(this.tryInitAsync(value, allocationSize));
    }
    
    @Override
    public long nextId() {
        return this.get(this.nextIdAsync());
    }
    
    @Override
    public RFuture<Boolean> tryInitAsync(final long value, final long allocationSize) {
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "redis.call('setnx', KEYS[1], ARGV[1]); return redis.call('setnx', KEYS[2], ARGV[2]); ", Arrays.asList(this.getRawName(), this.allocationSizeName), value, allocationSize);
    }
    
    private void startIdRequestsHandle() {
        if (!this.isWorkerActive.compareAndSet(false, true)) {
            return;
        }
        this.handleIdRequests();
    }
    
    private void handleIdRequests() {
        if (this.getServiceManager().isShuttingDown()) {
            return;
        }
        if (this.queue.peek() == null) {
            this.isWorkerActive.set(false);
            if (!this.queue.isEmpty()) {
                this.startIdRequestsHandle();
            }
            return;
        }
        final long v = this.counter.decrementAndGet();
        if (v >= 0L) {
            final CompletableFuture<Long> pp = this.queue.poll();
            if (pp != null) {
                pp.complete(this.start.incrementAndGet());
                this.handleIdRequests();
            }
            else {
                this.counter.incrementAndGet();
                this.isWorkerActive.set(false);
                if (!this.queue.isEmpty()) {
                    this.startIdRequestsHandle();
                }
            }
        }
        else {
            final RFuture<List<Object>> future = this.commandExecutor.evalWriteAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LIST, "local allocationSize = redis.call('get', KEYS[2]); if allocationSize == false then allocationSize = 5000; redis.call('set', KEYS[2], allocationSize);end;local value = redis.call('get', KEYS[1]); if value == false then redis.call('incr', KEYS[1]);value = 1; end; redis.call('incrby', KEYS[1], allocationSize); return {value, allocationSize}; ", Arrays.asList(this.getRawName(), this.allocationSizeName), new Object[0]);
            future.whenComplete((res, ex) -> {
                if (ex != null) {
                    if (!this.getServiceManager().isShuttingDown(ex)) {
                        this.log.error(ex.getMessage(), ex);
                        this.commandExecutor.getServiceManager().newTimeout(task -> this.handleIdRequests(), 1L, TimeUnit.SECONDS);
                    }
                }
                else {
                    final long value = res.get(0);
                    final long allocationSize = res.get(1);
                    this.start.set(value);
                    this.counter.set(allocationSize);
                    final CompletableFuture<Long> pp2 = this.queue.poll();
                    if (pp2 != null) {
                        this.counter.decrementAndGet();
                        pp2.complete(this.start.get());
                    }
                    this.handleIdRequests();
                }
            });
        }
    }
    
    @Override
    public RFuture<Long> nextIdAsync() {
        final CompletableFuture<Long> promise = new CompletableFuture<Long>();
        this.queue.add(promise);
        this.startIdRequestsHandle();
        return new CompletableFutureWrapper<Long>(promise);
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        return this.deleteAsync(this.getRawName(), this.allocationSizeName);
    }
    
    @Override
    public RFuture<Long> sizeInMemoryAsync() {
        return super.sizeInMemoryAsync(Arrays.asList(this.getRawName(), this.allocationSizeName));
    }
    
    public RFuture<Boolean> copyAsync(final List<Object> keys, final int database, final boolean replace) {
        final String newName = keys.get(1);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.allocationSizeName, newName, this.getAllocationSizeName(newName));
        return super.copyAsync(kks, database, replace);
    }
    
    @Override
    public RFuture<Void> renameAsync(final String nn) {
        final String newName = this.mapName(nn);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.allocationSizeName, newName, this.getAllocationSizeName(newName));
        return this.renameAsync(this.commandExecutor, kks, () -> {
            this.setName(nn);
            this.allocationSizeName = this.getAllocationSizeName(newName);
        });
    }
    
    @Override
    public RFuture<Boolean> renamenxAsync(final String nn) {
        final String newName = this.mapName(nn);
        final List<Object> kks = Arrays.asList(this.getRawName(), this.allocationSizeName, newName, this.getAllocationSizeName(newName));
        return this.renamenxAsync(this.commandExecutor, kks, value -> {
            if (value) {
                this.setName(nn);
                this.allocationSizeName = this.getAllocationSizeName(newName);
            }
        });
    }
    
    public RFuture<Boolean> expireAsync(final long timeToLive, final TimeUnit timeUnit, final String param, final String... keys) {
        return super.expireAsync(timeToLive, timeUnit, param, this.getRawName(), this.allocationSizeName);
    }
    
    @Override
    protected RFuture<Boolean> expireAtAsync(final long timestamp, final String param, final String... keys) {
        return super.expireAtAsync(timestamp, param, this.getRawName(), this.allocationSizeName);
    }
    
    @Override
    public RFuture<Boolean> clearExpireAsync() {
        return this.clearExpireAsync(this.getRawName(), this.allocationSizeName);
    }
}
