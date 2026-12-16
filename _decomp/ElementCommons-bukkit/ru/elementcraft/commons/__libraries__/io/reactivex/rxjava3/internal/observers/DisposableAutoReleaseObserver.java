// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public final class DisposableAutoReleaseObserver<T> extends AbstractDisposableAutoRelease implements Observer<T>
{
    private static final long serialVersionUID = 8924480688481408726L;
    final Consumer<? super T> onNext;
    
    public DisposableAutoReleaseObserver(final DisposableContainer composite, final Consumer<? super T> onNext, final Consumer<? super Throwable> onError, final Action onComplete) {
        super(composite, onError, onComplete);
        this.onNext = onNext;
    }
    
    @Override
    public void onNext(final T t) {
        if (this.get() != DisposableHelper.DISPOSED) {
            try {
                this.onNext.accept(t);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.get().dispose();
                this.onError(e);
            }
        }
    }
}
