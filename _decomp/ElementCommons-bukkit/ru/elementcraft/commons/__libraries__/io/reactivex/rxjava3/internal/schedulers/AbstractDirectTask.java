// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import java.util.concurrent.FutureTask;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.SchedulerRunnableIntrospection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements Disposable, SchedulerRunnableIntrospection
{
    private static final long serialVersionUID = 1811839108042568751L;
    protected final Runnable runnable;
    protected final boolean interruptOnCancel;
    protected Thread runner;
    protected static final FutureTask<Void> FINISHED;
    protected static final FutureTask<Void> DISPOSED;
    
    AbstractDirectTask(final Runnable runnable, final boolean interruptOnCancel) {
        this.runnable = runnable;
        this.interruptOnCancel = interruptOnCancel;
    }
    
    @Override
    public final void dispose() {
        final Future<?> f = this.get();
        if (f != AbstractDirectTask.FINISHED && f != AbstractDirectTask.DISPOSED && this.compareAndSet(f, AbstractDirectTask.DISPOSED) && f != null) {
            this.cancelFuture(f);
        }
    }
    
    @Override
    public final boolean isDisposed() {
        final Future<?> f = this.get();
        return f == AbstractDirectTask.FINISHED || f == AbstractDirectTask.DISPOSED;
    }
    
    public final void setFuture(final Future<?> future) {
        Future<?> f;
        do {
            f = this.get();
            if (f == AbstractDirectTask.FINISHED) {
                break;
            }
            if (f == AbstractDirectTask.DISPOSED) {
                this.cancelFuture(future);
                break;
            }
        } while (!this.compareAndSet(f, future));
    }
    
    private void cancelFuture(final Future<?> future) {
        if (this.runner == Thread.currentThread()) {
            future.cancel(false);
        }
        else {
            future.cancel(this.interruptOnCancel);
        }
    }
    
    @Override
    public Runnable getWrappedRunnable() {
        return this.runnable;
    }
    
    @Override
    public String toString() {
        final Future<?> f = this.get();
        String status;
        if (f == AbstractDirectTask.FINISHED) {
            status = "Finished";
        }
        else if (f == AbstractDirectTask.DISPOSED) {
            status = "Disposed";
        }
        else {
            final Thread r = this.runner;
            if (r != null) {
                status = "Running on " + this.runner;
            }
            else {
                status = "Waiting";
            }
        }
        return this.getClass().getSimpleName() + "[" + status + "]";
    }
    
    static {
        FINISHED = new FutureTask<Void>(Functions.EMPTY_RUNNABLE, null);
        DISPOSED = new FutureTask<Void>(Functions.EMPTY_RUNNABLE, null);
    }
}
