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
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeSubject<T> extends Maybe<T> implements MaybeObserver<T>
{
    final AtomicReference<MaybeDisposable<T>[]> observers;
    static final MaybeDisposable[] EMPTY;
    static final MaybeDisposable[] TERMINATED;
    final AtomicBoolean once;
    T value;
    Throwable error;
    
    @CheckReturnValue
    @NonNull
    public static <T> MaybeSubject<T> create() {
        return new MaybeSubject<T>();
    }
    
    MaybeSubject() {
        this.once = new AtomicBoolean();
        this.observers = new AtomicReference<MaybeDisposable<T>[]>(MaybeSubject.EMPTY);
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (this.observers.get() == MaybeSubject.TERMINATED) {
            d.dispose();
        }
    }
    
    @Override
    public void onSuccess(final T value) {
        ExceptionHelper.nullCheck(value, "onSuccess called with a null value.");
        if (this.once.compareAndSet(false, true)) {
            this.value = value;
            for (final MaybeDisposable<T> md : this.observers.getAndSet(MaybeSubject.TERMINATED)) {
                md.downstream.onSuccess(value);
            }
        }
    }
    
    @Override
    public void onError(final Throwable e) {
        ExceptionHelper.nullCheck(e, "onError called with a null Throwable.");
        if (this.once.compareAndSet(false, true)) {
            this.error = e;
            for (final MaybeDisposable<T> md : this.observers.getAndSet(MaybeSubject.TERMINATED)) {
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
            for (final MaybeDisposable<T> md : this.observers.getAndSet(MaybeSubject.TERMINATED)) {
                md.downstream.onComplete();
            }
        }
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        final MaybeDisposable<T> md = new MaybeDisposable<T>(observer, this);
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
                final T v = this.value;
                if (v == null) {
                    observer.onComplete();
                }
                else {
                    observer.onSuccess(v);
                }
            }
        }
    }
    
    boolean add(final MaybeDisposable<T> inner) {
        while (true) {
            final MaybeDisposable<T>[] a = this.observers.get();
            if (a == MaybeSubject.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final MaybeDisposable<T>[] b = new MaybeDisposable[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = inner;
            if (this.observers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final MaybeDisposable<T> inner) {
        while (true) {
            final MaybeDisposable<T>[] a = this.observers.get();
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
            MaybeDisposable<T>[] b;
            if (n == 1) {
                b = MaybeSubject.EMPTY;
            }
            else {
                b = new MaybeDisposable[n - 1];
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
        if (this.observers.get() == MaybeSubject.TERMINATED) {
            return this.value;
        }
        return null;
    }
    
    public boolean hasValue() {
        return this.observers.get() == MaybeSubject.TERMINATED && this.value != null;
    }
    
    @Nullable
    public Throwable getThrowable() {
        if (this.observers.get() == MaybeSubject.TERMINATED) {
            return this.error;
        }
        return null;
    }
    
    public boolean hasThrowable() {
        return this.observers.get() == MaybeSubject.TERMINATED && this.error != null;
    }
    
    public boolean hasComplete() {
        return this.observers.get() == MaybeSubject.TERMINATED && this.value == null && this.error == null;
    }
    
    public boolean hasObservers() {
        return this.observers.get().length != 0;
    }
    
    int observerCount() {
        return this.observers.get().length;
    }
    
    static {
        EMPTY = new MaybeDisposable[0];
        TERMINATED = new MaybeDisposable[0];
    }
    
    static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements Disposable
    {
        private static final long serialVersionUID = -7650903191002190468L;
        final MaybeObserver<? super T> downstream;
        
        MaybeDisposable(final MaybeObserver<? super T> actual, final MaybeSubject<T> parent) {
            this.downstream = actual;
            this.lazySet(parent);
        }
        
        @Override
        public void dispose() {
            final MaybeSubject<T> parent = this.getAndSet(null);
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
