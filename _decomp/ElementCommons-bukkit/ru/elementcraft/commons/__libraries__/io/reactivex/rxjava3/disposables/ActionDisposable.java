// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;

final class ActionDisposable extends ReferenceDisposable<Action>
{
    private static final long serialVersionUID = -8219729196779211169L;
    
    ActionDisposable(final Action value) {
        super(value);
    }
    
    @Override
    protected void onDisposed(@NonNull final Action value) {
        try {
            value.run();
        }
        catch (final Throwable ex) {
            throw ExceptionHelper.wrapOrThrow(ex);
        }
    }
    
    @Override
    public String toString() {
        return "ActionDisposable(disposed=" + this.isDisposed() + ", " + ((AtomicReference<Object>)this).get() + ")";
    }
}
