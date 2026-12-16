// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import java.util.concurrent.atomic.AtomicReference;

public final class AsyncProcessor<T> extends FlowableProcessor<T>
{
    static final AsyncSubscription[] EMPTY;
    static final AsyncSubscription[] TERMINATED;
    final AtomicReference<AsyncSubscription<T>[]> subscribers;
    Throwable error;
    T value;
    
    @CheckReturnValue
    @NonNull
    public static <T> AsyncProcessor<T> create() {
        return new AsyncProcessor<T>();
    }
    
    AsyncProcessor() {
        this.subscribers = new AtomicReference<AsyncSubscription<T>[]>(AsyncProcessor.EMPTY);
    }
    
    @Override
    public void onSubscribe(@NonNull final Subscription s) {
        if (this.subscribers.get() == AsyncProcessor.TERMINATED) {
            s.cancel();
            return;
        }
        s.request(Long.MAX_VALUE);
    }
    
    @Override
    public void onNext(@NonNull final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        if (this.subscribers.get() == AsyncProcessor.TERMINATED) {
            return;
        }
        this.value = t;
    }
    
    @Override
    public void onError(@NonNull final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (this.subscribers.get() == AsyncProcessor.TERMINATED) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.value = null;
        this.error = t;
        for (final AsyncSubscription<T> as : this.subscribers.getAndSet(AsyncProcessor.TERMINATED)) {
            as.onError(t);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.subscribers.get() == AsyncProcessor.TERMINATED) {
            return;
        }
        final T v = this.value;
        final AsyncSubscription<T>[] array = this.subscribers.getAndSet(AsyncProcessor.TERMINATED);
        if (v == null) {
            for (final AsyncSubscription<T> as : array) {
                as.onComplete();
            }
        }
        else {
            for (final AsyncSubscription<T> as : array) {
                as.complete(v);
            }
        }
    }
    
    @CheckReturnValue
    @Override
    public boolean hasSubscribers() {
        return this.subscribers.get().length != 0;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        return this.subscribers.get() == AsyncProcessor.TERMINATED && this.error != null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        return this.subscribers.get() == AsyncProcessor.TERMINATED && this.error == null;
    }
    
    @CheckReturnValue
    @Nullable
    @Override
    public Throwable getThrowable() {
        return (this.subscribers.get() == AsyncProcessor.TERMINATED) ? this.error : null;
    }
    
    @Override
    protected void subscribeActual(@NonNull final Subscriber<? super T> s) {
        final AsyncSubscription<T> as = new AsyncSubscription<T>(s, this);
        s.onSubscribe(as);
        if (this.add(as)) {
            if (as.isCancelled()) {
                this.remove(as);
            }
        }
        else {
            final Throwable ex = this.error;
            if (ex != null) {
                s.onError(ex);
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
    
    boolean add(final AsyncSubscription<T> ps) {
        while (true) {
            final AsyncSubscription<T>[] a = this.subscribers.get();
            if (a == AsyncProcessor.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final AsyncSubscription<T>[] b = new AsyncSubscription[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = ps;
            if (this.subscribers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final AsyncSubscription<T> ps) {
        while (true) {
            final AsyncSubscription<T>[] a = this.subscribers.get();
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
            AsyncSubscription<T>[] b;
            if (n == 1) {
                b = AsyncProcessor.EMPTY;
            }
            else {
                b = new AsyncSubscription[n - 1];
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
        return this.subscribers.get() == AsyncProcessor.TERMINATED && this.value != null;
    }
    
    @CheckReturnValue
    @Nullable
    public T getValue() {
        return (this.subscribers.get() == AsyncProcessor.TERMINATED) ? this.value : null;
    }
    
    static {
        EMPTY = new AsyncSubscription[0];
        TERMINATED = new AsyncSubscription[0];
    }
    
    static final class AsyncSubscription<T> extends DeferredScalarSubscription<T>
    {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncProcessor<T> parent;
        
        AsyncSubscription(final Subscriber<? super T> actual, final AsyncProcessor<T> parent) {
            super(actual);
            this.parent = parent;
        }
        
        @Override
        public void cancel() {
            if (super.tryCancel()) {
                this.parent.remove(this);
            }
        }
        
        void onComplete() {
            if (!this.isCancelled()) {
                this.downstream.onComplete();
            }
        }
        
        void onError(final Throwable t) {
            if (this.isCancelled()) {
                RxJavaPlugins.onError(t);
            }
            else {
                this.downstream.onError(t);
            }
        }
    }
}
