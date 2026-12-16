// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.ThreadFactory;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class SingleScheduler extends Scheduler
{
    final ThreadFactory threadFactory;
    final AtomicReference<ScheduledExecutorService> executor;
    private static final String KEY_SINGLE_PRIORITY = "rx3.single-priority";
    private static final String THREAD_NAME_PREFIX = "RxSingleScheduler";
    static final RxThreadFactory SINGLE_THREAD_FACTORY;
    static final ScheduledExecutorService SHUTDOWN;
    
    public SingleScheduler() {
        this(SingleScheduler.SINGLE_THREAD_FACTORY);
    }
    
    public SingleScheduler(final ThreadFactory threadFactory) {
        this.executor = new AtomicReference<ScheduledExecutorService>();
        this.threadFactory = threadFactory;
        this.executor.lazySet(createExecutor(threadFactory));
    }
    
    static ScheduledExecutorService createExecutor(final ThreadFactory threadFactory) {
        return SchedulerPoolFactory.create(threadFactory);
    }
    
    @Override
    public void start() {
        ScheduledExecutorService next = null;
        while (true) {
            final ScheduledExecutorService current = this.executor.get();
            if (current != SingleScheduler.SHUTDOWN) {
                if (next != null) {
                    next.shutdown();
                }
                return;
            }
            if (next == null) {
                next = createExecutor(this.threadFactory);
            }
            if (this.executor.compareAndSet(current, next)) {
                return;
            }
        }
    }
    
    @Override
    public void shutdown() {
        final ScheduledExecutorService current = this.executor.getAndSet(SingleScheduler.SHUTDOWN);
        if (current != SingleScheduler.SHUTDOWN) {
            current.shutdownNow();
        }
    }
    
    @NonNull
    @Override
    public Worker createWorker() {
        return new ScheduledWorker(this.executor.get());
    }
    
    @NonNull
    @Override
    public Disposable scheduleDirect(@NonNull final Runnable run, final long delay, final TimeUnit unit) {
        final ScheduledDirectTask task = new ScheduledDirectTask(RxJavaPlugins.onSchedule(run), true);
        try {
            Future<?> f;
            if (delay <= 0L) {
                f = this.executor.get().submit((Callable<?>)task);
            }
            else {
                f = this.executor.get().schedule((Callable<Object>)task, delay, unit);
            }
            task.setFuture(f);
            return task;
        }
        catch (final RejectedExecutionException ex) {
            RxJavaPlugins.onError(ex);
            return EmptyDisposable.INSTANCE;
        }
    }
    
    @NonNull
    @Override
    public Disposable schedulePeriodicallyDirect(@NonNull final Runnable run, final long initialDelay, final long period, final TimeUnit unit) {
        final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
        if (period <= 0L) {
            final ScheduledExecutorService exec = this.executor.get();
            final InstantPeriodicTask periodicWrapper = new InstantPeriodicTask(decoratedRun, exec);
            try {
                Future<?> f;
                if (initialDelay <= 0L) {
                    f = exec.submit((Callable<?>)periodicWrapper);
                }
                else {
                    f = exec.schedule((Callable<Object>)periodicWrapper, initialDelay, unit);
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
            final Future<?> f2 = this.executor.get().scheduleAtFixedRate(task, initialDelay, period, unit);
            task.setFuture(f2);
            return task;
        }
        catch (final RejectedExecutionException ex2) {
            RxJavaPlugins.onError(ex2);
            return EmptyDisposable.INSTANCE;
        }
    }
    
    static {
        (SHUTDOWN = Executors.newScheduledThreadPool(0)).shutdown();
        final int priority = Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5)));
        SINGLE_THREAD_FACTORY = new RxThreadFactory("RxSingleScheduler", priority, true);
    }
    
    static final class ScheduledWorker extends Worker
    {
        final ScheduledExecutorService executor;
        final CompositeDisposable tasks;
        volatile boolean disposed;
        
        ScheduledWorker(final ScheduledExecutorService executor) {
            this.executor = executor;
            this.tasks = new CompositeDisposable();
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable run, final long delay, @NonNull final TimeUnit unit) {
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
            final ScheduledRunnable sr = new ScheduledRunnable(decoratedRun, this.tasks);
            this.tasks.add(sr);
            try {
                Future<?> f;
                if (delay <= 0L) {
                    f = this.executor.submit((Callable<?>)sr);
                }
                else {
                    f = this.executor.schedule((Callable<Object>)sr, delay, unit);
                }
                sr.setFuture(f);
            }
            catch (final RejectedExecutionException ex) {
                this.dispose();
                RxJavaPlugins.onError(ex);
                return EmptyDisposable.INSTANCE;
            }
            return sr;
        }
        
        @Override
        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.tasks.dispose();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
    }
}
