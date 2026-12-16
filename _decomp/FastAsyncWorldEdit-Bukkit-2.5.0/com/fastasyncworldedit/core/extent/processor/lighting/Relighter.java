// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor.lighting;

import java.util.concurrent.locks.ReentrantLock;

public interface Relighter extends AutoCloseable
{
    boolean addChunk(final int cx, final int cz, final byte[] skipReason, final int bitmask);
    
    void addLightUpdate(final int x, final int y, final int z);
    
    void fixLightingSafe(final boolean sky);
    
    default void removeAndRelight(final boolean sky) {
        this.removeLighting();
        this.fixLightingSafe(sky);
    }
    
    void clear();
    
    void removeLighting();
    
    void fixBlockLighting();
    
    void fixSkyLighting();
    
    boolean isEmpty();
    
    ReentrantLock getLock();
    
    boolean isFinished();
    
    public static class SkipReason
    {
        public static final byte NONE = 0;
        public static final byte AIR = 1;
        public static final byte SOLID = 2;
    }
}
