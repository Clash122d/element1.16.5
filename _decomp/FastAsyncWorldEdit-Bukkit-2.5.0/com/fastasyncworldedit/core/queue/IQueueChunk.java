// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public interface IQueueChunk<T extends Future<T>> extends IChunk, Callable<T>
{
    default IQueueChunk<T> reset() {
        this.init((IQueueExtent<IChunk>)null, this.getX(), this.getZ());
        return this;
    }
    
    T call();
    
    default void join() throws ExecutionException, InterruptedException {
        for (T future = this.call(); future != null; future = future.get()) {}
    }
}
