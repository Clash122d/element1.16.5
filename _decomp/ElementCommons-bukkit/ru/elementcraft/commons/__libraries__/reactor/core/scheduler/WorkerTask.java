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

final class WorkerTask implements Runnable, Disposable, Callable<Void>
{
    final Runnable task;
    static final Composite DISPOSED;
    static final Composite DONE;
    static final Future<Void> FINISHED;
    static final Future<Void> SYNC_CANCELLED;
    static final Future<Void> ASYNC_CANCELLED;
    volatile Future<?> future;
    static final AtomicReferenceFieldUpdater<WorkerTask, Future> FUTURE;
    volatile Composite parent;
    static final AtomicReferenceFieldUpdater<WorkerTask, Composite> PARENT;
    volatile Thread thread;
    static final AtomicReferenceFieldUpdater<WorkerTask, Thread> THREAD;
    
    WorkerTask(final Runnable task, final Composite parent) {
        this.task = task;
        WorkerTask.PARENT.lazySet(this, parent);
    }
    
    @Nullable
    @Override
    public Void call() {
        WorkerTask.THREAD.lazySet(this, Thread.currentThread());
        try {
            this.task.run();
        }
        catch (final Throwable ex) {
            Schedulers.handleError(ex);
        }
        finally {
            WorkerTask.THREAD.lazySet(this, null);
            final Composite o = this.parent;
            if (o != WorkerTask.DISPOSED && WorkerTask.PARENT.compareAndSet(this, o, WorkerTask.DONE) && o != null) {
                o.remove(this);
            }
            Future f;
            do {
                f = this.future;
            } while (f != WorkerTask.SYNC_CANCELLED && f != WorkerTask.ASYNC_CANCELLED && !WorkerTask.FUTURE.compareAndSet(this, f, WorkerTask.FINISHED));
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
            if (o == WorkerTask.FINISHED) {
                return;
            }
            if (o == WorkerTask.SYNC_CANCELLED) {
                f.cancel(false);
                return;
            }
            if (o == WorkerTask.ASYNC_CANCELLED) {
                f.cancel(true);
                return;
            }
            if (WorkerTask.FUTURE.compareAndSet(this, o, f)) {
                return;
            }
        }
    }
    
    @Override
    public boolean isDisposed() {
        final Composite o = WorkerTask.PARENT.get(this);
        return o == WorkerTask.DISPOSED || o == WorkerTask.DONE;
    }
    
    @Override
    public void dispose() {
        while (true) {
            final Future f = this.future;
            if (f == WorkerTask.FINISHED || f == WorkerTask.SYNC_CANCELLED) {
                break;
            }
            if (f == WorkerTask.ASYNC_CANCELLED) {
                break;
            }
            final boolean async = this.thread != Thread.currentThread();
            if (!WorkerTask.FUTURE.compareAndSet(this, f, async ? WorkerTask.ASYNC_CANCELLED : WorkerTask.SYNC_CANCELLED)) {
                continue;
            }
            if (f != null) {
                f.cancel(async);
                break;
            }
            break;
        }
        while (true) {
            final Composite o = this.parent;
            if (o == WorkerTask.DONE || o == WorkerTask.DISPOSED || o == null) {
                return;
            }
            if (WorkerTask.PARENT.compareAndSet(this, o, WorkerTask.DISPOSED)) {
                o.remove(this);
            }
        }
    }
    
    static {
        DISPOSED = new EmptyCompositeDisposable();
        DONE = new EmptyCompositeDisposable();
        FINISHED = new FutureTask<Void>(() -> null);
        SYNC_CANCELLED = new FutureTask<Void>(() -> null);
        ASYNC_CANCELLED = new FutureTask<Void>(() -> null);
        FUTURE = AtomicReferenceFieldUpdater.newUpdater(WorkerTask.class, Future.class, "future");
        PARENT = AtomicReferenceFieldUpdater.newUpdater(WorkerTask.class, Composite.class, "parent");
        THREAD = AtomicReferenceFieldUpdater.newUpdater(WorkerTask.class, Thread.class, "thread");
    }
}
