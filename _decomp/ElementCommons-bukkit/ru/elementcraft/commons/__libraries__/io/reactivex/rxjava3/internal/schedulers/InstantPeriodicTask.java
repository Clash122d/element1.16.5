// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.Callable;

final class InstantPeriodicTask implements Callable<Void>, Disposable
{
    final Runnable task;
    final AtomicReference<Future<?>> rest;
    final AtomicReference<Future<?>> first;
    final ExecutorService executor;
    Thread runner;
    static final FutureTask<Void> CANCELLED;
    
    InstantPeriodicTask(final Runnable task, final ExecutorService executor) {
        this.task = task;
        this.first = new AtomicReference<Future<?>>();
        this.rest = new AtomicReference<Future<?>>();
        this.executor = executor;
    }
    
    @Override
    public Void call() {
        this.runner = Thread.currentThread();
        try {
            this.task.run();
            this.runner = null;
            this.setRest(this.executor.submit((Callable<Object>)this));
        }
        catch (final Throwable ex) {
            this.runner = null;
            RxJavaPlugins.onError(ex);
            throw ex;
        }
        return null;
    }
    
    @Override
    public void dispose() {
        Future<?> current = this.first.getAndSet(InstantPeriodicTask.CANCELLED);
        if (current != null && current != InstantPeriodicTask.CANCELLED) {
            current.cancel(this.runner != Thread.currentThread());
        }
        current = this.rest.getAndSet(InstantPeriodicTask.CANCELLED);
        if (current != null && current != InstantPeriodicTask.CANCELLED) {
            current.cancel(this.runner != Thread.currentThread());
        }
    }
    
    @Override
    public boolean isDisposed() {
        return this.first.get() == InstantPeriodicTask.CANCELLED;
    }
    
    void setFirst(final Future<?> f) {
        while (true) {
            final Future<?> current = this.first.get();
            if (current == InstantPeriodicTask.CANCELLED) {
                f.cancel(this.runner != Thread.currentThread());
                return;
            }
            if (this.first.compareAndSet(current, f)) {
                return;
            }
        }
    }
    
    void setRest(final Future<?> f) {
        while (true) {
            final Future<?> current = this.rest.get();
            if (current == InstantPeriodicTask.CANCELLED) {
                f.cancel(this.runner != Thread.currentThread());
                return;
            }
            if (this.rest.compareAndSet(current, f)) {
                return;
            }
        }
    }
    
    static {
        CANCELLED = new FutureTask<Void>(Functions.EMPTY_RUNNABLE, null);
    }
}
