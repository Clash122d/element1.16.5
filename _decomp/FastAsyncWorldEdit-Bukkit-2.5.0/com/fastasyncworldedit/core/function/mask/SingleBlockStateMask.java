// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.mask.InverseSingleBlockStateMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockState;

public class SingleBlockStateMask extends ABlockMask
{
    private final char ordinal;
    private final boolean isAir;
    
    public BlockState getBlockState() {
        return BlockState.getFromOrdinal(this.ordinal);
    }
    
    public SingleBlockStateMask(final Extent extent, final BlockState state) {
        super(extent);
        this.isAir = state.isAir();
        this.ordinal = state.getOrdinalChar();
    }
    
    private SingleBlockStateMask(final Extent extent, final char ordinal, final boolean isAir) {
        super(extent);
        this.ordinal = ordinal;
        this.isAir = isAir;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        final int test = this.getExtent().getBlock(vector).getOrdinal();
        return this.ordinal == test || (this.isAir && test == 0);
    }
    
    @Override
    public final boolean test(final BlockState state) {
        return state.getOrdinalChar() == this.ordinal;
    }
    
    @Override
    public Mask inverse() {
        return new InverseSingleBlockStateMask(this.getExtent(), BlockState.getFromOrdinal(this.ordinal));
    }
    
    @Override
    public boolean replacesAir() {
        return this.isAir;
    }
    
    @Override
    public Mask tryCombine(final Mask mask) {
        if (!(mask instanceof ABlockMask)) {
            return null;
        }
        final ABlockMask other = (ABlockMask)mask;
        if (other.test(BlockState.getFromOrdinal(this.ordinal))) {
            return this;
        }
        return Masks.alwaysFalse();
    }
    
    @Override
    public Mask copy() {
        return new SingleBlockStateMask(this.getExtent(), this.ordinal, this.isAir);
    }
}
