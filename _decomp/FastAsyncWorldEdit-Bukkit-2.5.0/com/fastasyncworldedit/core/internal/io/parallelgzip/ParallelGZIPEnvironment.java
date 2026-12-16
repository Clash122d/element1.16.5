// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.io.parallelgzip;

import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ExecutorService;
import javax.annotation.Nonnull;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadPoolExecutor;
import javax.annotation.Nonnegative;

public class ParallelGZIPEnvironment
{
    @Nonnull
    public static ThreadPoolExecutor newThreadPoolExecutor(@Nonnegative final int nthreads) {
        final ThreadPoolExecutor executor = new ThreadPoolExecutor(nthreads, nthreads, 1L, TimeUnit.SECONDS, new ArrayBlockingQueue<Runnable>(nthreads * 20), ThreadFactoryHolder.THREAD_FACTORY, new ThreadPoolExecutor.CallerRunsPolicy());
        executor.allowCoreThreadTimeOut(true);
        return executor;
    }
    
    @Nonnull
    public static ExecutorService getSharedThreadPool() {
        return ThreadPoolHolder.EXECUTOR;
    }
    
    private static class ThreadFactoryHolder
    {
        private static final ThreadFactory THREAD_FACTORY;
        
        static {
            THREAD_FACTORY = new ThreadFactory() {
                private final ThreadFactory defaultThreadFactory = Executors.defaultThreadFactory();
                private final AtomicLong counter = new AtomicLong(0L);
                
                @Override
                public Thread newThread(@Nonnull final Runnable r) {
                    final Thread thread = this.defaultThreadFactory.newThread(r);
                    thread.setName("parallelgzip-" + this.counter.getAndIncrement());
                    thread.setDaemon(true);
                    return thread;
                }
            };
        }
    }
    
    private static class ThreadPoolHolder
    {
        private static final ExecutorService EXECUTOR;
        
        static {
            EXECUTOR = ParallelGZIPEnvironment.newThreadPoolExecutor(Runtime.getRuntime().availableProcessors());
        }
    }
}
