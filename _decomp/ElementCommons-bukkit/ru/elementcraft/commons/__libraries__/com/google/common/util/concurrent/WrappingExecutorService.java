// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.List;
import java.util.concurrent.Future;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Throwables;
import java.util.concurrent.Executors;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.ExecutorService;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
abstract class WrappingExecutorService implements ExecutorService
{
    private final ExecutorService delegate;
    
    protected WrappingExecutorService(final ExecutorService delegate) {
        this.delegate = Preconditions.checkNotNull(delegate);
    }
    
    protected abstract <T> Callable<T> wrapTask(final Callable<T> callable);
    
    protected Runnable wrapTask(final Runnable command) {
        final Callable<Object> wrapped = this.wrapTask((Callable<Object>)Executors.callable(command, (T)null));
        return () -> {
            try {
                wrapped.call();
            }
            catch (final Exception e) {
                Platform.restoreInterruptIfIsInterruptedException(e);
                Throwables.throwIfUnchecked(e);
                throw new RuntimeException(e);
            }
        };
    }
    
    private <T> ImmutableList<Callable<T>> wrapTasks(final Collection<? extends Callable<T>> tasks) {
        final ImmutableList.Builder<Callable<T>> builder = ImmutableList.builder();
        for (final Callable<T> task : tasks) {
            builder.add(this.wrapTask(task));
        }
        return builder.build();
    }
    
    @Override
    public final void execute(final Runnable command) {
        this.delegate.execute(this.wrapTask(command));
    }
    
    @Override
    public final <T> Future<T> submit(final Callable<T> task) {
        return this.delegate.submit((Callable<T>)this.wrapTask((Callable<T>)Preconditions.checkNotNull((Callable<T>)task)));
    }
    
    @Override
    public final Future<?> submit(final Runnable task) {
        return this.delegate.submit(this.wrapTask(task));
    }
    
    @Override
    public final <T> Future<T> submit(final Runnable task, @ParametricNullness final T result) {
        return this.delegate.submit(this.wrapTask(task), result);
    }
    
    @Override
    public final <T> List<Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks) throws InterruptedException {
        return this.delegate.invokeAll((Collection<? extends Callable<T>>)this.wrapTasks((Collection<? extends Callable<Object>>)tasks));
    }
    
    @Override
    public final <T> List<Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.delegate.invokeAll((Collection<? extends Callable<T>>)this.wrapTasks((Collection<? extends Callable<Object>>)tasks), timeout, unit);
    }
    
    @Override
    public final <T> T invokeAny(final Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException {
        return this.delegate.invokeAny((Collection<? extends Callable<T>>)this.wrapTasks((Collection<? extends Callable<Object>>)tasks));
    }
    
    @Override
    public final <T> T invokeAny(final Collection<? extends Callable<T>> tasks, final long timeout, final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.delegate.invokeAny((Collection<? extends Callable<T>>)this.wrapTasks((Collection<? extends Callable<Object>>)tasks), timeout, unit);
    }
    
    @Override
    public final void shutdown() {
        this.delegate.shutdown();
    }
    
    @CanIgnoreReturnValue
    @Override
    public final List<Runnable> shutdownNow() {
        return this.delegate.shutdownNow();
    }
    
    @Override
    public final boolean isShutdown() {
        return this.delegate.isShutdown();
    }
    
    @Override
    public final boolean isTerminated() {
        return this.delegate.isTerminated();
    }
    
    @Override
    public final boolean awaitTermination(final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.delegate.awaitTermination(timeout, unit);
    }
}
