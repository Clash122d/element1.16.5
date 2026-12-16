// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableTakeUntilCompletable extends Completable
{
    final Completable source;
    final CompletableSource other;
    
    public CompletableTakeUntilCompletable(final Completable source, final CompletableSource other) {
        this.source = source;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        final TakeUntilMainObserver parent = new TakeUntilMainObserver(observer);
        observer.onSubscribe(parent);
        this.other.subscribe(parent.other);
        this.source.subscribe(parent);
    }
    
    static final class TakeUntilMainObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable
    {
        private static final long serialVersionUID = 3533011714830024923L;
        final CompletableObserver downstream;
        final OtherObserver other;
        final AtomicBoolean once;
        
        TakeUntilMainObserver(final CompletableObserver downstream) {
            this.downstream = downstream;
            this.other = new OtherObserver(this);
            this.once = new AtomicBoolean();
        }
        
        @Override
        public void dispose() {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this);
                DisposableHelper.dispose(this.other);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.once.get();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onComplete() {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.other);
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.other);
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        void innerComplete() {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this);
                this.downstream.onComplete();
            }
        }
        
        void innerError(final Throwable e) {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this);
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver
        {
            private static final long serialVersionUID = 5176264485428790318L;
            final TakeUntilMainObserver parent;
            
            OtherObserver(final TakeUntilMainObserver parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onComplete() {
                this.parent.innerComplete();
            }
            
            @Override
            public void onError(final Throwable e) {
                this.parent.innerError(e);
            }
        }
    }
}
