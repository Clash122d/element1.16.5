// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements QueueDisposable<T>
{
    private static final long serialVersionUID = -1001730202384742097L;
    
    @Override
    public final boolean offer(final T e) {
        throw new UnsupportedOperationException("Should not be called");
    }
    
    @Override
    public final boolean offer(final T v1, final T v2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
