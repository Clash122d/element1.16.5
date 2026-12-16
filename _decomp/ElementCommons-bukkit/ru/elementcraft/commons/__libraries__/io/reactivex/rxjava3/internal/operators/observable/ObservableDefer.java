// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableDefer<T> extends Observable<T>
{
    final Supplier<? extends ObservableSource<? extends T>> supplier;
    
    public ObservableDefer(final Supplier<? extends ObservableSource<? extends T>> supplier) {
        this.supplier = supplier;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        ObservableSource<? extends T> pub;
        try {
            pub = Objects.requireNonNull((ObservableSource<? extends T>)this.supplier.get(), "The supplier returned a null ObservableSource");
        }
        catch (final Throwable t) {
            Exceptions.throwIfFatal(t);
            EmptyDisposable.error(t, observer);
            return;
        }
        pub.subscribe(observer);
    }
}
