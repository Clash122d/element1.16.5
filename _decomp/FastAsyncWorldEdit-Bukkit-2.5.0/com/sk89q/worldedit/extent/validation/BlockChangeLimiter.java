// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.validation;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class BlockChangeLimiter extends AbstractDelegateExtent
{
    private int limit;
    private int count;
    
    public BlockChangeLimiter(final Extent extent, final int limit) {
        super(extent);
        this.count = 0;
        this.setLimit(limit);
    }
    
    public int getLimit() {
        return this.limit;
    }
    
    public void setLimit(final int limit) {
        Preconditions.checkArgument(limit >= -1, (Object)"limit >= -1 required");
        this.limit = limit;
    }
    
    public int getCount() {
        return this.count;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        if (this.limit >= 0) {
            if (this.count >= this.limit) {
                throw new MaxChangedBlocksException(this.limit);
            }
            ++this.count;
        }
        return super.setBlock(location, block);
    }
}
