// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.ArrayCompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableSkipUntil<T, U> extends AbstractObservableWithUpstream<T, T>
{
    final ObservableSource<U> other;
    
    public ObservableSkipUntil(final ObservableSource<T> source, final ObservableSource<U> other) {
        super(source);
        this.other = other;
    }
    
    public void subscribeActual(final Observer<? super T> child) {
        final SerializedObserver<T> serial = new SerializedObserver<T>(child);
        final ArrayCompositeDisposable frc = new ArrayCompositeDisposable(2);
        serial.onSubscribe(frc);
        final SkipUntilObserver<T> sus = new SkipUntilObserver<T>(serial, frc);
        this.other.subscribe(new SkipUntil(frc, sus, serial));
        this.source.subscribe(sus);
    }
    
    static final class SkipUntilObserver<T> implements Observer<T>
    {
        final Observer<? super T> downstream;
        final ArrayCompositeDisposable frc;
        Disposable upstream;
        volatile boolean notSkipping;
        boolean notSkippingLocal;
        
        SkipUntilObserver(final Observer<? super T> actual, final ArrayCompositeDisposable frc) {
            this.downstream = actual;
            this.frc = frc;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.frc.setResource(0, d);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.notSkippingLocal) {
                this.downstream.onNext(t);
            }
            else if (this.notSkipping) {
                this.notSkippingLocal = true;
                this.downstream.onNext(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.frc.dispose();
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.frc.dispose();
            this.downstream.onComplete();
        }
    }
    
    final class SkipUntil implements Observer<U>
    {
        final ArrayCompositeDisposable frc;
        final SkipUntilObserver<T> sus;
        final SerializedObserver<T> serial;
        Disposable upstream;
        
        SkipUntil(final ArrayCompositeDisposable frc, final SkipUntilObserver<T> sus, final SerializedObserver<T> serial) {
            this.frc = frc;
            this.sus = sus;
            this.serial = serial;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.frc.setResource(1, d);
            }
        }
        
        @Override
        public void onNext(final U t) {
            this.upstream.dispose();
            this.sus.notSkipping = true;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.frc.dispose();
            this.serial.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.sus.notSkipping = true;
        }
    }
}
