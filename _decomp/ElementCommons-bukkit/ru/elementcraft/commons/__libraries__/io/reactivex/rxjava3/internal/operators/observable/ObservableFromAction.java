// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.CancellableQueueFuseable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableFromAction<T> extends Observable<T> implements Supplier<T>
{
    final Action action;
    
    public ObservableFromAction(final Action action) {
        this.action = action;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        final CancellableQueueFuseable<T> qs = new CancellableQueueFuseable<T>();
        observer.onSubscribe(qs);
        if (!qs.isDisposed()) {
            try {
                this.action.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                if (!qs.isDisposed()) {
                    observer.onError(ex);
                }
                else {
                    RxJavaPlugins.onError(ex);
                }
                return;
            }
            if (!qs.isDisposed()) {
                observer.onComplete();
            }
        }
    }
    
    @Override
    public T get() throws Throwable {
        this.action.run();
        return null;
    }
}
