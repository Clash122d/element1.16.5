// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class ObserverResourceWrapper<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable
{
    private static final long serialVersionUID = -8612022020200669122L;
    final Observer<? super T> downstream;
    final AtomicReference<Disposable> upstream;
    
    public ObserverResourceWrapper(final Observer<? super T> downstream) {
        this.upstream = new AtomicReference<Disposable>();
        this.downstream = downstream;
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (DisposableHelper.setOnce(this.upstream, d)) {
            this.downstream.onSubscribe(this);
        }
    }
    
    @Override
    public void onNext(final T t) {
        this.downstream.onNext(t);
    }
    
    @Override
    public void onError(final Throwable t) {
        this.dispose();
        this.downstream.onError(t);
    }
    
    @Override
    public void onComplete() {
        this.dispose();
        this.downstream.onComplete();
    }
    
    @Override
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
    }
    
    @Override
    public boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }
    
    public void setResource(final Disposable resource) {
        DisposableHelper.set(this, resource);
    }
}
