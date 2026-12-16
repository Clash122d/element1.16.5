// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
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

public final class ObservableSampleTimed<T> extends AbstractObservableWithUpstream<T, T>
{
    final long period;
    final TimeUnit unit;
    final Scheduler scheduler;
    final Consumer<? super T> onDropped;
    final boolean emitLast;
    
    public ObservableSampleTimed(final ObservableSource<T> source, final long period, final TimeUnit unit, final Scheduler scheduler, final boolean emitLast, final Consumer<? super T> onDropped) {
        super(source);
        this.period = period;
        this.unit = unit;
        this.scheduler = scheduler;
        this.emitLast = emitLast;
        this.onDropped = onDropped;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        final SerializedObserver<T> serial = new SerializedObserver<T>(t);
        if (this.emitLast) {
            this.source.subscribe(new SampleTimedEmitLast<Object>((Observer<? super T>)serial, this.period, this.unit, this.scheduler, (Consumer<? super T>)this.onDropped));
        }
        else {
            this.source.subscribe(new SampleTimedNoLast<Object>((Observer<? super T>)serial, this.period, this.unit, this.scheduler, (Consumer<? super T>)this.onDropped));
        }
    }
    
    abstract static class SampleTimedObserver<T> extends AtomicReference<T> implements Observer<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = -3517602651313910099L;
        final Observer<? super T> downstream;
        final long period;
        final TimeUnit unit;
        final Scheduler scheduler;
        final Consumer<? super T> onDropped;
        final AtomicReference<Disposable> timer;
        Disposable upstream;
        
        SampleTimedObserver(final Observer<? super T> actual, final long period, final TimeUnit unit, final Scheduler scheduler, final Consumer<? super T> onDropped) {
            this.timer = new AtomicReference<Disposable>();
            this.downstream = actual;
            this.period = period;
            this.unit = unit;
            this.scheduler = scheduler;
            this.onDropped = onDropped;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
                final Disposable task = this.scheduler.schedulePeriodicallyDirect(this, this.period, this.period, this.unit);
                DisposableHelper.replace(this.timer, task);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final T oldValue = this.getAndSet(t);
            if (oldValue != null && this.onDropped != null) {
                try {
                    this.onDropped.accept(oldValue);
                }
                catch (final Throwable throwable) {
                    Exceptions.throwIfFatal(throwable);
                    this.cancelTimer();
                    this.upstream.dispose();
                    this.downstream.onError(throwable);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.cancelTimer();
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.cancelTimer();
            this.complete();
        }
        
        void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }
        
        @Override
        public void dispose() {
            this.cancelTimer();
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        void emit() {
            final T value = this.getAndSet(null);
            if (value != null) {
                this.downstream.onNext(value);
            }
        }
        
        abstract void complete();
    }
    
    static final class SampleTimedNoLast<T> extends SampleTimedObserver<T>
    {
        private static final long serialVersionUID = -7139995637533111443L;
        
        SampleTimedNoLast(final Observer<? super T> actual, final long period, final TimeUnit unit, final Scheduler scheduler, final Consumer<? super T> onDropped) {
            super(actual, period, unit, scheduler, onDropped);
        }
        
        @Override
        void complete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void run() {
            this.emit();
        }
    }
    
    static final class SampleTimedEmitLast<T> extends SampleTimedObserver<T>
    {
        private static final long serialVersionUID = -7139995637533111443L;
        final AtomicInteger wip;
        
        SampleTimedEmitLast(final Observer<? super T> actual, final long period, final TimeUnit unit, final Scheduler scheduler, final Consumer<? super T> onDropped) {
            super(actual, period, unit, scheduler, onDropped);
            this.wip = new AtomicInteger(1);
        }
        
        @Override
        void complete() {
            this.emit();
            if (this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void run() {
            if (this.wip.incrementAndGet() == 2) {
                this.emit();
                if (this.wip.decrementAndGet() == 0) {
                    this.downstream.onComplete();
                }
            }
        }
    }
}
