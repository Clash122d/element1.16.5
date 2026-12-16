// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

final class FutureDisposable extends AtomicReference<Future<?>> implements Disposable
{
    private static final long serialVersionUID = 6545242830671168775L;
    private final boolean allowInterrupt;
    
    FutureDisposable(final Future<?> run, final boolean allowInterrupt) {
        super(run);
        this.allowInterrupt = allowInterrupt;
    }
    
    @Override
    public boolean isDisposed() {
        final Future<?> f = this.get();
        return f == null || f.isDone();
    }
    
    @Override
    public void dispose() {
        final Future<?> f = this.getAndSet(null);
        if (f != null) {
            f.cancel(this.allowInterrupt);
        }
    }
}
