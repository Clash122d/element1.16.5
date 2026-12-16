// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.concurrent.atomic.AtomicReference;

public final class SerialDisposable implements Disposable
{
    final AtomicReference<Disposable> resource;
    
    public SerialDisposable() {
        this.resource = new AtomicReference<Disposable>();
    }
    
    public SerialDisposable(@Nullable final Disposable initialDisposable) {
        this.resource = new AtomicReference<Disposable>(initialDisposable);
    }
    
    public boolean set(@Nullable final Disposable next) {
        return DisposableHelper.set(this.resource, next);
    }
    
    public boolean replace(@Nullable final Disposable next) {
        return DisposableHelper.replace(this.resource, next);
    }
    
    @Nullable
    public Disposable get() {
        final Disposable d = this.resource.get();
        if (d == DisposableHelper.DISPOSED) {
            return Disposable.disposed();
        }
        return d;
    }
    
    @Override
    public void dispose() {
        DisposableHelper.dispose(this.resource);
    }
    
    @Override
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.resource.get());
    }
}
