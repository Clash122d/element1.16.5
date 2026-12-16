// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BaseBlock;

@Deprecated
public class BlockPattern extends AbstractPattern
{
    private BaseBlock block;
    
    public BlockPattern(final BlockStateHolder<?> block) {
        this.setBlock(block);
    }
    
    public BaseBlock getBlock() {
        return this.block;
    }
    
    public void setBlock(final BlockStateHolder<?> block) {
        Preconditions.checkNotNull((Object)block);
        this.block = block.toBaseBlock();
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        return this.block;
    }
}
