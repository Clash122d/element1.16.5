// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import java.util.concurrent.CountDownLatch;

public final class BlockingDisposableMultiObserver<T> extends CountDownLatch implements MaybeObserver<T>, SingleObserver<T>, CompletableObserver, Disposable
{
    T value;
    Throwable error;
    final SequentialDisposable upstream;
    
    public BlockingDisposableMultiObserver() {
        super(1);
        this.upstream = new SequentialDisposable();
    }
    
    @Override
    public void dispose() {
        this.upstream.dispose();
        this.countDown();
    }
    
    @Override
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }
    
    @Override
    public void onSubscribe(@NonNull final Disposable d) {
        DisposableHelper.setOnce(this.upstream, d);
    }
    
    @Override
    public void onSuccess(@NonNull final T t) {
        this.value = t;
        this.upstream.lazySet(Disposable.disposed());
        this.countDown();
    }
    
    @Override
    public void onError(@NonNull final Throwable e) {
        this.error = e;
        this.upstream.lazySet(Disposable.disposed());
        this.countDown();
    }
    
    @Override
    public void onComplete() {
        this.upstream.lazySet(Disposable.disposed());
        this.countDown();
    }
    
    public void blockingConsume(final CompletableObserver observer) {
        if (this.getCount() != 0L) {
            try {
                BlockingHelper.verifyNonBlocking();
                this.await();
            }
            catch (final InterruptedException ex) {
                this.dispose();
                observer.onError(ex);
                return;
            }
        }
        if (this.isDisposed()) {
            return;
        }
        final Throwable ex2 = this.error;
        if (ex2 != null) {
            observer.onError(ex2);
        }
        else {
            observer.onComplete();
        }
    }
    
    public void blockingConsume(final SingleObserver<? super T> observer) {
        if (this.getCount() != 0L) {
            try {
                BlockingHelper.verifyNonBlocking();
                this.await();
            }
            catch (final InterruptedException ex) {
                this.dispose();
                observer.onError(ex);
                return;
            }
        }
        if (this.isDisposed()) {
            return;
        }
        final Throwable ex2 = this.error;
        if (ex2 != null) {
            observer.onError(ex2);
        }
        else {
            observer.onSuccess(this.value);
        }
    }
    
    public void blockingConsume(final MaybeObserver<? super T> observer) {
        if (this.getCount() != 0L) {
            try {
                BlockingHelper.verifyNonBlocking();
                this.await();
            }
            catch (final InterruptedException ex) {
                this.dispose();
                observer.onError(ex);
                return;
            }
        }
        if (this.isDisposed()) {
            return;
        }
        final Throwable ex2 = this.error;
        if (ex2 != null) {
            observer.onError(ex2);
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
