// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;

public final class ObservableConcatWithCompletable<T> extends AbstractObservableWithUpstream<T, T>
{
    final CompletableSource other;
    
    public ObservableConcatWithCompletable(final Observable<T> source, final CompletableSource other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new ConcatWithObserver<Object>((Observer<? super T>)observer, this.other));
    }
    
    static final class ConcatWithObserver<T> extends AtomicReference<Disposable> implements Observer<T>, CompletableObserver, Disposable
    {
        private static final long serialVersionUID = -1953724749712440952L;
        final Observer<? super T> downstream;
        CompletableSource other;
        boolean inCompletable;
        
        ConcatWithObserver(final Observer<? super T> actual, final CompletableSource other) {
            this.downstream = actual;
            this.other = other;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this, d) && !this.inCompletable) {
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            if (this.inCompletable) {
                this.downstream.onComplete();
            }
            else {
                this.inCompletable = true;
                DisposableHelper.replace(this, null);
                final CompletableSource cs = this.other;
                this.other = null;
                cs.subscribe(this);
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
