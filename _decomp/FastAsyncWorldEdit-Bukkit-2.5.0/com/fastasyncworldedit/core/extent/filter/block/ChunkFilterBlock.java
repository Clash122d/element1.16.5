// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter.block;

import com.fastasyncworldedit.core.queue.IChunk;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.queue.Filter;
import com.fastasyncworldedit.core.queue.FilterBlockMask;
import com.fastasyncworldedit.core.queue.implementation.Flood;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IBlocks;
import com.sk89q.worldedit.extent.Extent;

public abstract class ChunkFilterBlock extends AbstractExtentFilterBlock
{
    public ChunkFilterBlock(final Extent extent) {
        super(extent);
    }
    
    public abstract ChunkFilterBlock initChunk(final int chunkX, final int chunkZ);
    
    public abstract ChunkFilterBlock initLayer(final IBlocks iget, final IChunkSet iset, final int layer);
    
    public abstract void flood(final IChunkGet iget, final IChunkSet iset, final int layer, final Flood flood, final FilterBlockMask mask);
    
    public abstract void filter(final Filter filter, final int x, final int y, final int z);
    
    public abstract void filter(final Filter filter, final int minX, final int minY, final int minZ, final int maxX, final int maxY, final int maxZ);
    
    public abstract void filter(final Filter filter);
    
    public abstract void filter(final Filter filter, final int startY, final int endY);
    
    public abstract void filter(final Filter filter, final Region region);
    
    public final synchronized IChunkSet filter(final IChunk chunk, final IChunkGet get, final IChunkSet set, final Filter filter) {
        this.initChunk(chunk.getX(), chunk.getZ());
        for (int layer = get.getMinSectionPosition(); layer <= get.getMaxSectionPosition(); ++layer) {
            if (set.hasSection(layer)) {
                this.initLayer(get, set, layer);
                this.filter(filter);
            }
        }
        return set;
    }
    
    public final synchronized IChunkSet filter(final IChunk chunk, final IChunkGet get, final IChunkSet set, final Filter filter, final Region region, final boolean full) {
        if (region != null) {
            region.filter(chunk, filter, this, get, set, full);
        }
        else {
            for (int layer = get.getMinSectionPosition(); layer <= get.getMaxSectionPosition(); ++layer) {
                if (full || get.hasSection(layer)) {
                    if (filter.appliesLayer(chunk, layer)) {
                        this.initLayer(get, set, layer);
                        this.filter(filter);
                    }
                }
            }
        }
        return set;
    }
}
