// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.world.block.BlockState;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;

public class SolidBlockMask extends BlockMask
{
    public SolidBlockMask(final Extent extent) {
        super(extent);
        this.add(state -> state.getMaterial().isMovementBlocker());
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return null;
    }
    
    @Override
    public Mask copy() {
        return new SolidBlockMask(this.getExtent());
    }
}
