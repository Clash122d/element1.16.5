// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.CountDownLatch;

public final class FutureSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T>, Future<T>, Subscription
{
    T value;
    Throwable error;
    final AtomicReference<Subscription> upstream;
    
    public FutureSubscriber() {
        super(1);
        this.upstream = new AtomicReference<Subscription>();
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        while (true) {
            final Subscription a = this.upstream.get();
            if (a == this || a == SubscriptionHelper.CANCELLED) {
                return false;
            }
            if (this.upstream.compareAndSet(a, SubscriptionHelper.CANCELLED)) {
                if (a != null) {
                    a.cancel();
                }
                this.countDown();
                return true;
            }
        }
    }
    
    @Override
    public boolean isCancelled() {
        return this.upstream.get() == SubscriptionHelper.CANCELLED;
    }
    
    @Override
    public boolean isDone() {
        return this.getCount() == 0L;
    }
    
    @Override
    public T get() throws InterruptedException, ExecutionException {
        if (this.getCount() != 0L) {
            BlockingHelper.verifyNonBlocking();
            this.await();
        }
        if (this.isCancelled()) {
            throw new CancellationException();
        }
        final Throwable ex = this.error;
        if (ex != null) {
            throw new ExecutionException(ex);
        }
        return this.value;
    }
    
    @Override
    public T get(final long timeout, @NonNull final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        if (this.getCount() != 0L) {
            BlockingHelper.verifyNonBlocking();
            if (!this.await(timeout, unit)) {
                throw new TimeoutException(ExceptionHelper.timeoutMessage(timeout, unit));
            }
        }
        if (this.isCancelled()) {
            throw new CancellationException();
        }
        final Throwable ex = this.error;
        if (ex != null) {
            throw new ExecutionException(ex);
        }
        return this.value;
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        SubscriptionHelper.setOnce(this.upstream, s, Long.MAX_VALUE);
    }
    
    @Override
    public void onNext(final T t) {
        if (this.value != null) {
            this.upstream.get().cancel();
            this.onError(new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.value = t;
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.error == null) {
            final Subscription a = this.upstream.get();
            if (a != this && a != SubscriptionHelper.CANCELLED && this.upstream.compareAndSet(a, this)) {
                this.error = t;
                this.countDown();
                return;
            }
        }
        RxJavaPlugins.onError(t);
    }
    
    @Override
    public void onComplete() {
        if (this.value == null) {
            this.onError(new NoSuchElementException("The source is empty"));
            return;
        }
        final Subscription a = this.upstream.get();
        if (a == this || a == SubscriptionHelper.CANCELLED) {
            return;
        }
        if (this.upstream.compareAndSet(a, this)) {
            this.countDown();
        }
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public void request(final long n) {
    }
}
