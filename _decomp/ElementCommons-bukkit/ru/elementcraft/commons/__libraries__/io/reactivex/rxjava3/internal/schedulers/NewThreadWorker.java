// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ScheduledExecutorService;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public class NewThreadWorker extends Scheduler.Worker
{
    private final ScheduledExecutorService executor;
    volatile boolean disposed;
    
    public NewThreadWorker(final ThreadFactory threadFactory) {
        this.executor = SchedulerPoolFactory.create(threadFactory);
    }
    
    @NonNull
    @Override
    public Disposable schedule(@NonNull final Runnable run) {
        return this.schedule(run, 0L, null);
    }
    
    @NonNull
    @Override
    public Disposable schedule(@NonNull final Runnable action, final long delayTime, @NonNull final TimeUnit unit) {
        if (this.disposed) {
            return EmptyDisposable.INSTANCE;
        }
        return this.scheduleActual(action, delayTime, unit, null);
    }
    
    public Disposable scheduleDirect(final Runnable run, final long delayTime, final TimeUnit unit) {
        final ScheduledDirectTask task = new ScheduledDirectTask(RxJavaPlugins.onSchedule(run), true);
        try {
            Future<?> f;
            if (delayTime <= 0L) {
                f = this.executor.submit((Callable<?>)task);
            }
            else {
                f = this.executor.schedule((Callable<Object>)task, delayTime, unit);
            }
            task.setFuture(f);
            return task;
        }
        catch (final RejectedExecutionException ex) {
            RxJavaPlugins.onError(ex);
            return EmptyDisposable.INSTANCE;
        }
    }
    
    public Disposable schedulePeriodicallyDirect(final Runnable run, final long initialDelay, final long period, final TimeUnit unit) {
        final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
        if (period <= 0L) {
            final InstantPeriodicTask periodicWrapper = new InstantPeriodicTask(decoratedRun, this.executor);
            try {
                Future<?> f;
                if (initialDelay <= 0L) {
                    f = this.executor.submit((Callable<?>)periodicWrapper);
                }
                else {
                    f = this.executor.schedule((Callable<Object>)periodicWrapper, initialDelay, unit);
                }
                periodicWrapper.setFirst(f);
            }
            catch (final RejectedExecutionException ex) {
                RxJavaPlugins.onError(ex);
                return EmptyDisposable.INSTANCE;
            }
            return periodicWrapper;
        }
        final ScheduledDirectPeriodicTask task = new ScheduledDirectPeriodicTask(decoratedRun, true);
        try {
            final Future<?> f = this.executor.scheduleAtFixedRate(task, initialDelay, period, unit);
            task.setFuture(f);
            return task;
        }
        catch (final RejectedExecutionException ex) {
            RxJavaPlugins.onError(ex);
            return EmptyDisposable.INSTANCE;
        }
    }
    
    @NonNull
    public ScheduledRunnable scheduleActual(final Runnable run, final long delayTime, @NonNull final TimeUnit unit, @Nullable final DisposableContainer parent) {
        final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
        final ScheduledRunnable sr = new ScheduledRunnable(decoratedRun, parent);
        if (parent != null && !parent.add(sr)) {
            return sr;
        }
        try {
            Future<?> f;
            if (delayTime <= 0L) {
                f = this.executor.submit((Callable<?>)sr);
            }
            else {
                f = this.executor.schedule((Callable<Object>)sr, delayTime, unit);
            }
            sr.setFuture(f);
        }
        catch (final RejectedExecutionException ex) {
            if (parent != null) {
                parent.remove(sr);
            }
            RxJavaPlugins.onError(ex);
        }
        return sr;
    }
    
    @Override
    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            this.executor.shutdownNow();
        }
    }
    
    public void shutdown() {
        if (!this.disposed) {
            this.disposed = true;
            this.executor.shutdown();
        }
    }
    
    @Override
    public boolean isDisposed() {
        return this.disposed;
    }
}
