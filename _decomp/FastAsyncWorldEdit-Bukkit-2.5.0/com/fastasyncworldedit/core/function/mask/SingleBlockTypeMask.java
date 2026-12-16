// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.InverseSingleBlockTypeMask;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.extent.Extent;

public class SingleBlockTypeMask extends ABlockMask
{
    private final int internalId;
    private final boolean isAir;
    
    public SingleBlockTypeMask(final Extent extent, final BlockType type) {
        super(extent);
        this.isAir = (type == BlockTypes.AIR || type == BlockTypes.CAVE_AIR || type == BlockTypes.VOID_AIR);
        this.internalId = type.getInternalId();
    }
    
    private SingleBlockTypeMask(final Extent extent, final int internalId, final boolean isAir) {
        super(extent);
        this.internalId = internalId;
        this.isAir = isAir;
    }
    
    @Override
    public final boolean test(final BlockState state) {
        return state.getBlockType().getInternalId() == this.internalId;
    }
    
    @Override
    public Mask inverse() {
        return new InverseSingleBlockTypeMask(this.getExtent(), BlockTypesCache.values[this.internalId]);
    }
    
    public BlockType getBlockType() {
        return BlockTypes.get(this.internalId);
    }
    
    @Override
    public boolean replacesAir() {
        return this.isAir;
    }
    
    @Override
    public Mask copy() {
        return new SingleBlockTypeMask(this.getExtent(), this.internalId, this.isAir);
    }
}
