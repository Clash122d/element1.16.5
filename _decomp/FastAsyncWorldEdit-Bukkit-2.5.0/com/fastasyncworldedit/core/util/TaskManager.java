// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;
import java.util.concurrent.atomic.AtomicBoolean;
import com.fastasyncworldedit.core.util.task.RunnableVal;
import com.fastasyncworldedit.core.queue.implementation.QueueHandler;
import com.fastasyncworldedit.core.configuration.Settings;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.Collection;
import javax.annotation.Nonnull;
import com.fastasyncworldedit.core.Fawe;
import java.util.concurrent.ForkJoinPool;
import org.apache.logging.log4j.Logger;

public abstract class TaskManager
{
    private static final Logger LOGGER;
    @Deprecated(forRemoval = true, since = "2.0.0")
    public static TaskManager IMP;
    static TaskManager INSTANCE;
    private final ForkJoinPool pool;
    
    protected TaskManager() {
        this.pool = new ForkJoinPool();
        TaskManager.INSTANCE = this;
    }
    
    public static TaskManager taskManager() {
        if (TaskManager.INSTANCE == null) {
            TaskManager.INSTANCE = Fawe.platform().getTaskManager();
        }
        return TaskManager.INSTANCE;
    }
    
    public abstract int repeat(@Nonnull final Runnable runnable, final int interval);
    
    public abstract int repeatAsync(@Nonnull final Runnable runnable, final int interval);
    
    public abstract void async(@Nonnull final Runnable runnable);
    
    public abstract void task(@Nonnull final Runnable runnable);
    
    public ForkJoinPool getPublicForkJoinPool() {
        return this.pool;
    }
    
    public void parallel(final Collection<Runnable> runables) {
        for (final Runnable run : runables) {
            this.pool.submit(run);
        }
        this.pool.awaitQuiescence(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
    }
    
    @Deprecated
    public void parallel(final Collection<Runnable> runnables, @Nullable Integer numThreads) {
        if (runnables == null) {
            return;
        }
        if (numThreads == null) {
            numThreads = Settings.settings().QUEUE.PARALLEL_THREADS;
        }
        if (numThreads <= 1) {
            for (final Runnable run : runnables) {
                if (run != null) {
                    run.run();
                }
            }
            return;
        }
        final int numRuns = runnables.size();
        final int amountPerThread = 1 + numRuns / numThreads;
        final Runnable[][] split = new Runnable[(int)numThreads][amountPerThread];
        final Thread[] threads = new Thread[(int)numThreads];
        int i = 0;
        int j = 0;
        for (final Runnable run2 : runnables) {
            split[i][j] = run2;
            if (++i >= numThreads) {
                i = 0;
                ++j;
            }
        }
        for (i = 0; i < threads.length; ++i) {
            final Runnable[] toRun = split[i];
            final Thread[] array = threads;
            final int n = i;
            final Thread thread3 = new Thread(() -> {
                int l = 0;
                for (int length2 = toRun.length; l < length2; ++l) {
                    final Runnable run3 = toRun[l];
                    if (run3 != null) {
                        run3.run();
                    }
                }
                return;
            });
            array[n] = thread3;
            final Thread thread = thread3;
            thread.start();
        }
        for (final Thread thread2 : threads) {
            try {
                thread2.join();
            }
            catch (final InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void runUnsafe(final Runnable run) {
        final QueueHandler queue = Fawe.instance().getQueueHandler();
        queue.startSet(true);
        try {
            run.run();
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        queue.endSet(true);
    }
    
    public void taskNow(@Nonnull final Runnable runnable, final boolean async) {
        if (async) {
            this.async(runnable);
        }
        else {
            runnable.run();
        }
    }
    
    public void taskNowMain(@Nonnull final Runnable runnable) {
        if (Fawe.isMainThread()) {
            runnable.run();
        }
        else {
            this.task(runnable);
        }
    }
    
    public void taskNowAsync(@Nonnull final Runnable runnable) {
        this.taskNow(runnable, Fawe.isMainThread());
    }
    
    public void taskSoonMain(@Nonnull final Runnable runnable, final boolean async) {
        if (async) {
            this.async(runnable);
        }
        else {
            this.task(runnable);
        }
    }
    
    public abstract void later(@Nonnull final Runnable runnable, final int delay);
    
    public abstract void laterAsync(@Nonnull final Runnable runnable, final int delay);
    
    public abstract void cancel(final int task);
    
    public <T> void objectTask(final Collection<T> objects, final RunnableVal<T> task, final Runnable whenDone) {
        final Iterator<T> iterator = objects.iterator();
        this.task(new Runnable() {
            @Override
            public void run() {
                final long start = System.currentTimeMillis();
                boolean hasNext;
                while ((hasNext = iterator.hasNext()) && System.currentTimeMillis() - start < 5L) {
                    task.value = (T)iterator.next();
                    task.run();
                }
                if (!hasNext) {
                    TaskManager.this.later(whenDone, 1);
                }
                else {
                    TaskManager.this.later(this, 1);
                }
            }
        });
    }
    
    public void wait(final AtomicBoolean running, final int timeout) {
        try {
            final long start = System.currentTimeMillis();
            synchronized (running) {
                while (running.get()) {
                    running.wait(timeout);
                    if (running.get() && System.currentTimeMillis() - start > Settings.settings().QUEUE.DISCARD_AFTER_MS) {
                        new RuntimeException("FAWE is taking a long time to execute a task (might just be a symptom): ").printStackTrace();
                        TaskManager.LOGGER.info("For full debug information use: /fawe threads");
                    }
                }
            }
        }
        catch (final InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public void notify(final AtomicBoolean running) {
        running.set(false);
        synchronized (running) {
            running.notifyAll();
        }
    }
    
    public void taskWhenFree(@Nonnull final Runnable run) {
        if (Fawe.isMainThread()) {
            run.run();
        }
        else {
            Fawe.instance().getQueueHandler().sync(run);
        }
    }
    
    public <T> T syncWhenFree(@Nonnull final RunnableVal<T> function) {
        if (Fawe.isMainThread()) {
            function.run();
            return function.value;
        }
        try {
            return Fawe.instance().getQueueHandler().sync((Supplier<T>)function).get();
        }
        catch (final InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
    
    public <T> T syncWhenFree(@Nonnull final Supplier<T> supplier) {
        if (Fawe.isMainThread()) {
            return supplier.get();
        }
        try {
            return Fawe.instance().getQueueHandler().sync(supplier).get();
        }
        catch (final InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
    
    public <T> T sync(@Nonnull final RunnableVal<T> function) {
        return this.sync((Supplier<T>)function);
    }
    
    public <T> T sync(final Supplier<T> function) {
        if (Fawe.isMainThread()) {
            return function.get();
        }
        try {
            return Fawe.instance().getQueueHandler().sync(function).get();
        }
        catch (final InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
