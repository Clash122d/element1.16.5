// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import java.util.Iterator;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.blocks.Blocks;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.collect.Maps;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.registry.state.Property;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Map;

public class StateApplyingPattern extends AbstractExtentPattern
{
    private final Map<String, String> states;
    private final Map<BlockType, Map<Property<Object>, Object>> cache;
    
    public StateApplyingPattern(final Extent extent, final Map<String, String> statesToSet) {
        super(extent);
        this.cache = Maps.newHashMap();
        this.states = statesToSet;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        BlockState block = this.getExtent().getBlock(position);
        for (final Map.Entry<Property<Object>, Object> entry : this.cache.computeIfAbsent(block.getBlockType(), b -> Blocks.resolveProperties(this.states, b)).entrySet()) {
            if (block.getBlockType().hasProperty(entry.getKey().getKey())) {
                block = block.with((Property<Object>)entry.getKey(), entry.getValue());
            }
        }
        return block.toBaseBlock();
    }
}
