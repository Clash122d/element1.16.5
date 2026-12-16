// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.NewThreadWorker;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.SchedulerRunnableIntrospection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.SchedulerWhen;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.TimeUnit;

public abstract class Scheduler
{
    static boolean IS_DRIFT_USE_NANOTIME;
    static final long CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
    
    static long computeNow(final TimeUnit unit) {
        if (!Scheduler.IS_DRIFT_USE_NANOTIME) {
            return unit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }
        return unit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }
    
    static long computeClockDrift(final long time, final String timeUnit) {
        if ("seconds".equalsIgnoreCase(timeUnit)) {
            return TimeUnit.SECONDS.toNanos(time);
        }
        if ("milliseconds".equalsIgnoreCase(timeUnit)) {
            return TimeUnit.MILLISECONDS.toNanos(time);
        }
        return TimeUnit.MINUTES.toNanos(time);
    }
    
    public static long clockDriftTolerance() {
        return Scheduler.CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
    }
    
    @NonNull
    public abstract Worker createWorker();
    
    public long now(@NonNull final TimeUnit unit) {
        return computeNow(unit);
    }
    
    public void start() {
    }
    
    public void shutdown() {
    }
    
    @NonNull
    public Disposable scheduleDirect(@NonNull final Runnable run) {
        return this.scheduleDirect(run, 0L, TimeUnit.NANOSECONDS);
    }
    
    @NonNull
    public Disposable scheduleDirect(@NonNull final Runnable run, final long delay, @NonNull final TimeUnit unit) {
        final Worker w = this.createWorker();
        final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
        final DisposeTask task = new DisposeTask(decoratedRun, w);
        w.schedule(task, delay, unit);
        return task;
    }
    
    @NonNull
    public Disposable schedulePeriodicallyDirect(@NonNull final Runnable run, final long initialDelay, final long period, @NonNull final TimeUnit unit) {
        final Worker w = this.createWorker();
        final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
        final PeriodicDirectTask periodicTask = new PeriodicDirectTask(decoratedRun, w);
        final Disposable d = w.schedulePeriodically(periodicTask, initialDelay, period, unit);
        if (d == EmptyDisposable.INSTANCE) {
            return d;
        }
        return periodicTask;
    }
    
    @NonNull
    public <S extends Scheduler & Disposable> S when(@NonNull final Function<Flowable<Flowable<Completable>>, Completable> combine) {
        Objects.requireNonNull(combine, "combine is null");
        return (S)new SchedulerWhen(combine, this);
    }
    
