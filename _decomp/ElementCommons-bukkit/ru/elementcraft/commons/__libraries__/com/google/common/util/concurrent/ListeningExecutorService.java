// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;
import java.util.List;
import java.util.Collection;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;
import java.util.concurrent.ExecutorService;

@DoNotMock("Use TestingExecutors.sameThreadScheduledExecutor, or wrap a real Executor from java.util.concurrent.Executors with MoreExecutors.listeningDecorator")
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public interface ListeningExecutorService extends ExecutorService
{
     <T> ListenableFuture<T> submit(final Callable<T> task);
    
    ListenableFuture<?> submit(final Runnable task);
    
     <T> ListenableFuture<T> submit(final Runnable task, @ParametricNullness final T result);
    
     <T> List<Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks) throws InterruptedException;
    
     <T> List<Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks, final long timeout, final TimeUnit unit) throws InterruptedException;
    
    @J2ktIncompatible
    default <T> List<Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks, final Duration timeout) throws InterruptedException {
        return this.invokeAll(tasks, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    default <T> T invokeAny(final Collection<? extends Callable<T>> tasks, final Duration timeout) throws InterruptedException, ExecutionException, TimeoutException {
        return this.invokeAny(tasks, Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
    
    @J2ktIncompatible
    default boolean awaitTermination(final Duration timeout) throws InterruptedException {
        return this.awaitTermination(Internal.toNanosSaturated(timeout), TimeUnit.NANOSECONDS);
    }
}
