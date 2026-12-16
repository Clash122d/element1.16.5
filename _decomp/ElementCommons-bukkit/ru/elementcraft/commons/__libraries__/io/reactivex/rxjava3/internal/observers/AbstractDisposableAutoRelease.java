// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.LambdaConsumerIntrospection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

abstract class AbstractDisposableAutoRelease extends AtomicReference<Disposable> implements Disposable, LambdaConsumerIntrospection
{
    private static final long serialVersionUID = 8924480688481408726L;
    final AtomicReference<DisposableContainer> composite;
    final Consumer<? super Throwable> onError;
    final Action onComplete;
    
    AbstractDisposableAutoRelease(final DisposableContainer composite, final Consumer<? super Throwable> onError, final Action onComplete) {
        this.onError = onError;
        this.onComplete = onComplete;
        this.composite = new AtomicReference<DisposableContainer>(composite);
    }
    
    public final void onError(final Throwable t) {
        if (this.get() != DisposableHelper.DISPOSED) {
            ((AtomicReference<DisposableHelper>)this).lazySet(DisposableHelper.DISPOSED);
            try {
                this.onError.accept(t);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(new CompositeException(new Throwable[] { t, e }));
            }
        }
        else {
            RxJavaPlugins.onError(t);
        }
        this.removeSelf();
    }
    
    public final void onComplete() {
        if (this.get() != DisposableHelper.DISPOSED) {
            ((AtomicReference<DisposableHelper>)this).lazySet(DisposableHelper.DISPOSED);
            try {
                this.onComplete.run();
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(e);
            }
        }
        this.removeSelf();
    }
    
    @Override
    public final void dispose() {
        DisposableHelper.dispose(this);
        this.removeSelf();
    }
    
    final void removeSelf() {
        final DisposableContainer c = this.composite.getAndSet(null);
        if (c != null) {
            c.delete(this);
        }
    }
    
    @Override
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.get());
    }
    
    public final void onSubscribe(final Disposable d) {
        DisposableHelper.setOnce(this, d);
    }
    
    @Override
    public final boolean hasCustomOnError() {
        return this.onError != Functions.ON_ERROR_MISSING;
    }
}
