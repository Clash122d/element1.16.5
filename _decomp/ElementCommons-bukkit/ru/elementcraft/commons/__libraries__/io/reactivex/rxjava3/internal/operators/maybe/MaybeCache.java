// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeCache<T> extends Maybe<T> implements MaybeObserver<T>
{
    static final CacheDisposable[] EMPTY;
    static final CacheDisposable[] TERMINATED;
    final AtomicReference<MaybeSource<T>> source;
    final AtomicReference<CacheDisposable<T>[]> observers;
    T value;
    Throwable error;
    
    public MaybeCache(final MaybeSource<T> source) {
        this.source = new AtomicReference<MaybeSource<T>>(source);
        this.observers = new AtomicReference<CacheDisposable<T>[]>(MaybeCache.EMPTY);
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        final CacheDisposable<T> parent = new CacheDisposable<T>(observer, this);
        observer.onSubscribe(parent);
        if (!this.add(parent)) {
            if (!parent.isDisposed()) {
                final Throwable ex = this.error;
                if (ex != null) {
                    observer.onError(ex);
                }
                else {
                    final T v = this.value;
                    if (v != null) {
                        observer.onSuccess(v);
                    }
                    else {
                        observer.onComplete();
                    }
                }
            }
            return;
        }
        if (parent.isDisposed()) {
            this.remove(parent);
            return;
        }
        final MaybeSource<T> src = this.source.getAndSet(null);
        if (src != null) {
            src.subscribe(this);
        }
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
    }
    
    @Override
    public void onSuccess(final T value) {
        this.value = value;
        for (final CacheDisposable<T> inner : this.observers.getAndSet(MaybeCache.TERMINATED)) {
            if (!inner.isDisposed()) {
                inner.downstream.onSuccess(value);
            }
        }
    }
    
    @Override
    public void onError(final Throwable e) {
        this.error = e;
        for (final CacheDisposable<T> inner : this.observers.getAndSet(MaybeCache.TERMINATED)) {
            if (!inner.isDisposed()) {
                inner.downstream.onError(e);
            }
        }
    }
    
    @Override
    public void onComplete() {
        for (final CacheDisposable<T> inner : this.observers.getAndSet(MaybeCache.TERMINATED)) {
            if (!inner.isDisposed()) {
                inner.downstream.onComplete();
            }
        }
    }
    
    boolean add(final CacheDisposable<T> inner) {
        while (true) {
            final CacheDisposable<T>[] a = this.observers.get();
            if (a == MaybeCache.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final CacheDisposable<T>[] b = new CacheDisposable[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = inner;
            if (this.observers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final CacheDisposable<T> inner) {
        while (true) {
            final CacheDisposable<T>[] a = this.observers.get();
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
            CacheDisposable<T>[] b;
            if (n == 1) {
                b = MaybeCache.EMPTY;
            }
            else {
                b = new CacheDisposable[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (this.observers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    static {
        EMPTY = new CacheDisposable[0];
        TERMINATED = new CacheDisposable[0];
    }
    
    static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements Disposable
    {
        private static final long serialVersionUID = -5791853038359966195L;
        final MaybeObserver<? super T> downstream;
        
        CacheDisposable(final MaybeObserver<? super T> actual, final MaybeCache<T> parent) {
            super(parent);
            this.downstream = actual;
        }
        
        @Override
        public void dispose() {
            final MaybeCache<T> mc = this.getAndSet(null);
            if (mc != null) {
                mc.remove(this);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == null;
        }
    }
}
