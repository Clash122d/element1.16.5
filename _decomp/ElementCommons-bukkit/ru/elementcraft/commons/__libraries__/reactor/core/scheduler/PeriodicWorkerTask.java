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

final class PeriodicWorkerTask implements Runnable, Disposable, Callable<Void>
{
    final Runnable task;
    static final Composite DISPOSED;
    static final Future<Void> CANCELLED;
    volatile Future<?> future;
    static final AtomicReferenceFieldUpdater<PeriodicWorkerTask, Future> FUTURE;
    volatile Composite parent;
    static final AtomicReferenceFieldUpdater<PeriodicWorkerTask, Composite> PARENT;
    Thread thread;
    
    PeriodicWorkerTask(final Runnable task, final Composite parent) {
        this.task = task;
        PeriodicWorkerTask.PARENT.lazySet(this, parent);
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
            if (o == PeriodicWorkerTask.CANCELLED) {
                f.cancel(this.thread != Thread.currentThread());
                return;
            }
            if (PeriodicWorkerTask.FUTURE.compareAndSet(this, o, f)) {
                return;
            }
        }
    }
    
    @Override
    public boolean isDisposed() {
        return this.future == PeriodicWorkerTask.CANCELLED;
    }
    
    @Override
    public void dispose() {
        while (true) {
            final Future f = this.future;
            if (f == PeriodicWorkerTask.CANCELLED) {
                break;
            }
            if (!PeriodicWorkerTask.FUTURE.compareAndSet(this, f, PeriodicWorkerTask.CANCELLED)) {
                continue;
            }
            if (f != null) {
                f.cancel(this.thread != Thread.currentThread());
                break;
            }
            break;
        }
        while (true) {
            final Composite o = this.parent;
            if (o == PeriodicWorkerTask.DISPOSED || o == null) {
                return;
            }
            if (PeriodicWorkerTask.PARENT.compareAndSet(this, o, PeriodicWorkerTask.DISPOSED)) {
                o.remove(this);
            }
        }
    }
    
    static {
        DISPOSED = new EmptyCompositeDisposable();
        CANCELLED = new FutureTask<Void>(() -> null);
        FUTURE = AtomicReferenceFieldUpdater.newUpdater(PeriodicWorkerTask.class, Future.class, "future");
        PARENT = AtomicReferenceFieldUpdater.newUpdater(PeriodicWorkerTask.class, Composite.class, "parent");
    }
}
