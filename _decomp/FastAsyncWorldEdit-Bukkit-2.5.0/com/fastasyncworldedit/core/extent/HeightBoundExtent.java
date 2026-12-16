// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import java.util.Collections;
import com.fastasyncworldedit.core.regions.RegionWrapper;
import com.sk89q.worldedit.regions.Region;
import java.util.Collection;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.extent.Extent;

public class HeightBoundExtent extends FaweRegionExtent
{
    private final int min;
    private final int max;
    private int lastY;
    private boolean lastResult;
    
    public HeightBoundExtent(final Extent extent, final FaweLimit limit, final int min, final int max) {
        super(extent, limit);
        this.lastY = -1;
        this.min = min;
        this.max = max;
    }
    
    @Override
    public boolean contains(final int x, final int z) {
        return true;
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        if (y == this.lastY) {
            return this.lastResult;
        }
        this.lastY = y;
        return this.lastResult = (y >= this.min && y <= this.max);
    }
    
    @Override
    public Collection<Region> getRegions() {
        return (Collection<Region>)Collections.singletonList(new RegionWrapper(Integer.MIN_VALUE, Integer.MAX_VALUE, this.min, this.max, Integer.MIN_VALUE, Integer.MAX_VALUE));
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        if (this.trimY(set, this.min, this.max, true) | this.trimNBT(set, this::contains)) {
            return set;
        }
        return null;
    }
}
