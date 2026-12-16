// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

import com.fastasyncworldedit.core.Fawe;
import java.util.concurrent.Callable;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;
import java.io.Closeable;

public class AsyncNotifyQueue implements Closeable
{
    private final Lock lock;
    private final Thread.UncaughtExceptionHandler handler;
    private boolean closed;
    
    public AsyncNotifyQueue(final Thread.UncaughtExceptionHandler handler) {
        this.lock = new ReentrantLock(true);
        this.handler = handler;
    }
    
    public Thread.UncaughtExceptionHandler getHandler() {
        return this.handler;
    }
    
    public <T> Future<T> run(final Runnable task) {
        return this.call(() -> {
            task.run();
            return null;
        });
    }
    
    public <T> Future<T> supply(final Supplier<T> task) {
        Objects.requireNonNull(task);
        return this.call(task::get);
    }
    
    public <T> Future<T> call(final Callable<T> task) {
        final Future[] self = { null };
        final Callable<T> wrapped = (Callable<T>)(() -> {
            if (!this.closed) {
                this.lock.lock();
                try {
                    if (!this.closed) {
                        try {
                            return task.call();
                        }
                        catch (final Throwable e) {
                            this.handler.uncaughtException(Thread.currentThread(), e);
                            if (self[0] != null) {
                                self[0].cancel(true);
                            }
                        }
                    }
                }
                finally {
                    this.lock.unlock();
                }
            }
            if (self[0] != null) {
                self[0].cancel(true);
            }
            return null;
        });
        return self[0] = Fawe.instance().getQueueHandler().async(wrapped);
    }
    
    @Override
    public void close() {
        this.closed = true;
    }
    
    public boolean isClosed() {
        return this.closed;
    }
}
