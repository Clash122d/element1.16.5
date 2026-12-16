// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;

public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements Observer<T>
{
    private static final long serialVersionUID = -266195175408988651L;
    protected Disposable upstream;
    
    public DeferredScalarObserver(final Observer<? super R> downstream) {
        super(downstream);
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (DisposableHelper.validate(this.upstream, d)) {
            this.upstream = d;
            this.downstream.onSubscribe(this);
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        this.value = null;
        this.error(t);
    }
    
    @Override
    public void onComplete() {
        final R v = (R)this.value;
        if (v != null) {
            this.value = null;
            this.complete(v);
        }
        else {
            this.complete();
        }
    }
    
    @Override
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }
}
