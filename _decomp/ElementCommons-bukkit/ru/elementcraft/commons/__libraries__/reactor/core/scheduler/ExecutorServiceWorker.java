// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import java.util.concurrent.ScheduledExecutorService;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

final class ExecutorServiceWorker implements Scheduler.Worker, Disposable, Scannable
{
    final ScheduledExecutorService exec;
    final Composite disposables;
    
    ExecutorServiceWorker(final ScheduledExecutorService exec) {
        this.exec = exec;
        this.disposables = Disposables.composite();
    }
    
    @Override
    public Disposable schedule(final Runnable task) {
        return Schedulers.workerSchedule(this.exec, this.disposables, task, 0L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public Disposable schedule(final Runnable task, final long delay, final TimeUnit unit) {
        return Schedulers.workerSchedule(this.exec, this.disposables, task, delay, unit);
    }
    
    @Override
    public Disposable schedulePeriodically(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        return Schedulers.workerSchedulePeriodically(this.exec, this.disposables, task, initialDelay, period, unit);
    }
    
    @Override
    public void dispose() {
        this.disposables.dispose();
    }
    
    @Override
    public boolean isDisposed() {
        return this.disposables.isDisposed();
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.BUFFERED) {
            return this.disposables.size();
        }
        if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
            return this.isDisposed();
        }
        if (key == Attr.NAME) {
            return "ExecutorServiceWorker";
        }
        return Schedulers.scanExecutor(this.exec, key);
    }
}
