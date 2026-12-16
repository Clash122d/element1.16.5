// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import javax.annotation.Nullable;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;

public interface IChunk extends Trimable, IChunkGet, IChunkSet
{
    default <V extends IChunk> void init(final IQueueExtent<V> extent, final int x, final int z) {
    }
    
    int getX();
    
    int getZ();
    
    default IChunk getRoot() {
        return this;
    }
    
    void filterBlocks(final Filter filter, final ChunkFilterBlock block, @Nullable final Region region, final boolean full);
    
    default IChunk reset() {
        return this;
    }
}
