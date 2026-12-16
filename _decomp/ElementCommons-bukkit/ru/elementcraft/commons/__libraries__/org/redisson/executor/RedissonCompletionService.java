// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.BlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScheduledExecutorService;
import java.util.concurrent.CompletionService;

public class RedissonCompletionService<V> implements CompletionService<V>
{
    protected final RScheduledExecutorService executorService;
    protected final BlockingQueue<RFuture<V>> completionQueue;
    
    public RedissonCompletionService(final RScheduledExecutorService executorService) {
        this(executorService, null);
    }
    
    public RedissonCompletionService(final RScheduledExecutorService executorService, BlockingQueue<RFuture<V>> completionQueue) {
        if (executorService == null) {
            throw new NullPointerException("executorService can't be null");
        }
        this.executorService = executorService;
        if (completionQueue == null) {
            completionQueue = new LinkedBlockingQueue<RFuture<V>>();
        }
        this.completionQueue = completionQueue;
    }
    
    @Override
    public Future<V> submit(final Callable<V> task) {
        if (task == null) {
            throw new NullPointerException("taks can't be null");
        }
        final RFuture<V> f = this.executorService.submit(task);
        f.whenComplete((res, e) -> this.completionQueue.add(f));
        return f;
    }
    
    @Override
    public Future<V> submit(final Runnable task, final V result) {
        if (task == null) {
            throw new NullPointerException("taks can't be null");
        }
        final RFuture<V> f = this.executorService.submit(task, result);
        f.whenComplete((res, e) -> this.completionQueue.add(f));
        return f;
    }
    
    @Override
    public Future<V> take() throws InterruptedException {
        return this.completionQueue.take();
    }
    
    @Override
    public Future<V> poll() {
        return this.completionQueue.poll();
    }
    
    @Override
    public Future<V> poll(final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.completionQueue.poll(timeout, unit);
    }
}
