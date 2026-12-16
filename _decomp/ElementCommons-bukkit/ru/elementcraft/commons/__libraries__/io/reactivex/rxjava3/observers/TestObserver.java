// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public class TestObserver<T> extends BaseTestConsumer<T, TestObserver<T>> implements Observer<T>, Disposable, MaybeObserver<T>, SingleObserver<T>, CompletableObserver
{
    private final Observer<? super T> downstream;
    private final AtomicReference<Disposable> upstream;
    
    @NonNull
    public static <T> TestObserver<T> create() {
        return new TestObserver<T>();
    }
    
    @NonNull
    public static <T> TestObserver<T> create(@NonNull final Observer<? super T> delegate) {
        return new TestObserver<T>(delegate);
    }
    
    public TestObserver() {
        this(EmptyObserver.INSTANCE);
    }
    
    public TestObserver(@NonNull final Observer<? super T> downstream) {
        this.upstream = new AtomicReference<Disposable>();
        this.downstream = downstream;
    }
    
    @Override
    public void onSubscribe(@NonNull final Disposable d) {
        this.lastThread = Thread.currentThread();
        if (d == null) {
            this.errors.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!this.upstream.compareAndSet(null, d)) {
            d.dispose();
            if (this.upstream.get() != DisposableHelper.DISPOSED) {
                this.errors.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + d));
            }
            return;
        }
        this.downstream.onSubscribe(d);
    }
    
    @Override
    public void onNext(@NonNull final T t) {
        if (!this.checkSubscriptionOnce) {
            this.checkSubscriptionOnce = true;
            if (this.upstream.get() == null) {
                this.errors.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.lastThread = Thread.currentThread();
        this.values.add((T)t);
        if (t == null) {
            this.errors.add(new NullPointerException("onNext received a null value"));
        }
        this.downstream.onNext(t);
    }
    
    @Override
    public void onError(@NonNull final Throwable t) {
        if (!this.checkSubscriptionOnce) {
            this.checkSubscriptionOnce = true;
            if (this.upstream.get() == null) {
                this.errors.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.lastThread = Thread.currentThread();
            if (t == null) {
                this.errors.add(new NullPointerException("onError received a null Throwable"));
            }
            else {
                this.errors.add(t);
            }
            this.downstream.onError(t);
        }
        finally {
            this.done.countDown();
        }
    }
    
    @Override
    public void onComplete() {
        if (!this.checkSubscriptionOnce) {
            this.checkSubscriptionOnce = true;
            if (this.upstream.get() == null) {
                this.errors.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.lastThread = Thread.currentThread();
            ++this.completions;
            this.downstream.onComplete();
        }
        finally {
            this.done.countDown();
        }
    }
    
    @Override
    public final void dispose() {
        DisposableHelper.dispose(this.upstream);
    }
    
    @Override
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }
    
    public final boolean hasSubscription() {
        return this.upstream.get() != null;
    }
    
    @NonNull
    @Override
    protected final TestObserver<T> assertSubscribed() {
        if (this.upstream.get() == null) {
            throw this.fail("Not subscribed!");
        }
        return this;
    }
    
    @Override
    public void onSuccess(@NonNull final T value) {
        this.onNext(value);
        this.onComplete();
    }
    
    enum EmptyObserver implements Observer<Object>
    {
        INSTANCE;
        
        @Override
        public void onSubscribe(final Disposable d) {
        }
        
        @Override
        public void onNext(final Object t) {
        }
        
        @Override
        public void onError(final Throwable t) {
        }
        
        @Override
        public void onComplete() {
        }
    }
}
