// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableSampleWithObservable<T> extends AbstractObservableWithUpstream<T, T>
{
    final ObservableSource<?> other;
    final boolean emitLast;
    
    public ObservableSampleWithObservable(final ObservableSource<T> source, final ObservableSource<?> other, final boolean emitLast) {
        super(source);
        this.other = other;
        this.emitLast = emitLast;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        final SerializedObserver<T> serial = new SerializedObserver<T>(t);
        if (this.emitLast) {
            this.source.subscribe(new SampleMainEmitLast<Object>((Observer<? super T>)serial, this.other));
        }
        else {
            this.source.subscribe(new SampleMainNoLast<Object>((Observer<? super T>)serial, this.other));
        }
    }
    
    abstract static class SampleMainObserver<T> extends AtomicReference<T> implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -3517602651313910099L;
        final Observer<? super T> downstream;
        final ObservableSource<?> sampler;
        final AtomicReference<Disposable> other;
        Disposable upstream;
        
        SampleMainObserver(final Observer<? super T> actual, final ObservableSource<?> other) {
            this.other = new AtomicReference<Disposable>();
            this.downstream = actual;
            this.sampler = other;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
                if (this.other.get() == null) {
                    this.sampler.subscribe(new SamplerObserver<Object>(this));
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.lazySet(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            DisposableHelper.dispose(this.other);
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            this.completion();
        }
        
        boolean setOther(final Disposable o) {
            return DisposableHelper.setOnce(this.other, o);
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.other);
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.other.get() == DisposableHelper.DISPOSED;
        }
        
        public void error(final Throwable e) {
            this.upstream.dispose();
            this.downstream.onError(e);
        }
        
        public void complete() {
            this.upstream.dispose();
            this.completion();
        }
        
        void emit() {
            final T value = this.getAndSet(null);
            if (value != null) {
                this.downstream.onNext(value);
            }
        }
        
        abstract void completion();
        
        abstract void run();
    }
    
    static final class SamplerObserver<T> implements Observer<Object>
    {
        final SampleMainObserver<T> parent;
        
        SamplerObserver(final SampleMainObserver<T> parent) {
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.parent.setOther(d);
        }
        
        @Override
        public void onNext(final Object t) {
            this.parent.run();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.error(t);
        }
        
        @Override
        public void onComplete() {
            this.parent.complete();
        }
    }
    
    static final class SampleMainNoLast<T> extends SampleMainObserver<T>
    {
        private static final long serialVersionUID = -3029755663834015785L;
        
        SampleMainNoLast(final Observer<? super T> actual, final ObservableSource<?> other) {
            super(actual, other);
        }
        
        @Override
        void completion() {
            this.downstream.onComplete();
        }
        
        @Override
        void run() {
            this.emit();
        }
    }
    
    static final class SampleMainEmitLast<T> extends SampleMainObserver<T>
    {
        private static final long serialVersionUID = -3029755663834015785L;
        final AtomicInteger wip;
        volatile boolean done;
        
        SampleMainEmitLast(final Observer<? super T> actual, final ObservableSource<?> other) {
            super(actual, other);
            this.wip = new AtomicInteger();
        }
        
        @Override
        void completion() {
            this.done = true;
            if (this.wip.getAndIncrement() == 0) {
                this.emit();
                this.downstream.onComplete();
            }
        }
        
        @Override
        void run() {
            if (this.wip.getAndIncrement() == 0) {
                do {
                    final boolean d = this.done;
                    this.emit();
                    if (d) {
                        this.downstream.onComplete();
                    }
                } while (this.wip.decrementAndGet() != 0);
            }
        }
    }
}
