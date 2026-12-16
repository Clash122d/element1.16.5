// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class OffsetPattern extends AbstractPattern
{
    private final int dx;
    private final int dy;
    private final int dz;
    private final int minY;
    private final int maxY;
    private final transient MutableBlockVector3 mutable;
    private final Pattern pattern;
    
    public OffsetPattern(final Pattern pattern, final int dx, final int dy, final int dz, final int minY, final int maxY) {
        this.mutable = new MutableBlockVector3();
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
        this.minY = minY;
        this.maxY = maxY;
        this.pattern = pattern;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        this.mutable.mutX(position.getX() + this.dx);
        this.mutable.mutY(position.getY() + this.dy);
        this.mutable.mutZ(position.getZ() + this.dz);
        if (this.mutable.getY() < this.minY || this.mutable.getY() > this.maxY) {
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
        return this.pattern.applyBlock(this.mutable);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        this.mutable.mutX(get.getX() + this.dx);
        this.mutable.mutY(get.getY() + this.dy);
        this.mutable.mutZ(get.getZ() + this.dz);
        return this.mutable.getY() >= extent.getMinY() && this.mutable.getY() <= extent.getMaxY() && this.pattern.apply(extent, get, this.mutable);
    }
}
