// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleCache<T> extends Single<T> implements SingleObserver<T>
{
    static final CacheDisposable[] EMPTY;
    static final CacheDisposable[] TERMINATED;
    final SingleSource<? extends T> source;
    final AtomicInteger wip;
    final AtomicReference<CacheDisposable<T>[]> observers;
    T value;
    Throwable error;
    
    public SingleCache(final SingleSource<? extends T> source) {
        this.source = source;
        this.wip = new AtomicInteger();
        this.observers = new AtomicReference<CacheDisposable<T>[]>(SingleCache.EMPTY);
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        final CacheDisposable<T> d = new CacheDisposable<T>(observer, this);
        observer.onSubscribe(d);
        if (this.add(d)) {
            if (d.isDisposed()) {
                this.remove(d);
            }
            if (this.wip.getAndIncrement() == 0) {
                this.source.subscribe(this);
            }
            return;
        }
        final Throwable ex = this.error;
        if (ex != null) {
            observer.onError(ex);
        }
        else {
            observer.onSuccess(this.value);
        }
    }
    
    boolean add(final CacheDisposable<T> observer) {
        while (true) {
            final CacheDisposable<T>[] a = this.observers.get();
            if (a == SingleCache.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final CacheDisposable<T>[] b = new CacheDisposable[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = observer;
            if (this.observers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final CacheDisposable<T> observer) {
        while (true) {
            final CacheDisposable<T>[] a = this.observers.get();
            final int n = a.length;
            if (n == 0) {
                return;
            }
            int j = -1;
            for (int i = 0; i < n; ++i) {
                if (a[i] == observer) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            CacheDisposable<T>[] b;
            if (n == 1) {
                b = SingleCache.EMPTY;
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
    
    @Override
    public void onSubscribe(final Disposable d) {
    }
    
    @Override
    public void onSuccess(final T value) {
        this.value = value;
        for (final CacheDisposable<T> d : this.observers.getAndSet(SingleCache.TERMINATED)) {
            if (!d.isDisposed()) {
                d.downstream.onSuccess(value);
            }
        }
    }
    
    @Override
    public void onError(final Throwable e) {
        this.error = e;
        for (final CacheDisposable<T> d : this.observers.getAndSet(SingleCache.TERMINATED)) {
            if (!d.isDisposed()) {
                d.downstream.onError(e);
            }
        }
    }
    
    static {
        EMPTY = new CacheDisposable[0];
        TERMINATED = new CacheDisposable[0];
    }
    
    static final class CacheDisposable<T> extends AtomicBoolean implements Disposable
    {
        private static final long serialVersionUID = 7514387411091976596L;
        final SingleObserver<? super T> downstream;
        final SingleCache<T> parent;
        
        CacheDisposable(final SingleObserver<? super T> actual, final SingleCache<T> parent) {
            this.downstream = actual;
            this.parent = parent;
        }
        
        @Override
        public boolean isDisposed() {
            return this.get();
        }
        
        @Override
        public void dispose() {
            if (this.compareAndSet(false, true)) {
                this.parent.remove(this);
            }
        }
    }
}
