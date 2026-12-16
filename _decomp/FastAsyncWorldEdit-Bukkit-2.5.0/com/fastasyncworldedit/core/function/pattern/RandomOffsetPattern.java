// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.SplittableRandom;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class RandomOffsetPattern extends AbstractPattern
{
    private final int dx;
    private final int dy;
    private final int dz;
    private final int minY;
    private final int maxY;
    private final Pattern pattern;
    private final transient int dx2;
    private final transient int dy2;
    private final transient int dz2;
    private final transient MutableBlockVector3 mutable;
    private final transient SplittableRandom r;
    
    public RandomOffsetPattern(final Pattern pattern, final int dx, final int dy, final int dz, final int minY, final int maxY) {
        this.mutable = new MutableBlockVector3();
        this.pattern = pattern;
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
        this.dx2 = dx * 2 + 1;
        this.dy2 = dy * 2 + 1;
        this.dz2 = dz * 2 + 1;
        this.r = new SplittableRandom();
        this.minY = minY;
        this.maxY = maxY;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        this.mutable.mutX(position.getX() + this.r.nextInt(this.dx2) - this.dx);
        this.mutable.mutY(position.getY() + this.r.nextInt(this.dy2) - this.dy);
        this.mutable.mutZ(position.getZ() + this.r.nextInt(this.dz2) - this.dz);
        if (this.mutable.getY() < this.minY || this.mutable.getY() > this.maxY) {
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
        return this.pattern.applyBlock(this.mutable);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        this.mutable.mutX(set.getX() + this.r.nextInt(this.dx2) - this.dx);
        this.mutable.mutY(set.getY() + this.r.nextInt(this.dy2) - this.dy);
        this.mutable.mutZ(set.getZ() + this.r.nextInt(this.dz2) - this.dz);
        return this.mutable.getY() >= extent.getMinY() && this.mutable.getY() <= extent.getMaxY() && this.pattern.apply(extent, get, this.mutable);
    }
}
