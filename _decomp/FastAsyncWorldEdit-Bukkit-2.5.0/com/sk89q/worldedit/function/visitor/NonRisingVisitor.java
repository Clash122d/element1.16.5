// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.visitor;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.mask.Mask;

public class NonRisingVisitor extends RecursiveVisitor
{
    @Deprecated
    public NonRisingVisitor(final Mask mask, final RegionFunction function) {
        this(mask, function, Integer.MAX_VALUE, WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY(), WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY(), null);
    }
    
    public NonRisingVisitor(final Mask mask, final RegionFunction function, final int depth, final int minY, final int maxY) {
        this(mask, function, Integer.MAX_VALUE, minY, maxY, null);
    }
    
    public NonRisingVisitor(final Mask mask, final RegionFunction function, final int depth, final int minY, final int maxY, final Extent extent) {
        super(mask, function, depth, minY, maxY, extent);
        this.setDirections(BlockVector3.UNIT_X, BlockVector3.UNIT_MINUS_X, BlockVector3.UNIT_Z, BlockVector3.UNIT_MINUS_Z, BlockVector3.UNIT_MINUS_Y);
    }
}
