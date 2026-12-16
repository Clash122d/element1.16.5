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
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleSubject<T> extends Single<T> implements SingleObserver<T>
{
    final AtomicReference<SingleDisposable<T>[]> observers;
    static final SingleDisposable[] EMPTY;
    static final SingleDisposable[] TERMINATED;
    final AtomicBoolean once;
    T value;
    Throwable error;
    
    @CheckReturnValue
    @NonNull
    public static <T> SingleSubject<T> create() {
        return new SingleSubject<T>();
    }
    
    SingleSubject() {
        this.once = new AtomicBoolean();
        this.observers = new AtomicReference<SingleDisposable<T>[]>(SingleSubject.EMPTY);
    }
    
    @Override
    public void onSubscribe(@NonNull final Disposable d) {
        if (this.observers.get() == SingleSubject.TERMINATED) {
            d.dispose();
        }
    }
    
    @Override
    public void onSuccess(@NonNull final T value) {
        ExceptionHelper.nullCheck(value, "onSuccess called with a null value.");
        if (this.once.compareAndSet(false, true)) {
            this.value = value;
            for (final SingleDisposable<T> md : this.observers.getAndSet(SingleSubject.TERMINATED)) {
                md.downstream.onSuccess(value);
            }
        }
    }
    
    @Override
    public void onError(@NonNull final Throwable e) {
        ExceptionHelper.nullCheck(e, "onError called with a null Throwable.");
        if (this.once.compareAndSet(false, true)) {
            this.error = e;
            for (final SingleDisposable<T> md : this.observers.getAndSet(SingleSubject.TERMINATED)) {
                md.downstream.onError(e);
            }
        }
        else {
            RxJavaPlugins.onError(e);
        }
    }
    
    @Override
    protected void subscribeActual(@NonNull final SingleObserver<? super T> observer) {
        final SingleDisposable<T> md = new SingleDisposable<T>(observer, this);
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
                observer.onSuccess(this.value);
            }
        }
    }
    
    boolean add(@NonNull final SingleDisposable<T> inner) {
        while (true) {
            final SingleDisposable<T>[] a = this.observers.get();
            if (a == SingleSubject.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final SingleDisposable<T>[] b = new SingleDisposable[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = inner;
            if (this.observers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(@NonNull final SingleDisposable<T> inner) {
        while (true) {
            final SingleDisposable<T>[] a = this.observers.get();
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
            SingleDisposable<T>[] b;
            if (n == 1) {
                b = SingleSubject.EMPTY;
            }
            else {
                b = new SingleDisposable[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (this.observers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    @Nullable
    public T getValue() {
        if (this.observers.get() == SingleSubject.TERMINATED) {
            return this.value;
        }
        return null;
    }
    
    public boolean hasValue() {
        return this.observers.get() == SingleSubject.TERMINATED && this.value != null;
    }
    
    @Nullable
    public Throwable getThrowable() {
        if (this.observers.get() == SingleSubject.TERMINATED) {
            return this.error;
        }
        return null;
    }
    
    public boolean hasThrowable() {
        return this.observers.get() == SingleSubject.TERMINATED && this.error != null;
    }
    
    public boolean hasObservers() {
        return this.observers.get().length != 0;
    }
    
    int observerCount() {
        return this.observers.get().length;
    }
    
    static {
        EMPTY = new SingleDisposable[0];
        TERMINATED = new SingleDisposable[0];
    }
    
    static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements Disposable
    {
        private static final long serialVersionUID = -7650903191002190468L;
        final SingleObserver<? super T> downstream;
        
        SingleDisposable(final SingleObserver<? super T> actual, final SingleSubject<T> parent) {
            this.downstream = actual;
            this.lazySet(parent);
        }
        
        @Override
        public void dispose() {
            final SingleSubject<T> parent = this.getAndSet(null);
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
