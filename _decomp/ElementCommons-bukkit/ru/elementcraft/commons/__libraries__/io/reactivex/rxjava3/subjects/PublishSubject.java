// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects;

import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import java.util.concurrent.atomic.AtomicReference;

public final class PublishSubject<T> extends Subject<T>
{
    static final PublishDisposable[] TERMINATED;
    static final PublishDisposable[] EMPTY;
    final AtomicReference<PublishDisposable<T>[]> subscribers;
    Throwable error;
    
    @CheckReturnValue
    @NonNull
    public static <T> PublishSubject<T> create() {
        return new PublishSubject<T>();
    }
    
    PublishSubject() {
        this.subscribers = new AtomicReference<PublishDisposable<T>[]>(PublishSubject.EMPTY);
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> t) {
        final PublishDisposable<T> ps = new PublishDisposable<T>(t, this);
        t.onSubscribe(ps);
        if (this.add(ps)) {
            if (ps.isDisposed()) {
                this.remove(ps);
            }
        }
        else {
            final Throwable ex = this.error;
            if (ex != null) {
                t.onError(ex);
            }
            else {
                t.onComplete();
            }
        }
    }
    
    boolean add(final PublishDisposable<T> ps) {
        while (true) {
            final PublishDisposable<T>[] a = this.subscribers.get();
            if (a == PublishSubject.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final PublishDisposable<T>[] b = new PublishDisposable[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = ps;
            if (this.subscribers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final PublishDisposable<T> ps) {
        while (true) {
            final PublishDisposable<T>[] a = this.subscribers.get();
            if (a == PublishSubject.TERMINATED || a == PublishSubject.EMPTY) {
                return;
            }
            final int n = a.length;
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
            PublishDisposable<T>[] b;
            if (n == 1) {
                b = PublishSubject.EMPTY;
            }
            else {
                b = new PublishDisposable[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (this.subscribers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (this.subscribers.get() == PublishSubject.TERMINATED) {
            d.dispose();
        }
    }
    
    @Override
    public void onNext(final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        for (final PublishDisposable<T> pd : this.subscribers.get()) {
            pd.onNext(t);
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (this.subscribers.get() == PublishSubject.TERMINATED) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.error = t;
        for (final PublishDisposable<T> pd : this.subscribers.getAndSet(PublishSubject.TERMINATED)) {
            pd.onError(t);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.subscribers.get() == PublishSubject.TERMINATED) {
            return;
        }
        for (final PublishDisposable<T> pd : this.subscribers.getAndSet(PublishSubject.TERMINATED)) {
            pd.onComplete();
        }
    }
    
    @CheckReturnValue
    @Override
    public boolean hasObservers() {
        return this.subscribers.get().length != 0;
    }
    
    @CheckReturnValue
    @Nullable
    @Override
    public Throwable getThrowable() {
        if (this.subscribers.get() == PublishSubject.TERMINATED) {
            return this.error;
        }
        return null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        return this.subscribers.get() == PublishSubject.TERMINATED && this.error != null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        return this.subscribers.get() == PublishSubject.TERMINATED && this.error == null;
    }
    
    static {
        TERMINATED = new PublishDisposable[0];
        EMPTY = new PublishDisposable[0];
    }
    
    static final class PublishDisposable<T> extends AtomicBoolean implements Disposable
    {
        private static final long serialVersionUID = 3562861878281475070L;
        final Observer<? super T> downstream;
        final PublishSubject<T> parent;
        
        PublishDisposable(final Observer<? super T> actual, final PublishSubject<T> parent) {
            this.downstream = actual;
            this.parent = parent;
        }
        
        public void onNext(final T t) {
            if (!this.get()) {
                this.downstream.onNext(t);
            }
        }
        
        public void onError(final Throwable t) {
            if (this.get()) {
                RxJavaPlugins.onError(t);
            }
            else {
                this.downstream.onError(t);
            }
        }
        
        public void onComplete() {
            if (!this.get()) {
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void dispose() {
            if (this.compareAndSet(false, true)) {
                this.parent.remove(this);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.get();
        }
    }
}
