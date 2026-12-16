// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;

public final class ObservableConcatWithMaybe<T> extends AbstractObservableWithUpstream<T, T>
{
    final MaybeSource<? extends T> other;
    
    public ObservableConcatWithMaybe(final Observable<T> source, final MaybeSource<? extends T> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new ConcatWithObserver<Object>((Observer<? super T>)observer, (MaybeSource<? extends T>)this.other));
    }
    
    static final class ConcatWithObserver<T> extends AtomicReference<Disposable> implements Observer<T>, MaybeObserver<T>, Disposable
    {
        private static final long serialVersionUID = -1953724749712440952L;
        final Observer<? super T> downstream;
        MaybeSource<? extends T> other;
        boolean inMaybe;
        
        ConcatWithObserver(final Observer<? super T> actual, final MaybeSource<? extends T> other) {
            this.downstream = actual;
            this.other = other;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this, d) && !this.inMaybe) {
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onSuccess(final T t) {
            this.downstream.onNext(t);
            this.downstream.onComplete();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            if (this.inMaybe) {
                this.downstream.onComplete();
            }
            else {
                this.inMaybe = true;
                DisposableHelper.replace(this, null);
                final MaybeSource<? extends T> ms = this.other;
                this.other = null;
                ms.subscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
    }
}
