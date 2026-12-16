// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableFromUnsafeSource<T> extends Observable<T>
{
    final ObservableSource<T> source;
    
    public ObservableFromUnsafeSource(final ObservableSource<T> source) {
        this.source = source;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(observer);
    }
}
