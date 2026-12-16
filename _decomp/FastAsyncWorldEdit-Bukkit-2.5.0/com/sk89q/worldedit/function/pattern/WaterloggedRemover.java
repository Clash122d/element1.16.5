// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockType;
import com.fastasyncworldedit.core.registry.state.PropertyKey;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BlockState;
import java.lang.ref.SoftReference;

public class WaterloggedRemover extends AbstractExtentPattern
{
    private static SoftReference<BlockState[]> cache;
    private final BlockState[] remap;
    
    private synchronized BlockState[] getRemap() {
        BlockState[] remap = WaterloggedRemover.cache.get();
        if (remap != null) {
            return remap;
        }
        WaterloggedRemover.cache = new SoftReference<BlockState[]>(remap = new BlockState[BlockTypesCache.states.length]);
        for (int i = 0; i < remap.length; ++i) {
            final BlockState state = BlockTypesCache.states[i];
            final BlockType type = state.getBlockType();
            if (type.hasProperty(PropertyKey.WATERLOGGED)) {
                if (state.getState(PropertyKey.WATERLOGGED) == Boolean.TRUE) {
                    remap[i] = state.with(PropertyKey.WATERLOGGED, Boolean.valueOf(false));
                }
            }
        }
        return remap;
    }
    
    public WaterloggedRemover(final Extent extent) {
        super(extent);
        this.remap = this.getRemap();
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        final BaseBlock block = this.getExtent().getFullBlock(position);
        final BlockState newState = this.remap[block.getOrdinal()];
        if (newState != null) {
            return newState.toBaseBlock(block.getNbtData());
        }
        return BlockTypes.AIR.getDefaultState().toBaseBlock();
    }
    
    static {
        WaterloggedRemover.cache = new SoftReference<BlockState[]>(null);
    }
}
