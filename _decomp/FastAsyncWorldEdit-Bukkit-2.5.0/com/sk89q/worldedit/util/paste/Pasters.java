// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.paste;

import java.util.concurrent.ExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import com.google.common.util.concurrent.ListeningExecutorService;

final class Pasters
{
    private static final ListeningExecutorService executor;
    
    private Pasters() {
    }
    
    static ListeningExecutorService getExecutor() {
        return Pasters.executor;
    }
    
    static {
        executor = MoreExecutors.listeningDecorator((ExecutorService)new ThreadPoolExecutor(0, Integer.MAX_VALUE, 2L, TimeUnit.SECONDS, new SynchronousQueue<Runnable>()));
    }
}
