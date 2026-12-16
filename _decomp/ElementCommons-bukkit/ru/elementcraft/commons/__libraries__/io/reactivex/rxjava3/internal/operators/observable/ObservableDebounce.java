// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.DisposableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableDebounce<T, U> extends AbstractObservableWithUpstream<T, T>
{
    final Function<? super T, ? extends ObservableSource<U>> debounceSelector;
    
    public ObservableDebounce(final ObservableSource<T> source, final Function<? super T, ? extends ObservableSource<U>> debounceSelector) {
        super(source);
        this.debounceSelector = debounceSelector;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new DebounceObserver<Object, Object>(new SerializedObserver<Object>(t), this.debounceSelector));
    }
    
    static final class DebounceObserver<T, U> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        final Function<? super T, ? extends ObservableSource<U>> debounceSelector;
        Disposable upstream;
        final AtomicReference<Disposable> debouncer;
        volatile long index;
        boolean done;
        
        DebounceObserver(final Observer<? super T> actual, final Function<? super T, ? extends ObservableSource<U>> debounceSelector) {
            this.debouncer = new AtomicReference<Disposable>();
            this.downstream = actual;
            this.debounceSelector = debounceSelector;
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
            final Disposable d = this.debouncer.get();
            if (d != null) {
                d.dispose();
            }
            ObservableSource<U> p;
            try {
                p = Objects.requireNonNull((ObservableSource<U>)this.debounceSelector.apply(t), "The ObservableSource supplied is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.dispose();
                this.downstream.onError(e);
                return;
            }
            final DebounceInnerObserver<T, U> dis = new DebounceInnerObserver<T, U>(this, idx, t);
            if (this.debouncer.compareAndSet(d, dis)) {
                p.subscribe((Observer<? super U>)dis);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            DisposableHelper.dispose(this.debouncer);
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final Disposable d = this.debouncer.get();
            if (d != DisposableHelper.DISPOSED) {
                final DebounceInnerObserver<T, U> dis = (DebounceInnerObserver<T, U>)d;
                if (dis != null) {
                    dis.emit();
                }
                DisposableHelper.dispose(this.debouncer);
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            DisposableHelper.dispose(this.debouncer);
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        void emit(final long idx, final T value) {
            if (idx == this.index) {
                this.downstream.onNext(value);
            }
        }
        
        static final class DebounceInnerObserver<T, U> extends DisposableObserver<U>
        {
            final DebounceObserver<T, U> parent;
            final long index;
            final T value;
            boolean done;
            final AtomicBoolean once;
            
            DebounceInnerObserver(final DebounceObserver<T, U> parent, final long index, final T value) {
                this.once = new AtomicBoolean();
                this.parent = parent;
                this.index = index;
                this.value = value;
            }
            
            @Override
            public void onNext(final U t) {
                if (this.done) {
                    return;
                }
                this.done = true;
                this.dispose();
                this.emit();
            }
            
            void emit() {
                if (this.once.compareAndSet(false, true)) {
                    this.parent.emit(this.index, this.value);
                }
            }
            
            @Override
            public void onError(final Throwable t) {
                if (this.done) {
                    RxJavaPlugins.onError(t);
                    return;
                }
                this.done = true;
                this.parent.onError(t);
            }
            
            @Override
            public void onComplete() {
                if (this.done) {
                    return;
                }
                this.done = true;
                this.emit();
            }
        }
    }
}
