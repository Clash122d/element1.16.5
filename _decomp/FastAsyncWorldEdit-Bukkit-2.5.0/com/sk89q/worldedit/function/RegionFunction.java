// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function;

import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.queue.Filter;

public interface RegionFunction extends Filter
{
    boolean apply(final BlockVector3 position) throws WorldEditException;
    
    default void applyBlock(final FilterBlock block) {
        this.apply(block);
    }
}
