// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.regions;

import java.util.List;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Set;
import com.sk89q.worldedit.regions.RegionOperationException;
import com.sk89q.worldedit.math.Vector3;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;
import com.sk89q.worldedit.regions.Region;

public interface IDelegateRegion extends Region
{
    Region getRegion();
    
    @Nonnull
    default Iterator<BlockVector3> iterator() {
        return this.getRegion().iterator();
    }
    
    default BlockVector3 getMinimumPoint() {
        return this.getRegion().getMinimumPoint();
    }
    
    default BlockVector3 getMaximumPoint() {
        return this.getRegion().getMaximumPoint();
    }
    
    default Vector3 getCenter() {
        return this.getRegion().getCenter();
    }
    
    default int getArea() {
        return this.getRegion().getArea();
    }
    
    default int getWidth() {
        return this.getRegion().getWidth();
    }
    
    default int getHeight() {
        return this.getRegion().getHeight();
    }
    
    default int getLength() {
        return this.getRegion().getLength();
    }
    
    default void expand(final BlockVector3... changes) throws RegionOperationException {
        this.getRegion().expand(changes);
    }
    
    default void contract(final BlockVector3... changes) throws RegionOperationException {
        this.getRegion().contract(changes);
    }
    
    default void shift(final BlockVector3 change) throws RegionOperationException {
        this.getRegion().shift(change);
    }
    
    default boolean contains(final BlockVector3 position) {
        return this.getRegion().contains(position);
    }
    
    default Set<BlockVector2> getChunks() {
        return this.getRegion().getChunks();
    }
    
    default Set<BlockVector3> getChunkCubes() {
        return this.getRegion().getChunkCubes();
    }
    
    @Nullable
    default World getWorld() {
        return this.getRegion().getWorld();
    }
    
    default void setWorld(@Nullable final World world) {
        this.getRegion().setWorld(world);
    }
    
    default Region clone() {
        return this.getRegion().clone();
    }
    
    default List<BlockVector2> polygonize(final int maxPoints) {
        return this.getRegion().polygonize(maxPoints);
    }
}
