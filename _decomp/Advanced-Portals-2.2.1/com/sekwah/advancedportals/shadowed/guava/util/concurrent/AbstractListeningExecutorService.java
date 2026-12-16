// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.RunnableFuture;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CheckReturnValue;
import java.util.concurrent.AbstractExecutorService;

@CheckReturnValue
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@J2ktIncompatible
public abstract class AbstractListeningExecutorService extends AbstractExecutorService implements ListeningExecutorService
{
    @CanIgnoreReturnValue
    @Override
    protected final <T> RunnableFuture<T> newTaskFor(final Runnable runnable, @ParametricNullness final T value) {
        return TrustedListenableFutureTask.create(runnable, value);
    }
    
    @CanIgnoreReturnValue
    @Override
    protected final <T> RunnableFuture<T> newTaskFor(final Callable<T> callable) {
        return TrustedListenableFutureTask.create(callable);
    }
    
    @CanIgnoreReturnValue
    @Override
    public ListenableFuture<?> submit(final Runnable task) {
        return (ListenableFuture)super.submit(task);
    }
    
    @CanIgnoreReturnValue
    @Override
    public <T> ListenableFuture<T> submit(final Runnable task, @ParametricNullness final T result) {
        return (ListenableFuture)super.submit(task, result);
    }
    
    @CanIgnoreReturnValue
    @Override
    public <T> ListenableFuture<T> submit(final Callable<T> task) {
        return (ListenableFuture)super.submit(task);
    }
}
