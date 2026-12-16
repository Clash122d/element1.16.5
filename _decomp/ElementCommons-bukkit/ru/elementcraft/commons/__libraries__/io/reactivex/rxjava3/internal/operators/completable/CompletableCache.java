// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableCache extends Completable implements CompletableObserver
{
    static final InnerCompletableCache[] EMPTY;
    static final InnerCompletableCache[] TERMINATED;
    final CompletableSource source;
    final AtomicReference<InnerCompletableCache[]> observers;
    final AtomicBoolean once;
    Throwable error;
    
    public CompletableCache(final CompletableSource source) {
        this.source = source;
        this.observers = new AtomicReference<InnerCompletableCache[]>(CompletableCache.EMPTY);
        this.once = new AtomicBoolean();
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        final InnerCompletableCache inner = new InnerCompletableCache(observer);
        observer.onSubscribe(inner);
        if (this.add(inner)) {
            if (inner.isDisposed()) {
                this.remove(inner);
            }
            if (this.once.compareAndSet(false, true)) {
                this.source.subscribe(this);
            }
        }
        else {
            final Throwable ex = this.error;
            if (ex != null) {
                observer.onError(ex);
            }
            else {
                observer.onComplete();
            }
        }
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
    }
    
    @Override
    public void onError(final Throwable e) {
        this.error = e;
        for (final InnerCompletableCache inner : this.observers.getAndSet(CompletableCache.TERMINATED)) {
            if (!inner.get()) {
                inner.downstream.onError(e);
            }
        }
    }
    
    @Override
    public void onComplete() {
        for (final InnerCompletableCache inner : this.observers.getAndSet(CompletableCache.TERMINATED)) {
            if (!inner.get()) {
                inner.downstream.onComplete();
            }
        }
    }
    
    boolean add(final InnerCompletableCache inner) {
        while (true) {
            final InnerCompletableCache[] a = this.observers.get();
            if (a == CompletableCache.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final InnerCompletableCache[] b = new InnerCompletableCache[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = inner;
            if (this.observers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final InnerCompletableCache inner) {
        while (true) {
            final InnerCompletableCache[] a = this.observers.get();
            final int n = a.length;
            if (n == 0) {
                return;
            }
            int j = -1;
            for (int i = 0; i < n; ++i) {
                if (a[i] == inner) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            InnerCompletableCache[] b;
            if (n == 1) {
                b = CompletableCache.EMPTY;
            }
            else {
                b = new InnerCompletableCache[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (this.observers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    static {
        EMPTY = new InnerCompletableCache[0];
        TERMINATED = new InnerCompletableCache[0];
    }
    
    final class InnerCompletableCache extends AtomicBoolean implements Disposable
    {
        private static final long serialVersionUID = 8943152917179642732L;
        final CompletableObserver downstream;
        
        InnerCompletableCache(final CompletableObserver downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public boolean isDisposed() {
            return this.get();
        }
        
        @Override
        public void dispose() {
            if (this.compareAndSet(false, true)) {
                CompletableCache.this.remove(this);
            }
        }
    }
}
