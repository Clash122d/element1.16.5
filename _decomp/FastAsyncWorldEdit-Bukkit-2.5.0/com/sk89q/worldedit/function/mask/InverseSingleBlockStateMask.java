// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.fastasyncworldedit.core.function.mask.SingleBlockStateMask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.function.mask.ABlockMask;

public class InverseSingleBlockStateMask extends ABlockMask
{
    private final char ordinal;
    private final boolean isAir;
    
    public BlockState getBlockState() {
        return BlockState.getFromOrdinal(this.ordinal);
    }
    
    public InverseSingleBlockStateMask(final Extent extent, final BlockState state) {
        super(extent);
        this.isAir = state.isAir();
        this.ordinal = state.getOrdinalChar();
    }
    
    private InverseSingleBlockStateMask(final Extent extent, final char ordinal, final boolean isAir) {
        super(extent);
        this.ordinal = ordinal;
        this.isAir = isAir;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        final int test = this.getExtent().getBlock(vector).getOrdinal();
        return (!this.isAir || test != 0) && this.ordinal != test;
    }
    
    @Override
    public final boolean test(final BlockState state) {
        final int test = state.getOrdinalChar();
        return (!this.isAir || test != 0) && test != this.ordinal;
    }
    
    @Override
    public Mask inverse() {
        return new SingleBlockStateMask(this.getExtent(), BlockState.getFromOrdinal(this.ordinal));
    }
    
    @Override
    public Mask copy() {
        return new InverseSingleBlockStateMask(this.getExtent(), this.ordinal, this.isAir);
    }
}
