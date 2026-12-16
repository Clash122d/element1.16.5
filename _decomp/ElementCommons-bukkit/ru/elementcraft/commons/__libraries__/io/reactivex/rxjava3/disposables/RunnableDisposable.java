// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

final class RunnableDisposable extends ReferenceDisposable<Runnable>
{
    private static final long serialVersionUID = -8219729196779211169L;
    
    RunnableDisposable(final Runnable value) {
        super(value);
    }
    
    @Override
    protected void onDisposed(@NonNull final Runnable value) {
        value.run();
    }
    
    @Override
    public String toString() {
        return "RunnableDisposable(disposed=" + this.isDisposed() + ", " + ((AtomicReference<Object>)this).get() + ")";
    }
}
