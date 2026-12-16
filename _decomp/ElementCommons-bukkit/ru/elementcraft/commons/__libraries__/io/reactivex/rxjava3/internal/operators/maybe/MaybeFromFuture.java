// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeFromFuture<T> extends Maybe<T>
{
    final Future<? extends T> future;
    final long timeout;
    final TimeUnit unit;
    
    public MaybeFromFuture(final Future<? extends T> future, final long timeout, final TimeUnit unit) {
        this.future = future;
        this.timeout = timeout;
        this.unit = unit;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        final Disposable d = Disposable.empty();
        observer.onSubscribe(d);
        if (!d.isDisposed()) {
            T v;
            try {
                if (this.timeout <= 0L) {
                    v = (T)this.future.get();
                }
                else {
                    v = (T)this.future.get(this.timeout, this.unit);
                }
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                if (ex instanceof ExecutionException) {
                    ex = ex.getCause();
                }
                Exceptions.throwIfFatal(ex);
                if (!d.isDisposed()) {
                    observer.onError(ex);
                }
                return;
            }
            if (!d.isDisposed()) {
                if (v == null) {
                    observer.onComplete();
                }
                else {
                    observer.onSuccess(v);
                }
            }
        }
    }
}
