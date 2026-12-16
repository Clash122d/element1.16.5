// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import java.util.List;
import com.fastasyncworldedit.core.regions.RegionWrapper;
import java.util.Collection;
import java.util.Arrays;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import javax.annotation.Nullable;
import com.sk89q.worldedit.regions.RegionIntersection;

public class MultiRegionExtent extends FaweRegionExtent
{
    @Nullable
    private final RegionIntersection intersection;
    @Nullable
    private final RegionIntersection disallowedIntersection;
    @Nullable
    private final Region[] allowed;
    @Nullable
    private final Region[] disallowed;
    @Nullable
    private Region region;
    private int index;
    
    public MultiRegionExtent(final Extent extent, final FaweLimit limit, @Nullable final Region[] allowed, @Nullable final Region[] disallowed) {
        super(extent, limit);
        this.index = 0;
        if (allowed != null && !allowed[0].isGlobal()) {
            this.region = allowed[0];
            this.allowed = allowed;
            this.intersection = new RegionIntersection(Arrays.asList(allowed));
        }
        else {
            this.region = null;
            this.allowed = null;
            this.intersection = null;
        }
        if (disallowed != null && disallowed.length > 0) {
            this.disallowed = disallowed;
            this.disallowedIntersection = new RegionIntersection(Arrays.asList(disallowed));
        }
        else {
            this.disallowed = null;
            this.disallowedIntersection = null;
        }
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        if (this.region != null && this.region.contains(x, y, z)) {
            if (this.disallowed != null) {
                for (final Region disallow : this.disallowed) {
                    if (disallow.contains(x, y, z)) {
                        return false;
                    }
                }
            }
            return true;
        }
        boolean result = this.allowed == null;
        if (!result) {
            for (int i = 0; i < this.allowed.length; ++i) {
                if (i != this.index) {
                    final Region current = this.allowed[i];
                    if (current.contains(x, y, z)) {
                        this.region = current;
                        this.index = i;
                        result = true;
                        break;
                    }
                }
            }
        }
        if (!result || this.disallowed == null) {
            return result;
        }
        for (final Region disallow2 : this.disallowed) {
            if (disallow2.contains(x, y, z)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean contains(final int x, final int z) {
        if (this.region != null && this.region.contains(x, z)) {
            if (this.disallowed != null) {
                for (final Region disallow : this.disallowed) {
                    if (disallow.contains(x, z)) {
                        return false;
                    }
                }
            }
            return true;
        }
        boolean result = this.allowed == null;
        if (!result) {
            for (int i = 0; i < this.allowed.length; ++i) {
                if (i != this.index) {
                    final Region current = this.allowed[i];
                    if (current.contains(x, z)) {
                        this.region = current;
                        this.index = i;
                        result = true;
                        break;
                    }
                }
            }
        }
        if (!result || this.disallowed == null) {
            return result;
        }
        for (final Region disallow2 : this.disallowed) {
            if (disallow2.contains(x, z)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public Collection<Region> getRegions() {
        if (this.allowed == null) {
            return (Collection<Region>)List.of(RegionWrapper.GLOBAL());
        }
        return Arrays.asList(this.allowed);
    }
    
    @Override
    public boolean processGet(final int chunkX, final int chunkZ) {
        boolean result = this.allowed == null;
        if (!result) {
            for (final Region region : this.allowed) {
                if (region.containsChunk(chunkX, chunkZ)) {
                    result = true;
                    break;
                }
            }
        }
        if (!result || this.disallowed == null) {
            return result;
        }
        for (final Region region : this.disallowed) {
            if (region.containsChunk(chunkX, chunkZ)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, IChunkSet set) {
        if (this.intersection != null) {
            set = this.intersection.processSet(chunk, get, set);
        }
        if (this.disallowedIntersection != null) {
            this.intersection.processSet(chunk, get, set);
        }
        return set;
    }
    
    @Override
    public Future<?> postProcessSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return this.intersection.postProcessSet(chunk, get, set);
    }
    
    @Override
    public void postProcess(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        this.intersection.postProcess(chunk, get, set);
    }
}
