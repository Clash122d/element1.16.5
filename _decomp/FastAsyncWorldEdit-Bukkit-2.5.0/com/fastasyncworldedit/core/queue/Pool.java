// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

@FunctionalInterface
public interface Pool<T>
{
    T poll();
    
    default boolean offer(final T recycle) {
        return false;
    }
    
    default void clear() {
    }
}
