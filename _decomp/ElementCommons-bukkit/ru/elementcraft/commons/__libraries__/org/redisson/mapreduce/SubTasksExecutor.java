// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.mapreduce;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorService;
import java.util.concurrent.CompletableFuture;
import java.util.List;

public class SubTasksExecutor
{
    private final List<CompletableFuture<?>> futures;
    private final RExecutorService executor;
    private final long startTime;
    private final long timeout;
    
    public SubTasksExecutor(final RExecutorService executor, final long startTime, final long timeout) {
        this.futures = new ArrayList<CompletableFuture<?>>();
        this.executor = executor;
        this.startTime = startTime;
        this.timeout = timeout;
    }
    
    public void submit(final Runnable runnable) {
        final RFuture<?> future = this.executor.submitAsync(runnable);
        this.futures.add(future.toCompletableFuture());
    }
    
    private void cancel(final List<CompletableFuture<?>> futures) {
        for (final CompletableFuture<?> future : futures) {
            future.cancel(true);
        }
    }
    
    private boolean isTimeoutExpired(final long timeSpent) {
        return timeSpent > this.timeout && this.timeout > 0L;
    }
    
    public boolean await() throws Exception {
        if (Thread.currentThread().isInterrupted()) {
            this.cancel(this.futures);
            return false;
        }
        final long timeSpent = System.currentTimeMillis() - this.startTime;
        if (this.isTimeoutExpired(timeSpent)) {
            this.cancel(this.futures);
            throw new MapReduceTimeoutException();
        }
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])this.futures.toArray(new CompletableFuture[0]));
        try {
            if (this.timeout > 0L) {
                try {
                    future.get(this.timeout - timeSpent, TimeUnit.MILLISECONDS);
                    return true;
                }
                catch (final ExecutionException ex) {
                    return true;
                }
                catch (final TimeoutException e) {
                    this.cancel(this.futures);
                    throw new MapReduceTimeoutException();
                }
            }
            if (this.timeout == 0L) {
                try {
                    future.get();
                }
                catch (final ExecutionException e2) {
                    throw (Exception)e2.getCause();
                }
            }
        }
        catch (final InterruptedException e3) {
            this.cancel(this.futures);
            return false;
        }
        return true;
    }
}
