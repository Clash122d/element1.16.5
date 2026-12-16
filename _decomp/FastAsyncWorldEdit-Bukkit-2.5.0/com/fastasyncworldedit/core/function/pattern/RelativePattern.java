// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class RelativePattern extends AbstractPattern implements ResettablePattern
{
    private final Pattern pattern;
    private final int minY;
    private final int maxY;
    private final MutableBlockVector3 mutable;
    private BlockVector3 origin;
    
    public RelativePattern(final Pattern pattern, final int minY, final int maxY) {
        this.mutable = new MutableBlockVector3();
        this.pattern = pattern;
        this.minY = minY;
        this.maxY = maxY;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 pos) {
        if (this.origin == null) {
            this.origin = pos;
        }
        this.mutable.mutX(pos.getX() - this.origin.getX());
        this.mutable.mutY(pos.getY() - this.origin.getY());
        this.mutable.mutZ(pos.getZ() - this.origin.getZ());
        if (this.mutable.getY() < this.minY || this.mutable.getY() > this.maxY) {
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
        return this.pattern.applyBlock(this.mutable);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        if (this.origin == null) {
            this.origin = set;
        }
        this.mutable.mutX(set.getX() - this.origin.getX());
        this.mutable.mutY(set.getY() - this.origin.getY());
        this.mutable.mutZ(set.getZ() - this.origin.getZ());
        return this.mutable.getY() >= extent.getMinY() && this.mutable.getY() <= extent.getMaxY() && this.pattern.apply(extent, get, this.mutable);
    }
    
    @Override
    public void reset() {
        this.origin = null;
    }
}
