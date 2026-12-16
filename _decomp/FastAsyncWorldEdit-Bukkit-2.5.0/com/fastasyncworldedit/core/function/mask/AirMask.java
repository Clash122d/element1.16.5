// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.BlockMask;

public class AirMask extends BlockMask
{
    public AirMask(final Extent extent) {
        super(extent);
        this.add(state -> state.getMaterial().isAir());
    }
    
    @Override
    public Mask copy() {
        return new AirMask(this.getExtent());
    }
    
    @Override
    public boolean replacesAir() {
        return true;
    }
}
