// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.concurrent.FutureTask;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

final class PeriodicSchedulerTask implements Runnable, Disposable, Callable<Void>
{
    final Runnable task;
    static final Future<Void> CANCELLED;
    volatile Future<?> future;
    static final AtomicReferenceFieldUpdater<PeriodicSchedulerTask, Future> FUTURE;
    Thread thread;
    
    PeriodicSchedulerTask(final Runnable task) {
        this.task = task;
    }
    
    @Nullable
    @Override
    public Void call() {
        this.thread = Thread.currentThread();
        try {
            this.task.run();
        }
        catch (final Throwable ex) {
            Schedulers.handleError(ex);
        }
        finally {
            this.thread = null;
        }
        return null;
    }
    
    @Override
    public void run() {
        this.call();
    }
    
    void setFuture(final Future<?> f) {
        while (true) {
            final Future o = this.future;
            if (o == PeriodicSchedulerTask.CANCELLED) {
                f.cancel(this.thread != Thread.currentThread());
                return;
            }
            if (PeriodicSchedulerTask.FUTURE.compareAndSet(this, o, f)) {
                return;
            }
        }
    }
    
    @Override
    public boolean isDisposed() {
        return this.future == PeriodicSchedulerTask.CANCELLED;
    }
    
    @Override
    public void dispose() {
        while (true) {
            final Future f = this.future;
            if (f == PeriodicSchedulerTask.CANCELLED) {
                break;
            }
            if (!PeriodicSchedulerTask.FUTURE.compareAndSet(this, f, PeriodicSchedulerTask.CANCELLED)) {
                continue;
            }
            if (f != null) {
                f.cancel(this.thread != Thread.currentThread());
                break;
            }
            break;
        }
    }
    
    static {
        CANCELLED = new FutureTask<Void>(() -> null);
        FUTURE = AtomicReferenceFieldUpdater.newUpdater(PeriodicSchedulerTask.class, Future.class, "future");
    }
}
