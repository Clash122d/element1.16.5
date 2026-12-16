// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class TestScheduler extends Scheduler
{
    final Queue<TimedRunnable> queue;
    final boolean useOnScheduleHook;
    long counter;
    volatile long time;
    
    public TestScheduler() {
        this(false);
    }
    
    public TestScheduler(final boolean useOnScheduleHook) {
        this.queue = new PriorityBlockingQueue<TimedRunnable>(11);
        this.useOnScheduleHook = useOnScheduleHook;
    }
    
    public TestScheduler(final long delayTime, final TimeUnit unit) {
        this(delayTime, unit, false);
    }
    
    public TestScheduler(final long delayTime, final TimeUnit unit, final boolean useOnScheduleHook) {
        this.queue = new PriorityBlockingQueue<TimedRunnable>(11);
        this.time = unit.toNanos(delayTime);
        this.useOnScheduleHook = useOnScheduleHook;
    }
    
    @Override
    public long now(@NonNull final TimeUnit unit) {
        return unit.convert(this.time, TimeUnit.NANOSECONDS);
    }
    
    public void advanceTimeBy(final long delayTime, final TimeUnit unit) {
        this.advanceTimeTo(this.time + unit.toNanos(delayTime), TimeUnit.NANOSECONDS);
    }
    
    public void advanceTimeTo(final long delayTime, final TimeUnit unit) {
        final long targetTime = unit.toNanos(delayTime);
        this.triggerActions(targetTime);
    }
    
    public void triggerActions() {
        this.triggerActions(this.time);
    }
    
    private void triggerActions(final long targetTimeInNanoseconds) {
        while (true) {
            final TimedRunnable current = this.queue.peek();
            if (current == null || current.time > targetTimeInNanoseconds) {
                break;
            }
            this.time = ((current.time == 0L) ? this.time : current.time);
            this.queue.remove(current);
            if (current.scheduler.disposed) {
                continue;
            }
            current.run.run();
        }
        this.time = targetTimeInNanoseconds;
    }
    
    @NonNull
    @Override
    public Worker createWorker() {
        return new TestWorker();
    }
    
    static final class TimedRunnable implements Comparable<TimedRunnable>
    {
        final long time;
        final Runnable run;
        final TestWorker scheduler;
        final long count;
        
        TimedRunnable(final TestWorker scheduler, final long time, final Runnable run, final long count) {
            this.time = time;
            this.run = run;
            this.scheduler = scheduler;
            this.count = count;
        }
        
        @Override
        public String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", this.time, this.run.toString());
        }
        
        @Override
        public int compareTo(final TimedRunnable o) {
            if (this.time == o.time) {
                return Long.compare(this.count, o.count);
            }
            return Long.compare(this.time, o.time);
        }
    }
    
    final class TestWorker extends Worker
    {
        volatile boolean disposed;
        
        @Override
        public void dispose() {
            this.disposed = true;
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull Runnable run, final long delayTime, @NonNull final TimeUnit unit) {
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            if (TestScheduler.this.useOnScheduleHook) {
                run = RxJavaPlugins.onSchedule(run);
            }
            final TimedRunnable timedAction = new TimedRunnable(this, TestScheduler.this.time + unit.toNanos(delayTime), run, TestScheduler.this.counter++);
            TestScheduler.this.queue.add(timedAction);
            return new QueueRemove(timedAction);
        }
        
        @NonNull
        @Override
        public Disposable schedule(@NonNull Runnable run) {
            if (this.disposed) {
                return EmptyDisposable.INSTANCE;
            }
            if (TestScheduler.this.useOnScheduleHook) {
                run = RxJavaPlugins.onSchedule(run);
            }
            final TimedRunnable timedAction = new TimedRunnable(this, 0L, run, TestScheduler.this.counter++);
            TestScheduler.this.queue.add(timedAction);
            return new QueueRemove(timedAction);
        }
        
        @Override
        public long now(@NonNull final TimeUnit unit) {
            return TestScheduler.this.now(unit);
        }
        
        final class QueueRemove extends AtomicReference<TimedRunnable> implements Disposable
        {
            private static final long serialVersionUID = -7874968252110604360L;
            
            QueueRemove(final TimedRunnable timedAction) {
                this.lazySet(timedAction);
            }
            
            @Override
            public void dispose() {
                final TimedRunnable tr = this.getAndSet(null);
                if (tr != null) {
                    TestScheduler.this.queue.remove(tr);
                }
            }
            
            @Override
            public boolean isDisposed() {
                return this.get() == null;
            }
        }
    }
}
