// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.concurrent.FutureTask;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

final class InstantPeriodicWorkerTask implements Disposable, Callable<Void>
{
    final Runnable task;
    final ExecutorService executor;
    static final Composite DISPOSED;
    static final Future<Void> CANCELLED;
    volatile Future<?> rest;
    static final AtomicReferenceFieldUpdater<InstantPeriodicWorkerTask, Future> REST;
    volatile Future<?> first;
    static final AtomicReferenceFieldUpdater<InstantPeriodicWorkerTask, Future> FIRST;
    volatile Composite parent;
    static final AtomicReferenceFieldUpdater<InstantPeriodicWorkerTask, Composite> PARENT;
    Thread thread;
    
    InstantPeriodicWorkerTask(final Runnable task, final ExecutorService executor) {
        this.task = task;
        this.executor = executor;
    }
    
    InstantPeriodicWorkerTask(final Runnable task, final ExecutorService executor, final Composite parent) {
        this.task = task;
        this.executor = executor;
        InstantPeriodicWorkerTask.PARENT.lazySet(this, parent);
    }
    
    @Nullable
    @Override
    public Void call() {
        this.thread = Thread.currentThread();
        try {
            this.task.run();
            this.setRest(this.executor.submit((Callable<Object>)this));
        }
        catch (final Throwable ex) {
            Schedulers.handleError(ex);
        }
        finally {
            this.thread = null;
        }
        return null;
    }
    
    void setRest(final Future<?> f) {
        while (true) {
            final Future o = this.rest;
            if (o == InstantPeriodicWorkerTask.CANCELLED) {
                f.cancel(this.thread != Thread.currentThread());
                return;
            }
            if (InstantPeriodicWorkerTask.REST.compareAndSet(this, o, f)) {
                return;
            }
        }
    }
    
    void setFirst(final Future<?> f) {
        while (true) {
            final Future o = this.first;
            if (o == InstantPeriodicWorkerTask.CANCELLED) {
                f.cancel(this.thread != Thread.currentThread());
                return;
            }
            if (InstantPeriodicWorkerTask.FIRST.compareAndSet(this, o, f)) {
                return;
            }
        }
    }
    
    @Override
    public boolean isDisposed() {
        return this.rest == InstantPeriodicWorkerTask.CANCELLED;
    }
    
    @Override
    public void dispose() {
        while (true) {
            final Future f = this.first;
            if (f == InstantPeriodicWorkerTask.CANCELLED) {
                break;
            }
            if (!InstantPeriodicWorkerTask.FIRST.compareAndSet(this, f, InstantPeriodicWorkerTask.CANCELLED)) {
                continue;
            }
            if (f != null) {
                f.cancel(this.thread != Thread.currentThread());
                break;
            }
            break;
        }
        while (true) {
            final Future f = this.rest;
            if (f == InstantPeriodicWorkerTask.CANCELLED) {
                break;
            }
            if (!InstantPeriodicWorkerTask.REST.compareAndSet(this, f, InstantPeriodicWorkerTask.CANCELLED)) {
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
            if (o == InstantPeriodicWorkerTask.DISPOSED || o == null) {
                return;
            }
            if (InstantPeriodicWorkerTask.PARENT.compareAndSet(this, o, InstantPeriodicWorkerTask.DISPOSED)) {
                o.remove(this);
            }
        }
    }
    
    static {
        DISPOSED = new EmptyCompositeDisposable();
        CANCELLED = new FutureTask<Void>(() -> null);
        REST = AtomicReferenceFieldUpdater.newUpdater(InstantPeriodicWorkerTask.class, Future.class, "rest");
        FIRST = AtomicReferenceFieldUpdater.newUpdater(InstantPeriodicWorkerTask.class, Future.class, "first");
        PARENT = AtomicReferenceFieldUpdater.newUpdater(InstantPeriodicWorkerTask.class, Composite.class, "parent");
    }
}
