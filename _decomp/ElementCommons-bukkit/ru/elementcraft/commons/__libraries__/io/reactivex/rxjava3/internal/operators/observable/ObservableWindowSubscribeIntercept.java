// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.Subject;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

final class ObservableWindowSubscribeIntercept<T> extends Observable<T>
{
    final Subject<T> window;
    final AtomicBoolean once;
    
    ObservableWindowSubscribeIntercept(final Subject<T> source) {
        this.window = source;
        this.once = new AtomicBoolean();
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> s) {
        this.window.subscribe(s);
        this.once.set(true);
    }
    
    boolean tryAbandon() {
        return !this.once.get() && this.once.compareAndSet(false, true);
    }
}
