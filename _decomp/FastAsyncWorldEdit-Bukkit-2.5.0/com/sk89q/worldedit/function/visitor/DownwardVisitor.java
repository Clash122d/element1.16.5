// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.visitor;

import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.mask.Mask;

public class DownwardVisitor extends RecursiveVisitor
{
    private final int baseY;
    
    @Deprecated
    public DownwardVisitor(final Mask mask, final RegionFunction function, final int baseY) {
        this(mask, function, baseY, Integer.MAX_VALUE, WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY(), WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY(), null);
    }
    
    public DownwardVisitor(final Mask mask, final RegionFunction function, final int baseY, final int depth, final int minY, final int maxY) {
        this(mask, function, baseY, depth, minY, maxY, null);
    }
    
    public DownwardVisitor(final Mask mask, final RegionFunction function, final int baseY, final int depth, final int minY, final int maxY, final Extent extent) {
        super(mask, function, depth, minY, maxY, extent);
        Preconditions.checkNotNull((Object)mask);
        this.baseY = baseY;
        this.setDirections(BlockVector3.UNIT_X, BlockVector3.UNIT_MINUS_X, BlockVector3.UNIT_Z, BlockVector3.UNIT_MINUS_Z, BlockVector3.UNIT_MINUS_Y);
    }
    
    @Override
    protected boolean isVisitable(final BlockVector3 from, final BlockVector3 to) {
        final int fromY = from.getBlockY();
        return (fromY == this.baseY || to.subtract(from).getBlockY() < 0) && super.isVisitable(from, to);
    }
}
