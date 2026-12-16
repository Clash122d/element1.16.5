// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;

public final class ObservableMaterialize<T> extends AbstractObservableWithUpstream<T, Notification<T>>
{
    public ObservableMaterialize(final ObservableSource<T> source) {
        super(source);
    }
    
    public void subscribeActual(final Observer<? super Notification<T>> t) {
        this.source.subscribe(new MaterializeObserver<Object>((Observer<? super Notification<? super T>>)t));
    }
    
    static final class MaterializeObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super Notification<T>> downstream;
        Disposable upstream;
        
        MaterializeObserver(final Observer<? super Notification<T>> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(Notification.createOnNext(t));
        }
        
        @Override
        public void onError(final Throwable t) {
            final Notification<T> v = Notification.createOnError(t);
            this.downstream.onNext(v);
            this.downstream.onComplete();
        }
        
        @Override
        public void onComplete() {
            final Notification<T> v = Notification.createOnComplete();
            this.downstream.onNext(v);
            this.downstream.onComplete();
        }
    }
}
