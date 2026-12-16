// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class ObservableThrottleFirstTimed<T> extends AbstractObservableWithUpstream<T, T>
{
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    final Consumer<? super T> onDropped;
    
    public ObservableThrottleFirstTimed(final ObservableSource<T> source, final long timeout, final TimeUnit unit, final Scheduler scheduler, final Consumer<? super T> onDropped) {
        super(source);
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.onDropped = onDropped;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new DebounceTimedObserver<Object>(new SerializedObserver<Object>((Observer<? super T>)t), this.timeout, this.unit, this.scheduler.createWorker(), (Consumer<? super T>)this.onDropped));
    }
    
    static final class DebounceTimedObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = 786994795061867455L;
        final Observer<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final Scheduler.Worker worker;
        final Consumer<? super T> onDropped;
        Disposable upstream;
        volatile boolean gate;
        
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
            if (!this.gate) {
                this.gate = true;
                this.downstream.onNext(t);
                final Disposable d = this.get();
                if (d != null) {
                    d.dispose();
                }
                DisposableHelper.replace(this, this.worker.schedule(this, this.timeout, this.unit));
            }
            else if (this.onDropped != null) {
                try {
                    this.onDropped.accept(t);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.dispose();
                    this.downstream.onError(ex);
                    this.worker.dispose();
                }
            }
        }
        
        @Override
        public void run() {
            this.gate = false;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
            this.worker.dispose();
        }
        
        @Override
        public void onComplete() {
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
    }
}
