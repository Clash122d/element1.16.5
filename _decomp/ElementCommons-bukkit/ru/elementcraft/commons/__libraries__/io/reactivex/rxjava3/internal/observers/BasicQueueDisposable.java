// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;

public abstract class BasicQueueDisposable<T> implements QueueDisposable<T>
{
    @Override
    public final boolean offer(final T e) {
        throw new UnsupportedOperationException("Should not be called");
    }
    
    @Override
    public final boolean offer(final T v1, final T v2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
