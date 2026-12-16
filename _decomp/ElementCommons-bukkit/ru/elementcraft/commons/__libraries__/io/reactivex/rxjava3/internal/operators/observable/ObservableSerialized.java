// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableSerialized<T> extends AbstractObservableWithUpstream<T, T>
{
    public ObservableSerialized(final Observable<T> upstream) {
        super(upstream);
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new SerializedObserver<Object>((Observer<? super T>)observer));
    }
}
