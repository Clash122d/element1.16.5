// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ScalarSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableEmpty extends Observable<Object> implements ScalarSupplier<Object>
{
    public static final Observable<Object> INSTANCE;
    
    private ObservableEmpty() {
    }
    
    @Override
    protected void subscribeActual(final Observer<? super Object> o) {
        EmptyDisposable.complete(o);
    }
    
    @Override
    public Object get() {
        return null;
    }
    
    static {
        INSTANCE = new ObservableEmpty();
    }
}
