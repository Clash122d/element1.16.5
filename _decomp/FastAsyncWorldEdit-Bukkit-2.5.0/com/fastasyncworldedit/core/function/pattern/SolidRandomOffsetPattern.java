// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.SplittableRandom;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class SolidRandomOffsetPattern extends AbstractPattern
{
    private final int dx;
    private final int dy;
    private final int dz;
    private final int minY;
    private final int maxY;
    private final Pattern pattern;
    private final int dx2;
    private final int dy2;
    private final int dz2;
    private final MutableBlockVector3 mutable;
    private final SplittableRandom r;
    
    public SolidRandomOffsetPattern(final Pattern pattern, final int dx, final int dy, final int dz, final int minY, final int maxY) {
        this.pattern = pattern;
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
        this.minY = minY;
        this.maxY = maxY;
        this.dx2 = dx * 2 + 1;
        this.dy2 = dy * 2 + 1;
        this.dz2 = dz * 2 + 1;
        this.r = new SplittableRandom();
        this.mutable = new MutableBlockVector3();
    }
    
    public static boolean[] getTypes() {
        final boolean[] types = new boolean[BlockTypes.size()];
        for (final BlockType type : BlockTypesCache.values) {
            types[type.getInternalId()] = type.getMaterial().isSolid();
        }
        return types;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        this.mutable.mutX(position.getX() + this.r.nextInt(this.dx2) - this.dx);
        this.mutable.mutY(position.getY() + this.r.nextInt(this.dy2) - this.dy);
        this.mutable.mutZ(position.getZ() + this.r.nextInt(this.dz2) - this.dz);
        if (this.mutable.getY() < this.minY || this.mutable.getY() > this.maxY) {
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
        if (this.mutable.getY() < this.minY || this.mutable.getY() > this.maxY) {
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
        final BaseBlock block = this.pattern.applyBlock(this.mutable);
        if (block.getMaterial().isSolid()) {
            return block;
        }
        return this.pattern.applyBlock(position);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        this.mutable.mutX(set.getX() + this.r.nextInt(this.dx2) - this.dx);
        this.mutable.mutY(set.getY() + this.r.nextInt(this.dy2) - this.dy);
        this.mutable.mutZ(set.getZ() + this.r.nextInt(this.dz2) - this.dz);
        if (this.mutable.getY() < extent.getMinY() || this.mutable.getY() > extent.getMaxY()) {
            return false;
        }
        final BaseBlock block = this.pattern.applyBlock(this.mutable);
        if (block.getMaterial().isSolid()) {
            return this.pattern.apply(extent, get, this.mutable);
        }
        return this.pattern.apply(extent, get, set);
    }
}
