// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class ObservableThrottleLatest<T> extends AbstractObservableWithUpstream<T, T>
{
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    final boolean emitLast;
    final Consumer<? super T> onDropped;
    
    public ObservableThrottleLatest(final Observable<T> source, final long timeout, final TimeUnit unit, final Scheduler scheduler, final boolean emitLast, final Consumer<? super T> onDropped) {
        super(source);
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.emitLast = emitLast;
        this.onDropped = onDropped;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new ThrottleLatestObserver<Object>((Observer<? super T>)observer, this.timeout, this.unit, this.scheduler.createWorker(), this.emitLast, (Consumer<? super T>)this.onDropped));
    }
    
    static final class ThrottleLatestObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = -8296689127439125014L;
        final Observer<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final Scheduler.Worker worker;
        final boolean emitLast;
        final AtomicReference<T> latest;
        final Consumer<? super T> onDropped;
        Disposable upstream;
        volatile boolean done;
        Throwable error;
        volatile boolean cancelled;
        volatile boolean timerFired;
        boolean timerRunning;
        
        ThrottleLatestObserver(final Observer<? super T> downstream, final long timeout, final TimeUnit unit, final Scheduler.Worker worker, final boolean emitLast, final Consumer<? super T> onDropped) {
            this.downstream = downstream;
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
            this.emitLast = emitLast;
            this.latest = new AtomicReference<T>();
            this.onDropped = onDropped;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final T old = this.latest.getAndSet(t);
            if (this.onDropped != null && old != null) {
                try {
                    this.onDropped.accept(old);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.dispose();
                    this.error = ex;
                    this.done = true;
                }
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (this.getAndIncrement() == 0) {
                this.clear();
            }
        }
        
        void clear() {
            if (this.onDropped != null) {
                final T v = this.latest.getAndSet(null);
                if (v != null) {
                    try {
                        this.onDropped.accept(v);
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        RxJavaPlugins.onError(ex);
                    }
                }
            }
            else {
                this.latest.lazySet(null);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        @Override
        public void run() {
            this.timerFired = true;
            this.drain();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final AtomicReference<T> latest = this.latest;
            final Observer<? super T> downstream = this.downstream;
            while (!this.cancelled) {
                final boolean d = this.done;
                Throwable error = this.error;
                if (d && error != null) {
                    if (this.onDropped != null) {
                        final T v = latest.getAndSet(null);
                        if (v != null) {
                            try {
                                this.onDropped.accept(v);
                            }
                            catch (final Throwable ex) {
                                Exceptions.throwIfFatal(ex);
                                error = new CompositeException(new Throwable[] { error, ex });
                            }
                        }
                    }
                    else {
                        latest.lazySet(null);
                    }
                    downstream.onError(error);
                    this.worker.dispose();
                    return;
                }
                T v = latest.get();
                final boolean empty = v == null;
                if (d) {
                    if (!empty) {
                        v = latest.getAndSet(null);
                        if (this.emitLast) {
                            downstream.onNext(v);
                        }
                        else if (this.onDropped != null) {
                            try {
                                this.onDropped.accept(v);
                            }
                            catch (final Throwable ex2) {
                                Exceptions.throwIfFatal(ex2);
                                downstream.onError(ex2);
                                this.worker.dispose();
                                return;
                            }
                        }
                    }
                    downstream.onComplete();
                    this.worker.dispose();
                    return;
                }
                if (empty) {
                    if (this.timerFired) {
                        this.timerRunning = false;
                        this.timerFired = false;
                    }
                }
                else if (!this.timerRunning || this.timerFired) {
                    v = latest.getAndSet(null);
                    downstream.onNext(v);
                    this.timerFired = false;
                    this.timerRunning = true;
                    this.worker.schedule(this, this.timeout, this.unit);
                    continue;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
            this.clear();
        }
    }
}
