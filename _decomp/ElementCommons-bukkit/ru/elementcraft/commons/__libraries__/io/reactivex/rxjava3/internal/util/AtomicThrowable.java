// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Emitter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

public final class AtomicThrowable extends AtomicReference<Throwable>
{
    private static final long serialVersionUID = 3949248817947090603L;
    
    public boolean tryAddThrowable(final Throwable t) {
        return ExceptionHelper.addThrowable(this, t);
    }
    
    public boolean tryAddThrowableOrReport(final Throwable t) {
        if (this.tryAddThrowable(t)) {
            return true;
        }
        RxJavaPlugins.onError(t);
        return false;
    }
    
    public Throwable terminate() {
        return ExceptionHelper.terminate(this);
    }
    
    public boolean isTerminated() {
        return this.get() == ExceptionHelper.TERMINATED;
    }
    
    public void tryTerminateAndReport() {
        final Throwable ex = this.terminate();
        if (ex != null && ex != ExceptionHelper.TERMINATED) {
            RxJavaPlugins.onError(ex);
        }
    }
    
    public void tryTerminateConsumer(final Subscriber<?> consumer) {
        final Throwable ex = this.terminate();
        if (ex == null) {
            consumer.onComplete();
        }
        else if (ex != ExceptionHelper.TERMINATED) {
            consumer.onError(ex);
        }
    }
    
    public void tryTerminateConsumer(final Observer<?> consumer) {
        final Throwable ex = this.terminate();
        if (ex == null) {
            consumer.onComplete();
        }
        else if (ex != ExceptionHelper.TERMINATED) {
            consumer.onError(ex);
        }
    }
    
    public void tryTerminateConsumer(final MaybeObserver<?> consumer) {
        final Throwable ex = this.terminate();
        if (ex == null) {
            consumer.onComplete();
        }
        else if (ex != ExceptionHelper.TERMINATED) {
            consumer.onError(ex);
        }
    }
    
    public void tryTerminateConsumer(final SingleObserver<?> consumer) {
        final Throwable ex = this.terminate();
        if (ex != null && ex != ExceptionHelper.TERMINATED) {
            consumer.onError(ex);
        }
    }
    
    public void tryTerminateConsumer(final CompletableObserver consumer) {
        final Throwable ex = this.terminate();
        if (ex == null) {
            consumer.onComplete();
        }
        else if (ex != ExceptionHelper.TERMINATED) {
            consumer.onError(ex);
        }
    }
    
    public void tryTerminateConsumer(final Emitter<?> consumer) {
        final Throwable ex = this.terminate();
        if (ex == null) {
            consumer.onComplete();
        }
        else if (ex != ExceptionHelper.TERMINATED) {
            consumer.onError(ex);
        }
    }
}
