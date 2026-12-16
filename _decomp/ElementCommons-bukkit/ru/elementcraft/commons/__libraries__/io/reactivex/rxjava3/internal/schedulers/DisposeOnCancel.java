// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.Future;

final class DisposeOnCancel implements Future<Object>
{
    final Disposable upstream;
    
    DisposeOnCancel(final Disposable d) {
        this.upstream = d;
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        this.upstream.dispose();
        return false;
    }
    
    @Override
    public boolean isCancelled() {
        return false;
    }
    
    @Override
    public boolean isDone() {
        return false;
    }
    
    @Override
    public Object get() {
        return null;
    }
    
    @Override
    public Object get(final long timeout, @NonNull final TimeUnit unit) {
        return null;
    }
}
