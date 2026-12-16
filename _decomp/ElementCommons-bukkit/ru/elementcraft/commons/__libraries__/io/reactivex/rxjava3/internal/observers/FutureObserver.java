// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.CountDownLatch;

public final class FutureObserver<T> extends CountDownLatch implements Observer<T>, Future<T>, Disposable
{
    T value;
    Throwable error;
    final AtomicReference<Disposable> upstream;
    
    public FutureObserver() {
        super(1);
        this.upstream = new AtomicReference<Disposable>();
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        while (true) {
            final Disposable a = this.upstream.get();
            if (a == this || a == DisposableHelper.DISPOSED) {
                return false;
            }
            if (this.upstream.compareAndSet(a, DisposableHelper.DISPOSED)) {
                if (a != null) {
                    a.dispose();
                }
                this.countDown();
                return true;
            }
        }
    }
    
    @Override
    public boolean isCancelled() {
        return DisposableHelper.isDisposed(this.upstream.get());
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
    public void onSubscribe(final Disposable d) {
        DisposableHelper.setOnce(this.upstream, d);
    }
    
    @Override
    public void onNext(final T t) {
        if (this.value != null) {
            this.upstream.get().dispose();
            this.onError(new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.value = t;
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.error == null) {
            final Disposable a = this.upstream.get();
            if (a != this && a != DisposableHelper.DISPOSED && this.upstream.compareAndSet(a, this)) {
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
        final Disposable a = this.upstream.get();
        if (a == this || a == DisposableHelper.DISPOSED) {
            return;
        }
        if (this.upstream.compareAndSet(a, this)) {
            this.countDown();
        }
    }
    
    @Override
    public void dispose() {
    }
    
    @Override
    public boolean isDisposed() {
        return this.isDone();
    }
}
