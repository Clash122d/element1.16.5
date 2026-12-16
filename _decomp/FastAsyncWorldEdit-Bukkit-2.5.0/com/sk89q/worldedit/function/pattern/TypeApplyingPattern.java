// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockState;

public class TypeApplyingPattern extends AbstractExtentPattern
{
    private final BlockState blockState;
    
    public TypeApplyingPattern(final Extent extent, final BlockState blockState) {
        super(extent);
        this.blockState = blockState;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        final BlockState oldBlock = this.getExtent().getBlock(position);
        final BlockState newBlock = this.blockState.withProperties(oldBlock);
        return newBlock.toBaseBlock();
    }
}
