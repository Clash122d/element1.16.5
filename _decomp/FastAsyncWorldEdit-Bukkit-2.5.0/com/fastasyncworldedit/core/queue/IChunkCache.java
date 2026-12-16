// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

public interface IChunkCache<T> extends Trimable
{
    T get(final int chunkX, final int chunkZ);
    
    default boolean trim(final boolean aggressive) {
        return false;
    }
}
