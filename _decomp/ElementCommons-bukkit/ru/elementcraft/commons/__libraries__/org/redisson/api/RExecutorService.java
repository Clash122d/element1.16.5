// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.Future;
import java.util.Set;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

public interface RExecutorService extends ExecutorService, RExecutorServiceAsync
{
    public static final String MAPREDUCE_NAME = "redisson_mapreduce";
    
     <T> RExecutorFuture<T> submit(final Callable<T> p0);
    
     <T> RExecutorFuture<T> submit(final String p0, final Callable<T> p1);
    
     <T> RExecutorFuture<T> submit(final Callable<T> p0, final long p1, final TimeUnit p2);
    
     <T> RExecutorFuture<T> submit(final String p0, final Callable<T> p1, final Duration p2);
    
    RExecutorBatchFuture submit(final Callable<?>... p0);
    
     <T> RExecutorFuture<T> submit(final Runnable p0, final T p1);
    
    RExecutorFuture<?> submit(final Runnable p0);
    
    RExecutorFuture<?> submit(final String p0, final Runnable p1);
    
    RExecutorFuture<?> submit(final Runnable p0, final long p1, final TimeUnit p2);
    
    RExecutorFuture<?> submit(final String p0, final Runnable p1, final Duration p2);
    
    RExecutorBatchFuture submit(final Runnable... p0);
    
    String getName();
    
    boolean delete();
    
    @Deprecated
    void registerWorkers(final int p0);
    
    @Deprecated
    void registerWorkers(final int p0, final ExecutorService p1);
    
    void registerWorkers(final WorkerOptions p0);
    
    void deregisterWorkers();
    
    int getTaskCount();
    
    int countActiveWorkers();
    
    boolean hasTask(final String p0);
    
    Set<String> getTaskIds();
    
    Boolean cancelTask(final String p0);
    
    void execute(final Runnable... p0);
}
