// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableMergeArray extends Completable
{
    final CompletableSource[] sources;
    
    public CompletableMergeArray(final CompletableSource[] sources) {
        this.sources = sources;
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        final CompositeDisposable set = new CompositeDisposable();
        final AtomicBoolean once = new AtomicBoolean();
        final InnerCompletableObserver shared = new InnerCompletableObserver(observer, once, set, this.sources.length + 1);
        observer.onSubscribe(shared);
        for (final CompletableSource c : this.sources) {
            if (set.isDisposed()) {
                return;
            }
            if (c == null) {
                set.dispose();
                final NullPointerException npe = new NullPointerException("A completable source is null");
                shared.onError(npe);
                return;
            }
            c.subscribe(shared);
        }
        shared.onComplete();
    }
    
    static final class InnerCompletableObserver extends AtomicInteger implements CompletableObserver, Disposable
    {
        private static final long serialVersionUID = -8360547806504310570L;
        final CompletableObserver downstream;
        final AtomicBoolean once;
        final CompositeDisposable set;
        
        InnerCompletableObserver(final CompletableObserver actual, final AtomicBoolean once, final CompositeDisposable set, final int n) {
            this.downstream = actual;
            this.once = once;
            this.set = set;
            this.lazySet(n);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.set.add(d);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.set.dispose();
            if (this.once.compareAndSet(false, true)) {
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void dispose() {
            this.set.dispose();
            this.once.set(true);
        }
        
        @Override
        public boolean isDisposed() {
            return this.set.isDisposed();
        }
    }
}
