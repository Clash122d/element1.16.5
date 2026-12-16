// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import java.util.concurrent.atomic.AtomicReference;

public final class AsyncSubject<T> extends Subject<T>
{
    static final AsyncDisposable[] EMPTY;
    static final AsyncDisposable[] TERMINATED;
    final AtomicReference<AsyncDisposable<T>[]> subscribers;
    Throwable error;
    T value;
    
    @CheckReturnValue
    @NonNull
    public static <T> AsyncSubject<T> create() {
        return new AsyncSubject<T>();
    }
    
    AsyncSubject() {
        this.subscribers = new AtomicReference<AsyncDisposable<T>[]>(AsyncSubject.EMPTY);
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (this.subscribers.get() == AsyncSubject.TERMINATED) {
            d.dispose();
        }
    }
    
    @Override
    public void onNext(final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        if (this.subscribers.get() == AsyncSubject.TERMINATED) {
            return;
        }
        this.value = t;
    }
    
    @Override
    public void onError(final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (this.subscribers.get() == AsyncSubject.TERMINATED) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.value = null;
        this.error = t;
        for (final AsyncDisposable<T> as : this.subscribers.getAndSet(AsyncSubject.TERMINATED)) {
            as.onError(t);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.subscribers.get() == AsyncSubject.TERMINATED) {
            return;
        }
        final T v = this.value;
        final AsyncDisposable<T>[] array = this.subscribers.getAndSet(AsyncSubject.TERMINATED);
        if (v == null) {
            for (final AsyncDisposable<T> as : array) {
                as.onComplete();
            }
        }
        else {
            for (final AsyncDisposable<T> as : array) {
                as.complete(v);
            }
        }
    }
    
    @CheckReturnValue
    @Override
    public boolean hasObservers() {
        return this.subscribers.get().length != 0;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        return this.subscribers.get() == AsyncSubject.TERMINATED && this.error != null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        return this.subscribers.get() == AsyncSubject.TERMINATED && this.error == null;
    }
    
    @CheckReturnValue
    @Override
    public Throwable getThrowable() {
        return (this.subscribers.get() == AsyncSubject.TERMINATED) ? this.error : null;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        final AsyncDisposable<T> as = new AsyncDisposable<T>(observer, this);
        observer.onSubscribe(as);
        if (this.add(as)) {
            if (as.isDisposed()) {
                this.remove(as);
            }
        }
        else {
            final Throwable ex = this.error;
            if (ex != null) {
                observer.onError(ex);
            }
            else {
                final T v = this.value;
                if (v != null) {
                    as.complete(v);
                }
                else {
                    as.onComplete();
                }
            }
        }
    }
    
    boolean add(final AsyncDisposable<T> ps) {
        while (true) {
            final AsyncDisposable<T>[] a = this.subscribers.get();
            if (a == AsyncSubject.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final AsyncDisposable<T>[] b = new AsyncDisposable[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = ps;
            if (this.subscribers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final AsyncDisposable<T> ps) {
        while (true) {
            final AsyncDisposable<T>[] a = this.subscribers.get();
            final int n = a.length;
            if (n == 0) {
                return;
            }
            int j = -1;
            for (int i = 0; i < n; ++i) {
                if (a[i] == ps) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            AsyncDisposable<T>[] b;
            if (n == 1) {
                b = AsyncSubject.EMPTY;
            }
            else {
                b = new AsyncDisposable[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (this.subscribers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    @CheckReturnValue
    public boolean hasValue() {
        return this.subscribers.get() == AsyncSubject.TERMINATED && this.value != null;
    }
    
    @CheckReturnValue
    @Nullable
    public T getValue() {
        return (this.subscribers.get() == AsyncSubject.TERMINATED) ? this.value : null;
    }
    
    static {
        EMPTY = new AsyncDisposable[0];
        TERMINATED = new AsyncDisposable[0];
    }
    
    static final class AsyncDisposable<T> extends DeferredScalarDisposable<T>
    {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncSubject<T> parent;
        
        AsyncDisposable(final Observer<? super T> actual, final AsyncSubject<T> parent) {
            super(actual);
            this.parent = parent;
        }
        
        @Override
        public void dispose() {
            if (super.tryDispose()) {
                this.parent.remove(this);
            }
        }
        
        void onComplete() {
            if (!this.isDisposed()) {
                this.downstream.onComplete();
            }
        }
        
        void onError(final Throwable t) {
            if (this.isDisposed()) {
                RxJavaPlugins.onError(t);
            }
            else {
                this.downstream.onError(t);
            }
        }
    }
}
