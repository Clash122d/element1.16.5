// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.LambdaConsumerIntrospection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class CallbackCompletableObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, LambdaConsumerIntrospection
{
    private static final long serialVersionUID = -4361286194466301354L;
    final Consumer<? super Throwable> onError;
    final Action onComplete;
    
    public CallbackCompletableObserver(final Consumer<? super Throwable> onError, final Action onComplete) {
        this.onError = onError;
        this.onComplete = onComplete;
    }
    
    @Override
    public void onComplete() {
        try {
            this.onComplete.run();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            RxJavaPlugins.onError(ex);
        }
        ((AtomicReference<DisposableHelper>)this).lazySet(DisposableHelper.DISPOSED);
    }
    
    @Override
    public void onError(final Throwable e) {
        try {
            this.onError.accept(e);
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            RxJavaPlugins.onError(ex);
        }
        ((AtomicReference<DisposableHelper>)this).lazySet(DisposableHelper.DISPOSED);
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        DisposableHelper.setOnce(this, d);
    }
    
    @Override
    public void dispose() {
        DisposableHelper.dispose(this);
    }
    
    @Override
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }
    
    @Override
    public boolean hasCustomOnError() {
        return this.onError != Functions.ON_ERROR_MISSING;
    }
}
