// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class CompletableAndThenObservable<R> extends Observable<R>
{
    final CompletableSource source;
    final ObservableSource<? extends R> other;
    
    public CompletableAndThenObservable(final CompletableSource source, final ObservableSource<? extends R> other) {
        this.source = source;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        final AndThenObservableObserver<R> parent = new AndThenObservableObserver<R>(observer, this.other);
        observer.onSubscribe(parent);
        this.source.subscribe(parent);
    }
    
    static final class AndThenObservableObserver<R> extends AtomicReference<Disposable> implements Observer<R>, CompletableObserver, Disposable
    {
        private static final long serialVersionUID = -8948264376121066672L;
        final Observer<? super R> downstream;
        ObservableSource<? extends R> other;
        
        AndThenObservableObserver(final Observer<? super R> downstream, final ObservableSource<? extends R> other) {
            this.other = other;
            this.downstream = downstream;
        }
        
        @Override
        public void onNext(final R t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final ObservableSource<? extends R> o = this.other;
            if (o == null) {
                this.downstream.onComplete();
            }
            else {
                this.other = null;
                o.subscribe(this);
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
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.replace(this, d);
        }
    }
}
