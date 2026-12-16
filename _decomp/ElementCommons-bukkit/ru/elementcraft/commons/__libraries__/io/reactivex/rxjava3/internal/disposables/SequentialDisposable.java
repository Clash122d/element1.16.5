// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

public final class SequentialDisposable extends AtomicReference<Disposable> implements Disposable
{
    private static final long serialVersionUID = -754898800686245608L;
    
    public SequentialDisposable() {
    }
    
    public SequentialDisposable(final Disposable initial) {
        this.lazySet(initial);
    }
    
    public boolean update(final Disposable next) {
        return DisposableHelper.set(this, next);
    }
    
    public boolean replace(final Disposable next) {
        return DisposableHelper.replace(this, next);
    }
    
    @Override
    public void dispose() {
        DisposableHelper.dispose(this);
    }
    
    @Override
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.get());
    }
}
