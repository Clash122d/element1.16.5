// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation;

import java.util.function.Supplier;
import com.fastasyncworldedit.core.queue.Pool;
import java.util.concurrent.ConcurrentLinkedQueue;

public class QueuePool<T> extends ConcurrentLinkedQueue<T> implements Pool<T>
{
    private final Supplier<T> supplier;
    
    public QueuePool(final Supplier<T> supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public T poll() {
        final T result = super.poll();
        if (result == null) {
            return this.supplier.get();
        }
        return result;
    }
    
    @Override
    public void clear() {
        if (!this.isEmpty()) {
            super.clear();
        }
    }
}
