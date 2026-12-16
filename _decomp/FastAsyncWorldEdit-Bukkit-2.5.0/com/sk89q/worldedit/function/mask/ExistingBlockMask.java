// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;

public class ExistingBlockMask extends AbstractExtentMask
{
    public ExistingBlockMask(final Extent extent) {
        super(extent);
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return !this.getExtent().getBlock(vector).getBlockType().getMaterial().isAir();
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        return !extent.getBlock(vector).getBlockType().getMaterial().isAir();
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return null;
    }
    
    @Override
    public Mask copy() {
        return this;
    }
}
