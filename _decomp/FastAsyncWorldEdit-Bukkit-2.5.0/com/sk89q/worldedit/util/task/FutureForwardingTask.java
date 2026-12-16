// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.task;

import com.sk89q.worldedit.util.task.progress.Progress;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

public class FutureForwardingTask<V> extends AbstractTask<V>
{
    private final ListenableFuture<V> future;
    
    private FutureForwardingTask(final ListenableFuture<V> future, final String name, @Nullable final Object owner) {
        super(name, owner);
        Preconditions.checkNotNull((Object)future);
        this.future = future;
    }
    
    public void addListener(final Runnable listener, final Executor executor) {
        this.future.addListener(listener, executor);
    }
    
    public boolean cancel(final boolean mayInterruptIfRunning) {
        return this.future.cancel(mayInterruptIfRunning);
    }
    
    public boolean isCancelled() {
        return this.future.isCancelled();
    }
    
    public boolean isDone() {
        return this.future.isDone();
    }
    
    public V get() throws InterruptedException, ExecutionException {
        return (V)this.future.get();
    }
    
    public V get(final long timeout, final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return (V)this.future.get(timeout, unit);
    }
    
    public Task.State getState() {
        if (this.isCancelled()) {
            return Task.State.CANCELLED;
        }
        if (this.isDone()) {
            try {
                this.get();
                return Task.State.SUCCEEDED;
            }
            catch (final InterruptedException e) {
                return Task.State.CANCELLED;
            }
            catch (final ExecutionException e2) {
                return Task.State.FAILED;
            }
        }
        return Task.State.RUNNING;
    }
    
    public Progress getProgress() {
        return Progress.indeterminate();
    }
    
    public static <V> FutureForwardingTask<V> create(final ListenableFuture<V> future, final String name, @Nullable final Object owner) {
        return new FutureForwardingTask<V>(future, name, owner);
    }
}
