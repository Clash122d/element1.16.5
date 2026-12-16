// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableSubject extends Completable implements CompletableObserver
{
    final AtomicReference<CompletableDisposable[]> observers;
    static final CompletableDisposable[] EMPTY;
    static final CompletableDisposable[] TERMINATED;
    final AtomicBoolean once;
    Throwable error;
    
    @CheckReturnValue
    @NonNull
    public static CompletableSubject create() {
        return new CompletableSubject();
    }
    
    CompletableSubject() {
        this.once = new AtomicBoolean();
        this.observers = new AtomicReference<CompletableDisposable[]>(CompletableSubject.EMPTY);
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (this.observers.get() == CompletableSubject.TERMINATED) {
            d.dispose();
        }
    }
    
    @Override
    public void onError(final Throwable e) {
        ExceptionHelper.nullCheck(e, "onError called with a null Throwable.");
        if (this.once.compareAndSet(false, true)) {
            this.error = e;
            for (final CompletableDisposable md : this.observers.getAndSet(CompletableSubject.TERMINATED)) {
                md.downstream.onError(e);
            }
        }
        else {
            RxJavaPlugins.onError(e);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.once.compareAndSet(false, true)) {
            for (final CompletableDisposable md : this.observers.getAndSet(CompletableSubject.TERMINATED)) {
                md.downstream.onComplete();
            }
        }
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        final CompletableDisposable md = new CompletableDisposable(observer, this);
        observer.onSubscribe(md);
        if (this.add(md)) {
            if (md.isDisposed()) {
                this.remove(md);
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
    
    boolean add(final CompletableDisposable inner) {
        while (true) {
            final CompletableDisposable[] a = this.observers.get();
            if (a == CompletableSubject.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final CompletableDisposable[] b = new CompletableDisposable[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = inner;
            if (this.observers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final CompletableDisposable inner) {
        while (true) {
            final CompletableDisposable[] a = this.observers.get();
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
            CompletableDisposable[] b;
            if (n == 1) {
                b = CompletableSubject.EMPTY;
            }
            else {
                b = new CompletableDisposable[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (this.observers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    @Nullable
    public Throwable getThrowable() {
        if (this.observers.get() == CompletableSubject.TERMINATED) {
            return this.error;
        }
        return null;
    }
    
    public boolean hasThrowable() {
        return this.observers.get() == CompletableSubject.TERMINATED && this.error != null;
    }
    
    public boolean hasComplete() {
        return this.observers.get() == CompletableSubject.TERMINATED && this.error == null;
    }
    
    public boolean hasObservers() {
        return this.observers.get().length != 0;
    }
    
    int observerCount() {
        return this.observers.get().length;
    }
    
    static {
        EMPTY = new CompletableDisposable[0];
        TERMINATED = new CompletableDisposable[0];
    }
    
    static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements Disposable
    {
        private static final long serialVersionUID = -7650903191002190468L;
        final CompletableObserver downstream;
        
        CompletableDisposable(final CompletableObserver actual, final CompletableSubject parent) {
            this.downstream = actual;
            this.lazySet(parent);
        }
        
        @Override
        public void dispose() {
            final CompletableSubject parent = this.getAndSet(null);
            if (parent != null) {
                parent.remove(this);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == null;
        }
    }
}
