// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableConcatArray extends Completable
{
    final CompletableSource[] sources;
    
    public CompletableConcatArray(final CompletableSource[] sources) {
        this.sources = sources;
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        final ConcatInnerObserver inner = new ConcatInnerObserver(observer, this.sources);
        observer.onSubscribe(inner.sd);
        inner.next();
    }
    
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver
    {
        private static final long serialVersionUID = -7965400327305809232L;
        final CompletableObserver downstream;
        final CompletableSource[] sources;
        int index;
        final SequentialDisposable sd;
        
        ConcatInnerObserver(final CompletableObserver actual, final CompletableSource[] sources) {
            this.downstream = actual;
            this.sources = sources;
            this.sd = new SequentialDisposable();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.sd.replace(d);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.next();
        }
        
        void next() {
            if (this.sd.isDisposed()) {
                return;
            }
            if (this.getAndIncrement() != 0) {
                return;
            }
            final CompletableSource[] a = this.sources;
            while (!this.sd.isDisposed()) {
                final int idx = this.index++;
                if (idx == a.length) {
                    this.downstream.onComplete();
                    return;
                }
                a[idx].subscribe(this);
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }
}
