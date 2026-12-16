// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Disposable
{
    private static final long serialVersionUID = -6120223772001106981L;
    final Runnable actual;
    static final Object PARENT_DISPOSED;
    static final Object SYNC_DISPOSED;
    static final Object ASYNC_DISPOSED;
    static final Object DONE;
    static final int PARENT_INDEX = 0;
    static final int FUTURE_INDEX = 1;
    static final int THREAD_INDEX = 2;
    
    public ScheduledRunnable(final Runnable actual, final DisposableContainer parent) {
        super(3);
        this.actual = actual;
        ((AtomicReferenceArray<DisposableContainer>)this).lazySet(0, parent);
    }
    
    @Override
    public Object call() {
        this.run();
        return null;
    }
    
    @Override
    public void run() {
        ((AtomicReferenceArray<Thread>)this).lazySet(2, Thread.currentThread());
        try {
            this.actual.run();
        }
        catch (final Throwable e) {
            RxJavaPlugins.onError(e);
            throw e;
        }
        finally {
            Object o = this.get(0);
            if (o != ScheduledRunnable.PARENT_DISPOSED && this.compareAndSet(0, o, ScheduledRunnable.DONE) && o != null) {
                ((DisposableContainer)o).delete(this);
            }
            do {
                o = this.get(1);
            } while (o != ScheduledRunnable.SYNC_DISPOSED && o != ScheduledRunnable.ASYNC_DISPOSED && !this.compareAndSet(1, o, ScheduledRunnable.DONE));
            this.lazySet(2, null);
        }
    }
    
    public void setFuture(final Future<?> f) {
        while (true) {
            final Object o = this.get(1);
            if (o == ScheduledRunnable.DONE) {
                return;
            }
            if (o == ScheduledRunnable.SYNC_DISPOSED) {
                f.cancel(false);
                return;
            }
            if (o == ScheduledRunnable.ASYNC_DISPOSED) {
                f.cancel(true);
                return;
            }
            if (this.compareAndSet(1, o, f)) {
                return;
            }
        }
    }
    
    @Override
    public void dispose() {
        while (true) {
            final Object o = this.get(1);
            if (o == ScheduledRunnable.DONE || o == ScheduledRunnable.SYNC_DISPOSED) {
                break;
            }
            if (o == ScheduledRunnable.ASYNC_DISPOSED) {
                break;
            }
            final boolean async = this.get(2) != Thread.currentThread();
            if (!this.compareAndSet(1, o, async ? ScheduledRunnable.ASYNC_DISPOSED : ScheduledRunnable.SYNC_DISPOSED)) {
                continue;
            }
            if (o != null) {
                ((Future)o).cancel(async);
                break;
            }
            break;
        }
        while (true) {
            final Object o = this.get(0);
            if (o == ScheduledRunnable.DONE || o == ScheduledRunnable.PARENT_DISPOSED || o == null) {
                return;
            }
            if (this.compareAndSet(0, o, ScheduledRunnable.PARENT_DISPOSED)) {
                ((DisposableContainer)o).delete(this);
            }
        }
    }
    
    @Override
    public boolean isDisposed() {
        final Object o = this.get(0);
        return o == ScheduledRunnable.PARENT_DISPOSED || o == ScheduledRunnable.DONE;
    }
    
    @Override
    public String toString() {
        Object o = this.get(1);
        String state;
        if (o == ScheduledRunnable.DONE) {
            state = "Finished";
        }
        else if (o == ScheduledRunnable.SYNC_DISPOSED) {
            state = "Disposed(Sync)";
        }
        else if (o == ScheduledRunnable.ASYNC_DISPOSED) {
            state = "Disposed(Async)";
        }
        else {
            o = this.get(2);
            if (o == null) {
                state = "Waiting";
            }
            else {
                state = "Running on " + o;
            }
        }
        return this.getClass().getSimpleName() + "[" + state + "]";
    }
    
    static {
        PARENT_DISPOSED = new Object();
        SYNC_DISPOSED = new Object();
        ASYNC_DISPOSED = new Object();
        DONE = new Object();
    }
}
