// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class ObservableDebounceTimed<T> extends AbstractObservableWithUpstream<T, T>
{
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    final Consumer<? super T> onDropped;
    
    public ObservableDebounceTimed(final ObservableSource<T> source, final long timeout, final TimeUnit unit, final Scheduler scheduler, final Consumer<? super T> onDropped) {
        super(source);
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.onDropped = onDropped;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new DebounceTimedObserver<Object>(new SerializedObserver<Object>((Observer<? super T>)t), this.timeout, this.unit, this.scheduler.createWorker(), (Consumer<? super T>)this.onDropped));
    }
    
    static final class DebounceTimedObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final Scheduler.Worker worker;
        final Consumer<? super T> onDropped;
        Disposable upstream;
        DebounceEmitter<T> timer;
        volatile long index;
        boolean done;
        
        DebounceTimedObserver(final Observer<? super T> actual, final long timeout, final TimeUnit unit, final Scheduler.Worker worker, final Consumer<? super T> onDropped) {
            this.downstream = actual;
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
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
            if (this.done) {
                return;
            }
            final long idx = this.index + 1L;
            this.index = idx;
            final DebounceEmitter<T> currentEmitter = this.timer;
            if (currentEmitter != null) {
                currentEmitter.dispose();
            }
            if (this.onDropped != null && currentEmitter != null) {
                try {
                    this.onDropped.accept(this.timer.value);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.dispose();
                    this.downstream.onError(ex);
                    this.done = true;
                }
            }
            final DebounceEmitter<T> newEmitter = new DebounceEmitter<T>(t, idx, this);
            (this.timer = newEmitter).setResource(this.worker.schedule(newEmitter, this.timeout, this.unit));
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            final Disposable d = this.timer;
            if (d != null) {
                d.dispose();
            }
            this.done = true;
            this.downstream.onError(t);
            this.worker.dispose();
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final DebounceEmitter<T> d = this.timer;
            if (d != null) {
                d.dispose();
            }
            if (d != null) {
                d.run();
            }
            this.downstream.onComplete();
            this.worker.dispose();
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            this.worker.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.worker.isDisposed();
        }
        
        void emit(final long idx, final T t, final DebounceEmitter<T> emitter) {
            if (idx == this.index) {
                this.downstream.onNext(t);
                emitter.dispose();
            }
        }
    }
    
    static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable
    {
        private static final long serialVersionUID = 6812032969491025141L;
        final T value;
        final long idx;
        final DebounceTimedObserver<T> parent;
        final AtomicBoolean once;
        
        DebounceEmitter(final T value, final long idx, final DebounceTimedObserver<T> parent) {
            this.once = new AtomicBoolean();
            this.value = value;
            this.idx = idx;
            this.parent = parent;
        }
        
        @Override
        public void run() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.emit(this.idx, this.value, this);
            }
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == DisposableHelper.DISPOSED;
        }
        
        public void setResource(final Disposable d) {
            DisposableHelper.replace(this, d);
        }
    }
}
