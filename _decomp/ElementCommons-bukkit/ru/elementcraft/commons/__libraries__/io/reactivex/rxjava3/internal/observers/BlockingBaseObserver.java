// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.CountDownLatch;

public abstract class BlockingBaseObserver<T> extends CountDownLatch implements Observer<T>, Disposable
{
    T value;
    Throwable error;
    Disposable upstream;
    volatile boolean cancelled;
    
    public BlockingBaseObserver() {
        super(1);
    }
    
    @Override
    public final void onSubscribe(final Disposable d) {
        this.upstream = d;
        if (this.cancelled) {
            d.dispose();
        }
    }
    
    @Override
    public final void onComplete() {
        this.countDown();
    }
    
    @Override
    public final void dispose() {
        this.cancelled = true;
        final Disposable d = this.upstream;
        if (d != null) {
            d.dispose();
        }
    }
    
    @Override
    public final boolean isDisposed() {
        return this.cancelled;
    }
    
    public final T blockingGet() {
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
        final Throwable e = this.error;
        if (e != null) {
            throw ExceptionHelper.wrapOrThrow(e);
        }
        return this.value;
    }
}
