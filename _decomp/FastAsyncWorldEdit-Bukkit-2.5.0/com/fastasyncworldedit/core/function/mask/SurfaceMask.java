// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.extent.Extent;

public class SurfaceMask extends AdjacentAnyMask
{
    public SurfaceMask(final Extent extent) {
        super(getMask(extent), extent.getMinY(), extent.getMaxY());
    }
    
    private SurfaceMask(final CachedMask mask, final int minY, final int maxY) {
        super(mask, minY, maxY);
    }
    
    public static AbstractExtentMask getMask(final Extent extent) {
        return new BlockMaskBuilder().addTypes(BlockTypes.AIR, BlockTypes.CAVE_AIR, BlockTypes.VOID_AIR).addAll(b -> !b.getMaterial().isMovementBlocker()).build(extent);
    }
    
    @Override
    public boolean test(final BlockVector3 v) {
        return !this.getParentMask().test(v) && super.test(v);
    }
    
    @Override
    public Mask copy() {
        return new SurfaceMask(this.getParentMask(), this.minY, this.maxY);
    }
}
