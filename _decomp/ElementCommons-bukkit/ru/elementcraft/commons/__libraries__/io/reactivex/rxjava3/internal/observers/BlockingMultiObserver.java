// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import java.util.concurrent.CountDownLatch;

public final class BlockingMultiObserver<T> extends CountDownLatch implements SingleObserver<T>, CompletableObserver, MaybeObserver<T>
{
    T value;
    Throwable error;
    Disposable upstream;
    volatile boolean cancelled;
    
    public BlockingMultiObserver() {
        super(1);
    }
    
    void dispose() {
        this.cancelled = true;
        final Disposable d = this.upstream;
        if (d != null) {
            d.dispose();
        }
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        this.upstream = d;
        if (this.cancelled) {
            d.dispose();
        }
    }
    
    @Override
    public void onSuccess(final T value) {
        this.value = value;
        this.countDown();
    }
    
    @Override
    public void onError(final Throwable e) {
        this.error = e;
        this.countDown();
    }
    
    @Override
    public void onComplete() {
        this.countDown();
    }
    
    public T blockingGet() {
        if (this.getCount() != 0L) {
            try {
                BlockingHelper.verifyNonBlocking();
                this.await();
            }
            catch (final InterruptedException ex) {
                this.dispose();
                throw ExceptionHelper.wrapOrThrow(ex);
            }
        }
        final Throwable ex2 = this.error;
        if (ex2 != null) {
            throw ExceptionHelper.wrapOrThrow(ex2);
        }
        return this.value;
    }
    
    public T blockingGet(final T defaultValue) {
        if (this.getCount() != 0L) {
            try {
                BlockingHelper.verifyNonBlocking();
                this.await();
            }
            catch (final InterruptedException ex) {
                this.dispose();
                throw ExceptionHelper.wrapOrThrow(ex);
            }
        }
        final Throwable ex2 = this.error;
        if (ex2 != null) {
            throw ExceptionHelper.wrapOrThrow(ex2);
        }
        final T v = this.value;
        return (v != null) ? v : defaultValue;
    }
    
    public boolean blockingAwait(final long timeout, final TimeUnit unit) {
        if (this.getCount() != 0L) {
            try {
                BlockingHelper.verifyNonBlocking();
                if (!this.await(timeout, unit)) {
                    this.dispose();
                    return false;
                }
            }
            catch (final InterruptedException ex) {
                this.dispose();
                throw ExceptionHelper.wrapOrThrow(ex);
            }
        }
        final Throwable ex2 = this.error;
        if (ex2 != null) {
            throw ExceptionHelper.wrapOrThrow(ex2);
        }
        return true;
    }
    
    public void blockingConsume(final Consumer<? super T> onSuccess, final Consumer<? super Throwable> onError, final Action onComplete) {
        try {
            if (this.getCount() != 0L) {
                try {
                    BlockingHelper.verifyNonBlocking();
                    this.await();
                }
                catch (final InterruptedException ex) {
                    this.dispose();
                    onError.accept(ex);
                    return;
                }
            }
            final Throwable ex2 = this.error;
            if (ex2 != null) {
                onError.accept(ex2);
                return;
            }
            final T v = this.value;
            if (v != null) {
                onSuccess.accept(v);
            }
            else {
                onComplete.run();
            }
        }
        catch (final Throwable t) {
            Exceptions.throwIfFatal(t);
            RxJavaPlugins.onError(t);
        }
    }
}
