// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ScalarSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableJust<T> extends Observable<T> implements ScalarSupplier<T>
{
    private final T value;
    
    public ObservableJust(final T value) {
        this.value = value;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        final ObservableScalarXMap.ScalarDisposable<T> sd = new ObservableScalarXMap.ScalarDisposable<T>(observer, this.value);
        observer.onSubscribe(sd);
        sd.run();
    }
    
    @Override
    public T get() {
        return this.value;
    }
}
