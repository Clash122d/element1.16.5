// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Semaphore;

public class RedissonLockEntry implements PubSubEntry<RedissonLockEntry>
{
    private volatile int counter;
    private final Semaphore latch;
    private final CompletableFuture<RedissonLockEntry> promise;
    private final ConcurrentLinkedQueue<Runnable> listeners;
    
    public RedissonLockEntry(final CompletableFuture<RedissonLockEntry> promise) {
        this.listeners = new ConcurrentLinkedQueue<Runnable>();
        this.latch = new Semaphore(0);
        this.promise = promise;
    }
    
    public int acquired() {
        return this.counter;
    }
    
    @Override
    public void acquire() {
        ++this.counter;
    }
    
    @Override
    public int release() {
        return --this.counter;
    }
    
    @Override
    public CompletableFuture<RedissonLockEntry> getPromise() {
        return this.promise;
    }
    
    public void addListener(final Runnable listener) {
        this.listeners.add(listener);
        if (this.latch.tryAcquire()) {
            this.tryRunListener();
        }
    }
    
    public void tryRunListener() {
        final Runnable runnableToExecute = this.listeners.poll();
        if (runnableToExecute != null) {
            runnableToExecute.run();
        }
    }
    
    public void tryRunAllListeners() {
        while (true) {
            final Runnable runnableToExecute = this.listeners.poll();
            if (runnableToExecute == null) {
                break;
            }
            runnableToExecute.run();
        }
    }
    
    public boolean removeListener(final Runnable listener) {
        return this.listeners.remove(listener);
    }
    
    public Semaphore getLatch() {
        return this.latch;
    }
    
    @Override
    public String toString() {
        return "RedissonLockEntry{counter=" + this.counter + '}';
    }
}
