// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import java.util.Objects;
import com.fastasyncworldedit.core.math.BlockVectorSet;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.List;
import com.sk89q.worldedit.regions.iterator.RegionIterator;
import java.util.Iterator;
import com.sk89q.worldedit.math.Vector3;
import com.google.common.primitives.Ints;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.AbstractSet;

public abstract class AbstractRegion extends AbstractSet<BlockVector3> implements Region
{
    @Nullable
    protected World world;
    
    public AbstractRegion(@Nullable final World world) {
        this.world = world;
    }
    
    @Override
    public int size() {
        return Ints.saturatedCast(this.getVolume());
    }
    
    @Override
    public Vector3 getCenter() {
        return this.getMinimumPoint().add(this.getMaximumPoint()).toVector3().divide(2.0);
    }
    
    @Override
    public Iterator<BlockVector3> iterator() {
        return new RegionIterator(this);
    }
    
    @Nullable
    @Override
    public World getWorld() {
        return this.world;
    }
    
    @Override
    public void setWorld(final World world) {
        this.world = world;
    }
    
    @Override
    public void shift(final BlockVector3 change) throws RegionOperationException {
        this.expand(change);
        this.contract(change);
    }
    
    @Override
    public AbstractRegion clone() {
        try {
            return (AbstractRegion)super.clone();
        }
        catch (final CloneNotSupportedException exc) {
            return null;
        }
    }
    
    @Override
    public List<BlockVector2> polygonize(final int maxPoints) {
        if (maxPoints >= 0 && maxPoints < 4) {
            throw new IllegalArgumentException("Cannot polygonize an AbstractRegion with no overridden polygonize method into less than 4 points.");
        }
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        final List<BlockVector2> points = new ArrayList<BlockVector2>(4);
        points.add(BlockVector2.at(min.getX(), min.getZ()));
        points.add(BlockVector2.at(min.getX(), max.getZ()));
        points.add(BlockVector2.at(max.getX(), max.getZ()));
        points.add(BlockVector2.at(max.getX(), min.getZ()));
        return points;
    }
    
    @Override
    public long getVolume() {
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return (max.getX() - min.getX() + 1L) * (max.getY() - min.getY() + 1L) * (max.getZ() - min.getZ() + 1L);
    }
    
    @Override
    public int getWidth() {
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return max.getX() - min.getX() + 1;
    }
    
    @Override
    public int getHeight() {
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return max.getY() - min.getY() + 1;
    }
    
    @Override
    public int getLength() {
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return max.getZ() - min.getZ() + 1;
    }
    
    @Override
    public Set<BlockVector2> getChunks() {
        final Set<BlockVector2> chunks = new HashSet<BlockVector2>();
        final BlockVector3 minBlock = this.getMinimumPoint();
        final BlockVector3 maxBlock = this.getMaximumPoint();
        final BlockVector2 min = BlockVector2.at(minBlock.getX() >> 4, minBlock.getZ() >> 4);
        final BlockVector2 max = BlockVector2.at(maxBlock.getX() >> 4, maxBlock.getZ() >> 4);
        for (int X = min.getBlockX(); X <= max.getBlockX(); ++X) {
            for (int Z = min.getBlockZ(); Z <= max.getBlockZ(); ++Z) {
                if (this.containsChunk(X, Z)) {
                    chunks.add(BlockVector2.at(X, Z));
                }
            }
        }
        return chunks;
    }
    
    @Override
    public Set<BlockVector3> getChunkCubes() {
        final Set<BlockVector3> chunks = new BlockVectorSet();
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        for (int x = min.getBlockX(); x <= max.getBlockX(); ++x) {
            for (int y = min.getBlockY(); y <= max.getBlockY(); ++y) {
                for (int z = min.getBlockZ(); z <= max.getBlockZ(); ++z) {
                    if (this.contains(BlockVector3.at(x, y, z))) {
                        chunks.add(BlockVector3.at(x >> 4, y >> 4, z >> 4));
                    }
                }
            }
        }
        return chunks;
    }
    
    protected final int getWorldMinY() {
        return (this.world == null) ? Integer.MIN_VALUE : this.world.getMinY();
    }
    
    protected final int getWorldMaxY() {
        return (this.world == null) ? Integer.MAX_VALUE : this.world.getMaxY();
    }
    
    @Override
    public int hashCode() {
        final int worldHash = (this.world == null) ? 7 : this.world.hashCode();
        int result = worldHash ^ worldHash >>> 32;
        result = 31 * result + this.getMinimumPoint().hashCode();
        result = 31 * result + this.getMaximumPoint().hashCode();
        result = (int)(31 * result + this.getVolume());
        return result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Region)) {
            return false;
        }
        final Region region = (Region)o;
        return Objects.equals(this.getWorld(), region.getWorld()) && this.getMinimumPoint().equals(region.getMinimumPoint()) && this.getMaximumPoint().equals(region.getMaximumPoint()) && this.getVolume() == region.getVolume();
    }
}
