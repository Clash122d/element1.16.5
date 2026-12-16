// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;

public final class ObservableMergeWithCompletable<T> extends AbstractObservableWithUpstream<T, T>
{
    final CompletableSource other;
    
    public ObservableMergeWithCompletable(final Observable<T> source, final CompletableSource other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        final MergeWithObserver<T> parent = new MergeWithObserver<T>(observer);
        observer.onSubscribe(parent);
        this.source.subscribe((Observer<? super T>)parent);
        this.other.subscribe(parent.otherObserver);
    }
    
    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -4592979584110982903L;
        final Observer<? super T> downstream;
        final AtomicReference<Disposable> mainDisposable;
        final OtherObserver otherObserver;
        final AtomicThrowable errors;
        volatile boolean mainDone;
        volatile boolean otherDone;
        
        MergeWithObserver(final Observer<? super T> downstream) {
            this.downstream = downstream;
            this.mainDisposable = new AtomicReference<Disposable>();
            this.otherObserver = new OtherObserver(this);
            this.errors = new AtomicThrowable();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.mainDisposable, d);
        }
        
        @Override
        public void onNext(final T t) {
            HalfSerializer.onNext(this.downstream, t, this, this.errors);
        }
        
        @Override
        public void onError(final Throwable ex) {
            DisposableHelper.dispose(this.otherObserver);
            HalfSerializer.onError(this.downstream, ex, this, this.errors);
        }
        
        @Override
        public void onComplete() {
            this.mainDone = true;
            if (this.otherDone) {
                HalfSerializer.onComplete(this.downstream, this, this.errors);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.mainDisposable.get());
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.mainDisposable);
            DisposableHelper.dispose(this.otherObserver);
            this.errors.tryTerminateAndReport();
        }
        
        void otherError(final Throwable ex) {
            DisposableHelper.dispose(this.mainDisposable);
            HalfSerializer.onError(this.downstream, ex, this, this.errors);
        }
        
        void otherComplete() {
            this.otherDone = true;
            if (this.mainDone) {
                HalfSerializer.onComplete(this.downstream, this, this.errors);
            }
        }
        
        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver
        {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithObserver<?> parent;
            
            OtherObserver(final MergeWithObserver<?> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onError(final Throwable e) {
                this.parent.otherError(e);
            }
            
            @Override
            public void onComplete() {
                this.parent.otherComplete();
            }
        }
    }
}
