// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.Executor;

final class SingleWorkerScheduler implements Scheduler, Executor, Scannable
{
    final Worker main;
    
    SingleWorkerScheduler(final Scheduler actual) {
        this.main = actual.createWorker();
    }
    
    @Override
    public void dispose() {
        this.main.dispose();
    }
    
    @Override
    public Disposable schedule(final Runnable task) {
        return this.main.schedule(task);
    }
    
    @Override
    public Disposable schedule(final Runnable task, final long delay, final TimeUnit unit) {
        return this.main.schedule(task, delay, unit);
    }
    
    @Override
    public Disposable schedulePeriodically(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        return this.main.schedulePeriodically(task, initialDelay, period, unit);
    }
    
    @Override
    public void execute(final Runnable command) {
        this.main.schedule(command);
    }
    
    @Override
    public Worker createWorker() {
        return new ExecutorScheduler.ExecutorSchedulerWorker(this);
    }
    
    @Override
    public boolean isDisposed() {
        return this.main.isDisposed();
    }
    
    @Override
    public String toString() {
        final Scannable mainScannable = Scannable.from(this.main);
        if (mainScannable.isScanAvailable()) {
            return "singleWorker(" + mainScannable.scanUnsafe(Attr.NAME) + ")";
        }
        return "singleWorker(" + this.main.toString() + ")";
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.TERMINATED || key == Attr.CANCELLED) {
            return this.isDisposed();
        }
        if (key == Attr.PARENT) {
            return this.main;
        }
        if (key == Attr.NAME) {
            return this.toString();
        }
        return Scannable.from(this.main).scanUnsafe(key);
    }
}
