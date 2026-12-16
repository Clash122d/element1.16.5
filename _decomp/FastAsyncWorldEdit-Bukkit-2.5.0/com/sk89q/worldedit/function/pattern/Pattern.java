// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.internal.util.NonAbstractForCompatibility;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.queue.Filter;

public interface Pattern extends Filter
{
    @Deprecated
    @NonAbstractForCompatibility(delegateName = "applyBlock", delegateParams = { BlockVector3.class })
    default BaseBlock apply(final BlockVector3 position) {
        return this.applyBlock(position);
    }
    
    default boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        return set.setFullBlock(extent, this.applyBlock(get));
    }
    
    default void applyBlock(final FilterBlock block) {
        this.apply(block, block, block);
    }
    
    BaseBlock applyBlock(final BlockVector3 position);
}
