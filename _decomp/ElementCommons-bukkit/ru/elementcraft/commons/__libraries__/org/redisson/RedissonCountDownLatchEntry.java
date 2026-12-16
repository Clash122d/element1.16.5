// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.ReclosableLatch;

public class RedissonCountDownLatchEntry implements PubSubEntry<RedissonCountDownLatchEntry>
{
    private int counter;
    private final ReclosableLatch latch;
    private final CompletableFuture<RedissonCountDownLatchEntry> promise;
    private final ConcurrentLinkedQueue<Runnable> listeners;
    
    public RedissonCountDownLatchEntry(final CompletableFuture<RedissonCountDownLatchEntry> promise) {
        this.listeners = new ConcurrentLinkedQueue<Runnable>();
        this.latch = new ReclosableLatch();
        this.promise = promise;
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
    public CompletableFuture<RedissonCountDownLatchEntry> getPromise() {
        return this.promise;
    }
    
    public void addListener(final Runnable listener) {
        this.listeners.add(listener);
    }
    
    public boolean removeListener(final Runnable listener) {
        return this.listeners.remove(listener);
    }
    
    public ConcurrentLinkedQueue<Runnable> getListeners() {
        return this.listeners;
    }
    
    public ReclosableLatch getLatch() {
        return this.latch;
    }
}
