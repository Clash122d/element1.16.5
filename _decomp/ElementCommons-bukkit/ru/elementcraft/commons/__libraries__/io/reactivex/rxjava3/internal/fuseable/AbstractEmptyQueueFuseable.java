// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;

public abstract class AbstractEmptyQueueFuseable<T> implements QueueSubscription<T>, QueueDisposable<T>
{
    @Override
    public final int requestFusion(final int mode) {
        return mode & 0x2;
    }
    
    @Override
    public final boolean offer(@NonNull final T value) {
        throw new UnsupportedOperationException("Should not be called!");
    }
    
    @Override
    public final boolean offer(@NonNull final T v1, @NonNull final T v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
    
    @Override
    public final T poll() throws Throwable {
        return null;
    }
    
    @Override
    public final boolean isEmpty() {
        return true;
    }
    
    @Override
    public final void clear() {
    }
    
    @Override
    public final void request(final long n) {
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public void dispose() {
    }
    
    @Override
    public boolean isDisposed() {
        return false;
    }
}
