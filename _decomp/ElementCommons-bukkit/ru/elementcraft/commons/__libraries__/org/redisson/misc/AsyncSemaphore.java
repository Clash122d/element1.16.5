// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ExecutorService;

public final class AsyncSemaphore
{
    private final ExecutorService executorService;
    private final AtomicInteger tasksLatch;
    private final AtomicInteger stackSize;
    private final AtomicInteger counter;
    private final FastRemovalQueue<CompletableFuture<Void>> listeners;
    
    public AsyncSemaphore(final int permits) {
        this(permits, null);
    }
    
    public AsyncSemaphore(final int permits, final ExecutorService executorService) {
        this.tasksLatch = new AtomicInteger(1);
        this.stackSize = new AtomicInteger();
        this.listeners = new FastRemovalQueue<CompletableFuture<Void>>();
        this.counter = new AtomicInteger(permits);
        this.executorService = executorService;
    }
    
    public int queueSize() {
        return this.listeners.size();
    }
    
    public void removeListeners() {
        this.listeners.clear();
    }
    
    public CompletableFuture<Void> acquire() {
        final CompletableFuture<Void> future = new CompletableFuture<Void>();
        this.listeners.add(future);
        future.whenComplete((r, e) -> {
            if (e != null) {
                this.listeners.remove(future);
            }
            return;
        });
        this.tryForkAndRun();
        return future;
    }
    
    private void tryForkAndRun() {
        if (this.executorService != null) {
            final int val = this.tasksLatch.get();
            if (this.stackSize.get() > 25 * val && this.tasksLatch.compareAndSet(val, val + 1)) {
                this.executorService.submit(() -> {
                    this.tasksLatch.decrementAndGet();
                    this.tryRun();
                });
                return;
            }
        }
        this.tryRun();
    }
    
    private void tryRun() {
        do {
            if (this.counter.decrementAndGet() >= 0) {
                final CompletableFuture<Void> future = this.listeners.poll();
                if (future == null) {
                    this.counter.incrementAndGet();
                    return;
                }
                boolean complete;
                if (this.executorService != null) {
                    this.stackSize.incrementAndGet();
                    complete = future.complete(null);
                    this.stackSize.decrementAndGet();
                }
                else {
                    complete = future.complete(null);
                }
                if (complete) {
                    return;
                }
                continue;
            }
        } while (this.counter.incrementAndGet() > 0);
    }
    
    public int getCounter() {
        return this.counter.get();
    }
    
    public void release() {
        this.counter.incrementAndGet();
        this.tryForkAndRun();
    }
    
    @Override
    public String toString() {
        return "value:" + this.counter + ":queue:" + this.queueSize();
    }
}
