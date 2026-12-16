// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public final class ObservableWithLatestFrom<T, U, R> extends AbstractObservableWithUpstream<T, R>
{
    final BiFunction<? super T, ? super U, ? extends R> combiner;
    final ObservableSource<? extends U> other;
    
    public ObservableWithLatestFrom(final ObservableSource<T> source, final BiFunction<? super T, ? super U, ? extends R> combiner, final ObservableSource<? extends U> other) {
        super(source);
        this.combiner = combiner;
        this.other = other;
    }
    
    public void subscribeActual(final Observer<? super R> t) {
        final SerializedObserver<R> serial = new SerializedObserver<R>(t);
        final WithLatestFromObserver<T, U, R> wlf = new WithLatestFromObserver<T, U, R>(serial, this.combiner);
        serial.onSubscribe(wlf);
        this.other.subscribe(new WithLatestFromOtherObserver(wlf));
        this.source.subscribe((Observer<? super T>)wlf);
    }
    
    static final class WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -312246233408980075L;
        final Observer<? super R> downstream;
        final BiFunction<? super T, ? super U, ? extends R> combiner;
        final AtomicReference<Disposable> upstream;
        final AtomicReference<Disposable> other;
        
        WithLatestFromObserver(final Observer<? super R> actual, final BiFunction<? super T, ? super U, ? extends R> combiner) {
            this.upstream = new AtomicReference<Disposable>();
            this.other = new AtomicReference<Disposable>();
            this.downstream = actual;
            this.combiner = combiner;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            final U u = this.get();
            if (u != null) {
                R r;
                try {
                    r = Objects.requireNonNull((R)this.combiner.apply((Object)t, (Object)u), "The combiner returned a null value");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.dispose();
                    this.downstream.onError(e);
                    return;
                }
                this.downstream.onNext(r);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            DisposableHelper.dispose(this.other);
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.other);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }
        
        public boolean setOther(final Disposable o) {
            return DisposableHelper.setOnce(this.other, o);
        }
        
        public void otherError(final Throwable e) {
            DisposableHelper.dispose(this.upstream);
            this.downstream.onError(e);
        }
    }
    
    final class WithLatestFromOtherObserver implements Observer<U>
    {
        private final WithLatestFromObserver<T, U, R> parent;
        
        WithLatestFromOtherObserver(final WithLatestFromObserver<T, U, R> parent) {
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.parent.setOther(d);
        }
        
        @Override
        public void onNext(final U t) {
            this.parent.lazySet((U)t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.otherError(t);
        }
        
        @Override
        public void onComplete() {
        }
    }
}