    static {
        Scheduler.IS_DRIFT_USE_NANOTIME = Boolean.getBoolean("rx3.scheduler.use-nanotime");
        CLOCK_DRIFT_TOLERANCE_NANOSECONDS = computeClockDrift(Long.getLong("rx3.scheduler.drift-tolerance", 15L), System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes"));
    }
    
    public abstract static class Worker implements Disposable
    {
        @NonNull
        public Disposable schedule(@NonNull final Runnable run) {
            return this.schedule(run, 0L, TimeUnit.NANOSECONDS);
        }
        
        @NonNull
        public abstract Disposable schedule(@NonNull final Runnable run, final long delay, @NonNull final TimeUnit unit);
        
        @NonNull
        public Disposable schedulePeriodically(@NonNull final Runnable run, final long initialDelay, final long period, @NonNull final TimeUnit unit) {
            final SequentialDisposable first = new SequentialDisposable();
            final SequentialDisposable sd = new SequentialDisposable(first);
            final Runnable decoratedRun = RxJavaPlugins.onSchedule(run);
            final long periodInNanoseconds = unit.toNanos(period);
            final long firstNowNanoseconds = this.now(TimeUnit.NANOSECONDS);
            final long firstStartInNanoseconds = firstNowNanoseconds + unit.toNanos(initialDelay);
            final Disposable d = this.schedule(new PeriodicTask(firstStartInNanoseconds, decoratedRun, firstNowNanoseconds, sd, periodInNanoseconds), initialDelay, unit);
            if (d == EmptyDisposable.INSTANCE) {
                return d;
            }
            first.replace(d);
            return sd;
        }
        
        public long now(@NonNull final TimeUnit unit) {
            return Scheduler.computeNow(unit);
        }
        
        final class PeriodicTask implements Runnable, SchedulerRunnableIntrospection
        {
            @NonNull
            final Runnable decoratedRun;
            @NonNull
            final SequentialDisposable sd;
            final long periodInNanoseconds;
            long count;
            long lastNowNanoseconds;
            long startInNanoseconds;
            
            PeriodicTask(@NonNull final long firstStartInNanoseconds, final Runnable decoratedRun, @NonNull final long firstNowNanoseconds, final SequentialDisposable sd, final long periodInNanoseconds) {
                this.decoratedRun = decoratedRun;
                this.sd = sd;
                this.periodInNanoseconds = periodInNanoseconds;
                this.lastNowNanoseconds = firstNowNanoseconds;
                this.startInNanoseconds = firstStartInNanoseconds;
            }
            
            @Override
            public void run() {
                this.decoratedRun.run();
                if (!this.sd.isDisposed()) {
                    final long nowNanoseconds = Worker.this.now(TimeUnit.NANOSECONDS);
                    long nextTick;
                    if (nowNanoseconds + Scheduler.CLOCK_DRIFT_TOLERANCE_NANOSECONDS < this.lastNowNanoseconds || nowNanoseconds >= this.lastNowNanoseconds + this.periodInNanoseconds + Scheduler.CLOCK_DRIFT_TOLERANCE_NANOSECONDS) {
                        final long n;
                        nextTick = (n = nowNanoseconds + this.periodInNanoseconds);
                        final long periodInNanoseconds = this.periodInNanoseconds;
                        final long count = this.count + 1L;
                        this.count = count;
                        this.startInNanoseconds = n - periodInNanoseconds * count;
                    }
                    else {
                        final long startInNanoseconds = this.startInNanoseconds;
                        final long count2 = this.count + 1L;
                        this.count = count2;
                        nextTick = startInNanoseconds + count2 * this.periodInNanoseconds;
                    }
                    this.lastNowNanoseconds = nowNanoseconds;
                    final long delay = nextTick - nowNanoseconds;
                    this.sd.replace(Worker.this.schedule(this, delay, TimeUnit.NANOSECONDS));
                }
            }
            
            @Override
            public Runnable getWrappedRunnable() {
                return this.decoratedRun;
            }
        }
    }
    
    static final class PeriodicDirectTask implements Disposable, Runnable, SchedulerRunnableIntrospection
    {
        @NonNull
        final Runnable run;
        @NonNull
        final Worker worker;
        volatile boolean disposed;
        
        PeriodicDirectTask(@NonNull final Runnable run, @NonNull final Worker worker) {
            this.run = run;
            this.worker = worker;
        }
        
        @Override
        public void run() {
            if (!this.disposed) {
                try {
                    this.run.run();
                }
                catch (final Throwable ex) {
                    this.dispose();
                    RxJavaPlugins.onError(ex);
                    throw ex;
                }
            }
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
            this.worker.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @Override
        public Runnable getWrappedRunnable() {
            return this.run;
        }
    }
    
    static final class DisposeTask implements Disposable, Runnable, SchedulerRunnableIntrospection
    {
        @NonNull
        final Runnable decoratedRun;
        @NonNull
        final Worker w;
        @Nullable
        Thread runner;
        
        DisposeTask(@NonNull final Runnable decoratedRun, @NonNull final Worker w) {
            this.decoratedRun = decoratedRun;
            this.w = w;
        }
        
        @Override
        public void run() {
            this.runner = Thread.currentThread();
            try {
                this.decoratedRun.run();
            }
            catch (final Throwable ex) {
                RxJavaPlugins.onError(ex);
                throw ex;
            }
            finally {
                this.dispose();
                this.runner = null;
            }
        }
        
        @Override
        public void dispose() {
            if (this.runner == Thread.currentThread() && this.w instanceof NewThreadWorker) {
                ((NewThreadWorker)this.w).shutdown();
            }
            else {
                this.w.dispose();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.w.isDisposed();
        }
        
        @Override
        public Runnable getWrappedRunnable() {
            return this.decoratedRun;
        }
    }
}
