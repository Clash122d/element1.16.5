// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import java.util.concurrent.FutureTask;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

final class SchedulerTask implements Runnable, Disposable, Callable<Void>
{
    final Runnable task;
    static final Future<Void> FINISHED;
    static final Future<Void> CANCELLED;
    static final Disposable TAKEN;
    volatile Future<?> future;
    static final AtomicReferenceFieldUpdater<SchedulerTask, Future> FUTURE;
    volatile Disposable parent;
    static final AtomicReferenceFieldUpdater<SchedulerTask, Disposable> PARENT;
    Thread thread;
    
    SchedulerTask(final Runnable task, @Nullable final Disposable parent) {
        this.task = task;
        SchedulerTask.PARENT.lazySet(this, parent);
    }
    
    @Nullable
    @Override
    public Void call() {
        this.thread = Thread.currentThread();
        Disposable d = null;
        try {
            while (true) {
                do {
                    d = this.parent;
                    if (d != SchedulerTask.TAKEN) {
                        if (d != null) {
                            continue;
                        }
                    }
                    try {
                        this.task.run();
                    }
                    catch (final Throwable ex) {
                        Schedulers.handleError(ex);
                    }
                    return null;
                } while (!SchedulerTask.PARENT.compareAndSet(this, d, SchedulerTask.TAKEN));
                continue;
            }
        }
        finally {
            this.thread = null;
            Future f;
            do {
                f = this.future;
            } while (f != SchedulerTask.CANCELLED && !SchedulerTask.FUTURE.compareAndSet(this, f, SchedulerTask.FINISHED));
            if (d != null) {
                d.dispose();
            }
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
            if (o == SchedulerTask.FINISHED) {
                return;
            }
            if (o == SchedulerTask.CANCELLED) {
                f.cancel(this.thread != Thread.currentThread());
                return;
            }
            if (SchedulerTask.FUTURE.compareAndSet(this, o, f)) {
                return;
            }
        }
    }
    
    @Override
    public boolean isDisposed() {
        final Future<?> a = this.future;
        return SchedulerTask.FINISHED == a || SchedulerTask.CANCELLED == a;
    }
    
    @Override
    public void dispose() {
        while (true) {
            final Future f = this.future;
            if (f == SchedulerTask.FINISHED) {
                break;
            }
            if (f == SchedulerTask.CANCELLED) {
                break;
            }
            if (!SchedulerTask.FUTURE.compareAndSet(this, f, SchedulerTask.CANCELLED)) {
                continue;
            }
            if (f != null) {
                f.cancel(this.thread != Thread.currentThread());
                break;
            }
            break;
        }
        Disposable d;
        do {
            d = this.parent;
            if (d != SchedulerTask.TAKEN) {
                if (d != null) {
                    continue;
                }
            }
            return;
        } while (!SchedulerTask.PARENT.compareAndSet(this, d, SchedulerTask.TAKEN));
        d.dispose();
    }
    
    static {
        FINISHED = new FutureTask<Void>(() -> null);
        CANCELLED = new FutureTask<Void>(() -> null);
        TAKEN = Disposables.disposed();
        FUTURE = AtomicReferenceFieldUpdater.newUpdater(SchedulerTask.class, Future.class, "future");
        PARENT = AtomicReferenceFieldUpdater.newUpdater(SchedulerTask.class, Disposable.class, "parent");
    }
}
