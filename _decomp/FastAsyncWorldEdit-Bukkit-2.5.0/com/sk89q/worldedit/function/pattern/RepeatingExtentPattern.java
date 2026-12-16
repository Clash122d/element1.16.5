// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.sk89q.worldedit.world.block.BaseBlock;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;

public class RepeatingExtentPattern extends AbstractExtentPattern
{
    private final BlockVector3 size;
    private BlockVector3 origin;
    private BlockVector3 offset;
    
    public RepeatingExtentPattern(final Extent extent, final BlockVector3 origin, final BlockVector3 offset) {
        super(extent);
        this.setOrigin(origin);
        this.setOffset(offset);
        this.size = extent.getMaximumPoint().subtract(extent.getMinimumPoint()).add(1, 1, 1);
    }
    
    public BlockVector3 getOffset() {
        return this.offset;
    }
    
    public void setOffset(final BlockVector3 offset) {
        Preconditions.checkNotNull((Object)offset);
        this.offset = offset;
    }
    
    public BlockVector3 getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final BlockVector3 origin) {
        Preconditions.checkNotNull((Object)origin);
        this.origin = origin;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        final int x = Math.floorMod(position.getBlockX() + this.offset.getBlockX(), this.size.getBlockX()) + this.origin.getBlockX();
        final int y = Math.floorMod(position.getBlockY() + this.offset.getBlockY(), this.size.getBlockY()) + this.origin.getBlockY();
        final int z = Math.floorMod(position.getBlockZ() + this.offset.getBlockZ(), this.size.getBlockZ()) + this.origin.getBlockZ();
        return this.getExtent().getFullBlock(x, y, z);
    }
}
