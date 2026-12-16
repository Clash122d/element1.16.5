// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.world.block.BlockTypes;
import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockCategory;

public class BlockCategoryMask extends AbstractExtentMask
{
    private final BlockCategory category;
    
    public BlockCategoryMask(final Extent extent, final BlockCategory category) {
        super(extent);
        Preconditions.checkNotNull((Object)category);
        (this.category = category).getAll();
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return this.category.contains(this.getExtent().getBlock(vector));
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        return this.category.contains(extent.getBlock(vector));
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return null;
    }
    
    @Override
    public Mask copy() {
        return new BlockCategoryMask(this.getExtent(), this.category);
    }
    
    @Override
    public boolean replacesAir() {
        return this.category.contains(BlockTypes.AIR);
    }
}
