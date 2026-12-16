// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.world.block.BlockTypes;
import com.fastasyncworldedit.core.function.mask.SingleBlockTypeMask;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.mask.ABlockMask;

public class InverseSingleBlockTypeMask extends ABlockMask
{
    private final int internalId;
    private final boolean replacesAir;
    
    public InverseSingleBlockTypeMask(final Extent extent, final BlockType type) {
        super(extent);
        this.internalId = type.getInternalId();
        this.replacesAir = type.getMaterial().isAir();
    }
    
    @Override
    public final boolean test(final BlockState state) {
        return state.getBlockType().getInternalId() != this.internalId;
    }
    
    @Override
    public Mask inverse() {
        return new SingleBlockTypeMask(this.getExtent(), BlockTypesCache.values[this.internalId]);
    }
    
    public BlockType getBlockType() {
        return BlockTypes.get(this.internalId);
    }
    
    @Override
    public Mask copy() {
        return this;
    }
    
    @Override
    public boolean replacesAir() {
        return this.replacesAir;
    }
}
