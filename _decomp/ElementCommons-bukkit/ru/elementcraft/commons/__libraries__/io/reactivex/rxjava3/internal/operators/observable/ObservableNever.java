// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableNever extends Observable<Object>
{
    public static final Observable<Object> INSTANCE;
    
    private ObservableNever() {
    }
    
    @Override
    protected void subscribeActual(final Observer<? super Object> o) {
        o.onSubscribe(EmptyDisposable.NEVER);
    }
    
    static {
        INSTANCE = new ObservableNever();
    }
}
