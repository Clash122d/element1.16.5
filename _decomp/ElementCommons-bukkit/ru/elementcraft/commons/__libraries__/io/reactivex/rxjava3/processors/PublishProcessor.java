// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import java.util.concurrent.atomic.AtomicReference;

public final class PublishProcessor<T> extends FlowableProcessor<T>
{
    static final PublishSubscription[] TERMINATED;
    static final PublishSubscription[] EMPTY;
    final AtomicReference<PublishSubscription<T>[]> subscribers;
    Throwable error;
    
    @CheckReturnValue
    @NonNull
    public static <T> PublishProcessor<T> create() {
        return new PublishProcessor<T>();
    }
    
    PublishProcessor() {
        this.subscribers = new AtomicReference<PublishSubscription<T>[]>(PublishProcessor.EMPTY);
    }
    
    @Override
    protected void subscribeActual(@NonNull final Subscriber<? super T> t) {
        final PublishSubscription<T> ps = new PublishSubscription<T>(t, this);
        t.onSubscribe(ps);
        if (this.add(ps)) {
            if (ps.isCancelled()) {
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
    
    boolean add(final PublishSubscription<T> ps) {
        while (true) {
            final PublishSubscription<T>[] a = this.subscribers.get();
            if (a == PublishProcessor.TERMINATED) {
                return false;
            }
            final int n = a.length;
            final PublishSubscription<T>[] b = new PublishSubscription[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = ps;
            if (this.subscribers.compareAndSet(a, b)) {
                return true;
            }
        }
    }
    
    void remove(final PublishSubscription<T> ps) {
        while (true) {
            final PublishSubscription<T>[] a = this.subscribers.get();
            if (a == PublishProcessor.TERMINATED || a == PublishProcessor.EMPTY) {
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
            PublishSubscription<T>[] b;
            if (n == 1) {
                b = PublishProcessor.EMPTY;
            }
            else {
                b = new PublishSubscription[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (this.subscribers.compareAndSet(a, b)) {
                return;
            }
        }
    }
    
    @Override
    public void onSubscribe(@NonNull final Subscription s) {
        if (this.subscribers.get() == PublishProcessor.TERMINATED) {
            s.cancel();
            return;
        }
        s.request(Long.MAX_VALUE);
    }
    
    @Override
    public void onNext(@NonNull final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        for (final PublishSubscription<T> s : this.subscribers.get()) {
            s.onNext(t);
        }
    }
    
    @Override
    public void onError(@NonNull final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (this.subscribers.get() == PublishProcessor.TERMINATED) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.error = t;
        for (final PublishSubscription<T> s : this.subscribers.getAndSet(PublishProcessor.TERMINATED)) {
            s.onError(t);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.subscribers.get() == PublishProcessor.TERMINATED) {
            return;
        }
        for (final PublishSubscription<T> s : this.subscribers.getAndSet(PublishProcessor.TERMINATED)) {
            s.onComplete();
        }
    }
    
    @CheckReturnValue
    public boolean offer(@NonNull final T t) {
        ExceptionHelper.nullCheck(t, "offer called with a null value.");
        final PublishSubscription[] array2;
        final PublishSubscription<T>[] array = array2 = this.subscribers.get();
        for (final PublishSubscription<T> s : array2) {
            if (s.isFull()) {
                return false;
            }
        }
        for (final PublishSubscription<T> s : array) {
            s.onNext(t);
        }
        return true;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasSubscribers() {
        return this.subscribers.get().length != 0;
    }
    
    @CheckReturnValue
    @Nullable
    @Override
    public Throwable getThrowable() {
        if (this.subscribers.get() == PublishProcessor.TERMINATED) {
            return this.error;
        }
        return null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        return this.subscribers.get() == PublishProcessor.TERMINATED && this.error != null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        return this.subscribers.get() == PublishProcessor.TERMINATED && this.error == null;
    }
    
    static {
        TERMINATED = new PublishSubscription[0];
        EMPTY = new PublishSubscription[0];
    }
    
    static final class PublishSubscription<T> extends AtomicLong implements Subscription
    {
        private static final long serialVersionUID = 3562861878281475070L;
        final Subscriber<? super T> downstream;
        final PublishProcessor<T> parent;
        
        PublishSubscription(final Subscriber<? super T> actual, final PublishProcessor<T> parent) {
            this.downstream = actual;
            this.parent = parent;
        }
        
        public void onNext(final T t) {
            final long r = this.get();
            if (r == Long.MIN_VALUE) {
                return;
            }
            if (r != 0L) {
                this.downstream.onNext(t);
                BackpressureHelper.producedCancel(this, 1L);
            }
            else {
                this.cancel();
                this.downstream.onError(MissingBackpressureException.createDefault());
            }
        }
        
        public void onError(final Throwable t) {
            if (this.get() != Long.MIN_VALUE) {
                this.downstream.onError(t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        public void onComplete() {
            if (this.get() != Long.MIN_VALUE) {
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.addCancel(this, n);
            }
        }
        
        @Override
        public void cancel() {
            if (this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
            }
        }
        
        public boolean isCancelled() {
            return this.get() == Long.MIN_VALUE;
        }
        
        boolean isFull() {
            return this.get() == 0L;
        }
    }
}
