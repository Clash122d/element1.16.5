// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import java.util.function.BiConsumer;
import java.util.Objects;
import java.util.HashMap;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.blocks.Blocks;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.collect.Maps;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.registry.state.Property;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Map;

@Deprecated
public class BlockStateMask extends AbstractExtentMask
{
    private final Map<String, String> states;
    private final boolean strict;
    private final Map<BlockType, Map<Property<Object>, Object>> cache;
    
    public BlockStateMask(final Extent extent, final Map<String, String> states, final boolean strict) {
        super(extent);
        this.cache = Maps.newHashMap();
        this.states = states;
        this.strict = strict;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return this.test(this.getExtent().getBlock(vector));
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        return this.test(extent.getBlock(vector));
    }
    
    public boolean test(final BlockState block) {
        final Map<Property<Object>, Object> checkProps = this.cache.computeIfAbsent(block.getBlockType(), b -> Blocks.resolveProperties(this.states, b));
        return (!this.strict || !checkProps.isEmpty()) && checkProps.entrySet().stream().allMatch(entry -> block.getState(entry.getKey()) == entry.getValue());
    }
    
    @Override
    public boolean replacesAir() {
        return this.test(BlockTypes.AIR.getDefaultState()) || this.test(BlockTypes.CAVE_AIR.getDefaultState()) || this.test(BlockTypes.VOID_AIR.getDefaultState());
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return null;
    }
    
    @Override
    public Mask copy() {
        final Map<String, String> statesClone = new HashMap<String, String>();
        final Map<String, String> states = this.states;
        final Map<String, String> obj = statesClone;
        Objects.requireNonNull((HashMap)obj);
        states.forEach(obj::put);
        return new BlockStateMask(this.getExtent(), statesClone, this.strict);
    }
}
