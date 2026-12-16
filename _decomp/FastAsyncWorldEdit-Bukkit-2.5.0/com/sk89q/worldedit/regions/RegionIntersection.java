// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import com.google.common.collect.Sets;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Set;
import com.fastasyncworldedit.core.util.MultiFuture;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.google.common.collect.Iterators;
import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Collections;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import com.sk89q.worldedit.world.World;
import java.util.List;

public class RegionIntersection extends AbstractRegion
{
    private final List<Region> regions;
    
    public RegionIntersection(final List<Region> regions) {
        this(null, regions);
    }
    
    public RegionIntersection(final Region... regions) {
        this((World)null, regions);
    }
    
    public RegionIntersection(final World world, final Collection<Region> regions) {
        super(world);
        this.regions = new ArrayList<Region>();
        Preconditions.checkNotNull((Object)regions);
        Preconditions.checkArgument(!regions.isEmpty(), (Object)"empty region list is not supported");
        this.regions.addAll(regions);
    }
    
    public RegionIntersection(final World world, final Region... regions) {
        super(world);
        this.regions = new ArrayList<Region>();
        Preconditions.checkNotNull((Object)regions);
        Preconditions.checkArgument(regions.length > 0, (Object)"empty region list is not supported");
        Collections.addAll(this.regions, regions);
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        BlockVector3 minimum = this.regions.get(0).getMinimumPoint();
        for (int i = 1; i < this.regions.size(); ++i) {
            minimum = this.regions.get(i).getMinimumPoint().getMinimum(minimum);
        }
        return minimum;
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        BlockVector3 maximum = this.regions.get(0).getMaximumPoint();
        for (int i = 1; i < this.regions.size(); ++i) {
            maximum = this.regions.get(i).getMaximumPoint().getMaximum(maximum);
        }
        return maximum;
    }
    
    @Override
    public void expand(final BlockVector3... changes) throws RegionOperationException {
        Preconditions.checkNotNull((Object)changes);
        throw new RegionOperationException(Caption.of("worldedit.selection.intersection.error.cannot-expand", new Object[0]));
    }
    
    @Override
    public void contract(final BlockVector3... changes) throws RegionOperationException {
        Preconditions.checkNotNull((Object)changes);
        throw new RegionOperationException(Caption.of("worldedit.selection.intersection.error.cannot-contract", new Object[0]));
    }
    
    @Override
    public boolean contains(final BlockVector3 position) {
        Preconditions.checkNotNull((Object)position);
        for (final Region region : this.regions) {
            if (region.contains(position)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Iterator<BlockVector3> iterator() {
        return Iterators.concat(Iterators.transform((Iterator)this.regions.iterator(), r -> r.iterator()));
    }
    
    @Override
    public boolean containsEntireCuboid(final int bx, final int tx, final int by, final int ty, final int bz, final int tz) {
        for (final Region region : this.regions) {
            if (region.containsEntireCuboid(bx, tx, by, ty, bz, tz)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final int bx = chunk.getX() << 4;
        final int bz = chunk.getZ() << 4;
        final int tx = bx + 15;
        final int tz = bz + 15;
        for (final Region region : this.regions) {
            final BlockVector3 regMin = region.getMinimumPoint();
            final BlockVector3 regMax = region.getMaximumPoint();
            if (tx >= regMin.getX() && bx <= regMax.getX() && tz >= regMin.getZ() && bz <= regMax.getZ()) {
                return region.processSet(chunk, get, set);
            }
        }
        return null;
    }
    
    @Override
    public Future<?> postProcessSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final ArrayList<Future<?>> futures = new ArrayList<Future<?>>();
        for (final Region region : this.regions) {
            futures.add(region.postProcessSet(chunk, get, set));
        }
        return new MultiFuture(futures);
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set, final boolean asBlacklist) {
        if (!asBlacklist) {
            return this.processSet(chunk, get, set);
        }
        final int bx = chunk.getX() << 4;
        final int bz = chunk.getZ() << 4;
        final int tx = bx + 15;
        final int tz = bz + 15;
        for (final Region region : this.regions) {
            final BlockVector3 regMin = region.getMinimumPoint();
            final BlockVector3 regMax = region.getMaximumPoint();
            if (tx >= regMin.getX() && bx <= regMax.getX() && tz >= regMin.getZ() && bz <= regMax.getZ()) {
                return region.processSet(chunk, get, set, true);
            }
        }
        return set;
    }
    
    public List<Region> getRegions() {
        return this.regions;
    }
    
    @Override
    public Set<BlockVector2> getChunks() {
        Set<BlockVector2> set = null;
        for (final Region region : this.regions) {
            if (set == null) {
                set = region.getChunks();
            }
            else {
                set = (Set<BlockVector2>)Sets.union((Set)set, (Set)region.getChunks());
            }
        }
        return set;
    }
    
    @Override
    public Set<BlockVector3> getChunkCubes() {
        Set<BlockVector3> set = null;
        for (final Region region : this.regions) {
            if (set == null) {
                set = region.getChunkCubes();
            }
            else {
                set = (Set<BlockVector3>)Sets.union((Set)set, (Set)region.getChunkCubes());
            }
        }
        return set;
    }
    
    @Override
    public boolean containsChunk(final int chunkX, final int chunkZ) {
        for (final Region region : this.regions) {
            if (region.containsChunk(chunkX, chunkZ)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean contains(final int x, final int z) {
        for (final Region region : this.regions) {
            if (region.contains(x, z)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        for (final Region region : this.regions) {
            if (region.contains(x, y, z)) {
                return true;
            }
        }
        return false;
    }
}
