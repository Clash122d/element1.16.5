// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

final class AutoCloseableDisposable extends ReferenceDisposable<AutoCloseable>
{
    private static final long serialVersionUID = -6646144244598696847L;
    
    AutoCloseableDisposable(final AutoCloseable value) {
        super(value);
    }
    
    @Override
    protected void onDisposed(@NonNull final AutoCloseable value) {
        try {
            value.close();
        }
        catch (final Throwable ex) {
            throw ExceptionHelper.wrapOrThrow(ex);
        }
    }
    
    @Override
    public String toString() {
        return "AutoCloseableDisposable(disposed=" + this.isDisposed() + ", " + ((AtomicReference<Object>)this).get() + ")";
    }
}
