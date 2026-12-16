// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.extent.ExtentHeightCacher;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public abstract class AnglePattern extends AbstractPattern
{
    public final double factor;
    public final Extent extent;
    public final int maxY;
    public final int minY;
    public final int distance;
    
    public AnglePattern(final Extent extent, final int distance) {
        this.extent = new ExtentHeightCacher(extent);
        this.maxY = extent.getMaxY();
        this.minY = extent.getMinY();
        this.distance = distance;
        this.factor = 1.0 / distance * (1.0 / this.maxY);
    }
    
    public <T extends BlockStateHolder<T>> int getSlope(final T block, final BlockVector3 vector, final Extent extent) {
        final int x = vector.getBlockX();
        final int y = vector.getBlockY();
        final int z = vector.getBlockZ();
        if (!block.getBlockType().getMaterial().isMovementBlocker()) {
            return -1;
        }
        int slope = Math.abs(extent.getNearestSurfaceTerrainBlock(x + this.distance, z, y, this.minY, this.maxY) - extent.getNearestSurfaceTerrainBlock(x - this.distance, z, y, this.minY, this.maxY)) * 7;
        slope += Math.abs(extent.getNearestSurfaceTerrainBlock(x, z + this.distance, y, this.minY, this.maxY) - extent.getNearestSurfaceTerrainBlock(x, z - this.distance, y, this.minY, this.maxY)) * 7;
        slope += Math.abs(extent.getNearestSurfaceTerrainBlock(x + this.distance, z + this.distance, y, this.minY, this.maxY) - extent.getNearestSurfaceTerrainBlock(x - this.distance, z - this.distance, y, this.minY, this.maxY)) * 5;
        slope += Math.abs(extent.getNearestSurfaceTerrainBlock(x - this.distance, z + this.distance, y, this.minY, this.maxY) - extent.getNearestSurfaceTerrainBlock(x + this.distance, z - this.distance, y, this.minY, this.maxY)) * 5;
        return slope;
    }
    
    @Override
    public abstract BaseBlock applyBlock(final BlockVector3 position);
    
    @Override
    public abstract boolean apply(final Extent extent, final BlockVector3 setPosition, final BlockVector3 getPosition);
}
