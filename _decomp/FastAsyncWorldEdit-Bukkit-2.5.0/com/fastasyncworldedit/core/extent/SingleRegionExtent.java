// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import java.util.Collections;
import java.util.Collection;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;

public class SingleRegionExtent extends FaweRegionExtent
{
    private final Region region;
    
    public SingleRegionExtent(final Extent extent, final FaweLimit limit, final Region region) {
        super(extent, limit);
        this.region = region;
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        return this.region.contains(x, y, z);
    }
    
    @Override
    public boolean contains(final int x, final int z) {
        return this.region.contains(x, z);
    }
    
    @Override
    public Collection<Region> getRegions() {
        return Collections.singletonList(this.region);
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return this.region.processSet(chunk, get, set);
    }
    
    @Override
    public Future<?> postProcessSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return this.region.postProcessSet(chunk, get, set);
    }
    
    @Override
    public void postProcess(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        this.region.postProcess(chunk, get, set);
    }
    
    @Override
    public boolean processGet(final int chunkX, final int chunkZ) {
        return this.region.containsChunk(chunkX, chunkZ);
    }
}
