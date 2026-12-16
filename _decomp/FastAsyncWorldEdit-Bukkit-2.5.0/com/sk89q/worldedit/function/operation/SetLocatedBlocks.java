// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.operation;

import com.sk89q.worldedit.WorldEditException;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.LocatedBlock;
import com.sk89q.worldedit.extent.Extent;

public class SetLocatedBlocks implements Operation
{
    private final Extent extent;
    private final Iterable<LocatedBlock> blocks;
    
    public SetLocatedBlocks(final Extent extent, final Iterable<LocatedBlock> blocks) {
        this.extent = (Extent)Preconditions.checkNotNull((Object)extent);
        this.blocks = (Iterable)Preconditions.checkNotNull((Object)blocks);
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        for (final LocatedBlock block : this.blocks) {
            this.extent.setBlock(block.getLocation(), block.getBlock());
        }
        return null;
    }
    
    @Override
    public void cancel() {
    }
}
