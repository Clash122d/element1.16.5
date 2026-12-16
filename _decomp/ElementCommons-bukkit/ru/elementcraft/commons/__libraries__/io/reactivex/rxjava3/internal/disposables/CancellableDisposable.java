// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Cancellable;
import java.util.concurrent.atomic.AtomicReference;

public final class CancellableDisposable extends AtomicReference<Cancellable> implements Disposable
{
    private static final long serialVersionUID = 5718521705281392066L;
    
    public CancellableDisposable(final Cancellable cancellable) {
        super(cancellable);
    }
    
    @Override
    public boolean isDisposed() {
        return this.get() == null;
    }
    
    @Override
    public void dispose() {
        if (this.get() != null) {
            final Cancellable c = this.getAndSet(null);
            if (c != null) {
                try {
                    c.cancel();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    RxJavaPlugins.onError(ex);
                }
            }
        }
    }
}
