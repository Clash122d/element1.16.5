// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;

public final class SafeSingleObserver<T> implements SingleObserver<T>
{
    final SingleObserver<? super T> downstream;
    boolean onSubscribeFailed;
    
    public SafeSingleObserver(final SingleObserver<? super T> downstream) {
        this.downstream = downstream;
    }
    
    @Override
    public void onSubscribe(@NonNull final Disposable d) {
        try {
            this.downstream.onSubscribe(d);
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            this.onSubscribeFailed = true;
            d.dispose();
            RxJavaPlugins.onError(ex);
        }
    }
    
    @Override
    public void onSuccess(@NonNull final T t) {
        if (!this.onSubscribeFailed) {
            try {
                this.downstream.onSuccess(t);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
        }
    }
    
    @Override
    public void onError(@NonNull final Throwable e) {
        if (this.onSubscribeFailed) {
            RxJavaPlugins.onError(e);
        }
        else {
            try {
                this.downstream.onError(e);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(new CompositeException(new Throwable[] { e, ex }));
            }
        }
    }
}
