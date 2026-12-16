// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.mask.Mask;

public class SourceMaskExtent extends TemporalExtent
{
    private Mask mask;
    private final MutableBlockVector3 mutable;
    
    public SourceMaskExtent(final Extent extent, final Mask mask) {
        super(extent);
        this.mutable = new MutableBlockVector3();
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    public Mask getMask() {
        return this.mask;
    }
    
    public void setMask(final Mask mask) {
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 location, final T block) throws WorldEditException {
        this.set(location.getBlockX(), location.getBlockY(), location.getBlockZ(), block);
        return this.mask.test(location) && super.setBlock(location.getX(), location.getY(), location.getZ(), block);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        this.set(x, y, z, block);
        this.mutable.mutX(x);
        this.mutable.mutY(y);
        this.mutable.mutZ(z);
        return this.mask.test(this.mutable) && super.setBlock(x, y, z, block);
    }
}
