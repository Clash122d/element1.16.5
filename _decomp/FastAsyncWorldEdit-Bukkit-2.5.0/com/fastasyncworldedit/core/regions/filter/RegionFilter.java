// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.regions.filter;

public interface RegionFilter
{
    boolean containsRegion(final int mcaX, final int mcaZ);
    
    boolean containsChunk(final int chunkX, final int chunkZ);
}
