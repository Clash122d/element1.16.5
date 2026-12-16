// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class TrampolineScheduler extends Scheduler
{
    private static final TrampolineScheduler INSTANCE;
    
    public static TrampolineScheduler instance() {
        return TrampolineScheduler.INSTANCE;
    }
    
    @NonNull
    @Override
    public Worker createWorker() {
        return new TrampolineWorker();
    }
    
    TrampolineScheduler() {
    }
    
    @NonNull
    @Override
    public Disposable scheduleDirect(@NonNull final Runnable run) {
        RxJavaPlugins.onSchedule(run).run();
        return EmptyDisposable.INSTANCE;
    }
    
    @NonNull
    @Override
    public Disposable scheduleDirect(@NonNull final Runnable run, final long delay, final TimeUnit unit) {
        try {
            unit.sleep(delay);
            RxJavaPlugins.onSchedule(run).run();
        }
        catch (final InterruptedException ex) {
            Thread.currentThread().interrupt();
            RxJavaPlugins.onError(ex);
        }
        return EmptyDisposable.INSTANCE;
    }
    
    static {
        INSTANCE = new TrampolineScheduler();
    }
    
    static final class TrampolineWorker extends Worker
    {
        final PriorityBlockingQueue<TimedRunnable> queue;
        private final AtomicInteger wip;
        final AtomicInteger counter;
        volatile boolean disposed;
        
        TrampolineWorker() {
            this.queue = new PriorityBlockingQueue<TimedRunnable>();
            this.wip = new AtomicInteger();
            this.counter = new AtomicInteger();
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable action) {
            return this.enqueue(action, this.now(TimeUnit.MILLISECONDS));
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull final Runnable action, final long delayTime, @NonNull final TimeUnit unit) {
            final long execTime = this.now(TimeUnit.MILLISECONDS) + unit.toMillis(delayTime);
            return this.enqueue(new SleepingRunnable(action, this, execTime), execTime);
        }
        
        Disposable enqueue(final Runnable action, final long execTime) {
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            final TimedRunnable timedRunnable = new TimedRunnable(action, execTime, this.counter.incrementAndGet());
            this.queue.add(timedRunnable);
            if (this.wip.getAndIncrement() == 0) {
                int missed = 1;
                while (!this.disposed) {
                    final TimedRunnable polled = this.queue.poll();
                    if (polled == null) {
                        missed = this.wip.addAndGet(-missed);
                        if (missed == 0) {
                            return EmptyDisposable.INSTANCE;
                        }
                        continue;
                    }
                    else {
                        if (polled.disposed) {
                            continue;
                        }
                        polled.run.run();
                    }
                }
                this.queue.clear();
                return EmptyDisposable.INSTANCE;
            }
            return Disposable.fromRunnable(new AppendToQueueTask(timedRunnable));
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        final class AppendToQueueTask implements Runnable
        {
            final TimedRunnable timedRunnable;
            
            AppendToQueueTask(final TimedRunnable timedRunnable) {
                this.timedRunnable = timedRunnable;
            }
            
            @Override
            public void run() {
                this.timedRunnable.disposed = true;
                TrampolineWorker.this.queue.remove(this.timedRunnable);
            }
        }
    }
    
    static final class TimedRunnable implements Comparable<TimedRunnable>
    {
        final Runnable run;
        final long execTime;
        final int count;
        volatile boolean disposed;
        
        TimedRunnable(final Runnable run, final Long execTime, final int count) {
            this.run = run;
            this.execTime = execTime;
            this.count = count;
        }
        
        @Override
        public int compareTo(final TimedRunnable that) {
            final int result = Long.compare(this.execTime, that.execTime);
            if (result == 0) {
                return Integer.compare(this.count, that.count);
            }
            return result;
        }
    }
    
    static final class SleepingRunnable implements Runnable
    {
        private final Runnable run;
        private final TrampolineWorker worker;
        private final long execTime;
        
        SleepingRunnable(final Runnable run, final TrampolineWorker worker, final long execTime) {
            this.run = run;
            this.worker = worker;
            this.execTime = execTime;
        }
        
        @Override
        public void run() {
            if (!this.worker.disposed) {
                final long t = this.worker.now(TimeUnit.MILLISECONDS);
                if (this.execTime > t) {
                    final long delay = this.execTime - t;
                    try {
                        Thread.sleep(delay);
                    }
                    catch (final InterruptedException e) {
                        Thread.currentThread().interrupt();
                        RxJavaPlugins.onError(e);
                        return;
                    }
                }
                if (!this.worker.disposed) {
                    this.run.run();
                }
            }
        }
    }
}
