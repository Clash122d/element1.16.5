// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.visitor;

import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;

public class AboveVisitor extends RecursiveVisitor
{
    private final int baseY;
    
    public AboveVisitor(final Mask mask, final RegionFunction function, final int baseY, final int depth, final int minY, final int maxY) {
        super(mask, function, depth, minY, maxY);
        Preconditions.checkNotNull((Object)mask);
        this.baseY = baseY;
        this.setDirections(BlockVector3.UNIT_MINUS_X, BlockVector3.UNIT_MINUS_Y, BlockVector3.UNIT_MINUS_Z, BlockVector3.UNIT_X, BlockVector3.UNIT_Y, BlockVector3.UNIT_Z);
    }
    
    public boolean isVisitable(final BlockVector3 from, final BlockVector3 to) {
        return from.getBlockY() >= this.baseY && super.isVisitable(from, to);
    }
}
