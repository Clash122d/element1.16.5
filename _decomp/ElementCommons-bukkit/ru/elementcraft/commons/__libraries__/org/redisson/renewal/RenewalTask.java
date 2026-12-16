// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.renewal;

import io.netty.util.Timeout;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import java.util.concurrent.TimeUnit;
import java.util.Set;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import org.slf4j.Logger;
import io.netty.util.TimerTask;

abstract class RenewalTask implements TimerTask
{
    private final Logger log;
    final CommandAsyncExecutor executor;
    AtomicBoolean running;
    final Map<Integer, Set<String>> slot2names;
    final Map<String, LockEntry> name2entry;
    final long internalLockLeaseTime;
    final int chunkSize;
    
    boolean tryRun() {
        return this.running.compareAndSet(false, true);
    }
    
    void stop() {
        this.running.set(false);
    }
    
    public void schedule() {
        if (!this.running.get()) {
            return;
        }
        final long internalLockLeaseTime = this.executor.getServiceManager().getCfg().getLockWatchdogTimeout();
        this.executor.getServiceManager().newTimeout((TimerTask)this, internalLockLeaseTime / 3L, TimeUnit.MILLISECONDS);
    }
    
    RenewalTask(final long internalLockLeaseTime, final CommandAsyncExecutor executor, final int chunkSize) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.running = new AtomicBoolean();
        this.slot2names = new ConcurrentHashMap<Integer, Set<String>>();
        this.name2entry = new ConcurrentHashMap<String, LockEntry>();
        this.executor = executor;
        this.internalLockLeaseTime = internalLockLeaseTime;
        this.chunkSize = chunkSize;
    }
    
    final CompletionStage<Void> execute() {
        if (this.name2entry.isEmpty()) {
            return (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        }
        if (!this.executor.getServiceManager().getCfg().isClusterConfig()) {
            return this.renew(this.name2entry.keySet().iterator(), this.chunkSize);
        }
        return this.renewSlots(this.slot2names.values().iterator(), this.chunkSize);
    }
    
    private CompletionStage<Void> renewSlots(final Iterator<Set<String>> iter, final int chunkSize) {
        if (!iter.hasNext()) {
            return (CompletionStage<Void>)CompletableFuture.completedFuture((Object)null);
        }
        final CompletionStage<Void> c = this.renew(iter.next().iterator(), chunkSize);
        return c.thenCompose(r -> this.renewSlots(iter, chunkSize));
    }
    
    abstract CompletionStage<Void> renew(final Iterator<String> p0, final int p1);
    
    void cancelExpirationRenewal(final String name, final Long threadId) {
        final LockEntry task = this.name2entry.get(name);
        if (task == null) {
            return;
        }
        if (threadId != null) {
            task.removeThreadId(threadId);
        }
        if (threadId == null || task.hasNoThreads()) {
            this.name2entry.remove(name);
            if (this.executor.getServiceManager().getCfg().isClusterConfig()) {
                final int slot = this.executor.getConnectionManager().calcSlot(name);
                this.slot2names.computeIfPresent(slot, (k, v) -> {
                    v.remove(name);
                    if (v.isEmpty()) {
                        return null;
                    }
                    else {
                        return (Set<String>)(Set<String>)v;
                    }
                });
            }
            if (!this.name2entry.isEmpty()) {
                return;
            }
            this.stop();
            if (!this.name2entry.isEmpty() && this.tryRun()) {
                this.schedule();
            }
        }
    }
    
    final void add(final String rawName, final String lockName, final long threadId, final LockEntry entry) {
        this.addSlotName(rawName);
        final LockEntry oldEntry = this.name2entry.putIfAbsent(rawName, entry);
        if (oldEntry != null) {
            oldEntry.addThreadId(threadId, lockName);
        }
        else if (this.tryRun()) {
            this.schedule();
        }
    }
    
    void addSlotName(final String rawName) {
        if (!this.executor.getServiceManager().getCfg().isClusterConfig()) {
            return;
        }
        final int slot = this.executor.getConnectionManager().calcSlot(rawName);
        this.slot2names.compute(Integer.valueOf(slot), (k, v) -> {
            if (v == null) {
                v = Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());
            }
            v.add(rawName);
            return (Set<Object>)v;
        });
    }
    
    public void run(final Timeout timeout) {
        if (this.executor.getServiceManager().isShuttingDown()) {
            return;
        }
        final CompletionStage<Void> future = this.execute();
        future.whenComplete((result, e) -> {
            if (e != null) {
                this.log.error("Can't update locks {} expiration", (Object)this.name2entry.keySet(), (Object)e);
                this.schedule();
            }
            else {
                this.schedule();
            }
        });
    }
}
