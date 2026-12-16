// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.concurrent;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutorService;

public final class EvenMoreExecutors
{
    private EvenMoreExecutors() {
    }
    
    public static ExecutorService newBoundedCachedThreadPool(final int minThreads, final int maxThreads, final int queueSize) {
        return newBoundedCachedThreadPool(minThreads, maxThreads, queueSize, null);
    }
    
    public static ExecutorService newBoundedCachedThreadPool(final int minThreads, final int maxThreads, final int queueSize, final String threadFormat) {
        final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(minThreads, maxThreads, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque<Runnable>(queueSize));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        if (threadFormat != null) {
            threadPoolExecutor.setThreadFactory(new ThreadFactoryBuilder().setNameFormat(threadFormat).build());
        }
        return threadPoolExecutor;
    }
}
