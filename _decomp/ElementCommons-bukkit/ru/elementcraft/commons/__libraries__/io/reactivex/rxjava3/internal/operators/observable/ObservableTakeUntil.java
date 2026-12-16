// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableTakeUntil<T, U> extends AbstractObservableWithUpstream<T, T>
{
    final ObservableSource<? extends U> other;
    
    public ObservableTakeUntil(final ObservableSource<T> source, final ObservableSource<? extends U> other) {
        super(source);
        this.other = other;
    }
    
    public void subscribeActual(final Observer<? super T> child) {
        final TakeUntilMainObserver<T, U> parent = new TakeUntilMainObserver<T, U>(child);
        child.onSubscribe(parent);
        this.other.subscribe((Observer<? super U>)parent.otherObserver);
        this.source.subscribe(parent);
    }
    
    static final class TakeUntilMainObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = 1418547743690811973L;
        final Observer<? super T> downstream;
        final AtomicReference<Disposable> upstream;
        final OtherObserver otherObserver;
        final AtomicThrowable error;
        
        TakeUntilMainObserver(final Observer<? super T> downstream) {
            this.downstream = downstream;
            this.upstream = new AtomicReference<Disposable>();
            this.otherObserver = new OtherObserver();
            this.error = new AtomicThrowable();
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.otherObserver);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            HalfSerializer.onNext(this.downstream, t, this, this.error);
        }
        
        @Override
        public void onError(final Throwable e) {
            DisposableHelper.dispose(this.otherObserver);
            HalfSerializer.onError(this.downstream, e, this, this.error);
        }
        
        @Override
        public void onComplete() {
            DisposableHelper.dispose(this.otherObserver);
            HalfSerializer.onComplete(this.downstream, this, this.error);
        }
        
        void otherError(final Throwable e) {
            DisposableHelper.dispose(this.upstream);
            HalfSerializer.onError(this.downstream, e, this, this.error);
        }
        
        void otherComplete() {
            DisposableHelper.dispose(this.upstream);
            HalfSerializer.onComplete(this.downstream, this, this.error);
        }
        
        final class OtherObserver extends AtomicReference<Disposable> implements Observer<U>
        {
            private static final long serialVersionUID = -8693423678067375039L;
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onNext(final U t) {
                DisposableHelper.dispose(this);
                TakeUntilMainObserver.this.otherComplete();
            }
            
            @Override
            public void onError(final Throwable e) {
                TakeUntilMainObserver.this.otherError(e);
            }
            
            @Override
            public void onComplete() {
                TakeUntilMainObserver.this.otherComplete();
            }
        }
    }
}
