// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.visitor;

import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;

public class DirectionalVisitor extends RecursiveVisitor
{
    private final BlockVector3 origin;
    private final BlockVector3 dirVec;
    
    public DirectionalVisitor(final Mask mask, final RegionFunction function, final BlockVector3 origin, final BlockVector3 direction, final int distance, final int minY, final int maxY) {
        super(mask, function, distance, minY, maxY);
        Preconditions.checkNotNull((Object)mask);
        this.origin = origin;
        this.dirVec = direction;
        this.setDirections(BlockVector3.UNIT_MINUS_X, BlockVector3.UNIT_X, BlockVector3.UNIT_MINUS_Y, BlockVector3.UNIT_Y, BlockVector3.UNIT_MINUS_Z, BlockVector3.UNIT_Z);
    }
    
    public boolean isVisitable(final BlockVector3 from, final BlockVector3 to) {
        final int dx = to.getBlockX() - from.getBlockX();
        final int dz = to.getBlockZ() - from.getBlockZ();
        final int dy = to.getBlockY() - from.getBlockY();
        return (dx == 0 || this.dirVec.getBlockX() == 0 || this.dirVec.getBlockX() == dx) && (dy == 0 || this.dirVec.getBlockY() == 0 || this.dirVec.getBlockY() == dy) && (dz == 0 || this.dirVec.getBlockZ() == 0 || this.dirVec.getBlockZ() == dz) && super.isVisitable(from, to);
    }
}
