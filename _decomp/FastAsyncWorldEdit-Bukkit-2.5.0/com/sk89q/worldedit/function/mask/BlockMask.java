// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import java.util.List;
import com.fastasyncworldedit.core.function.mask.SingleBlockTypeMask;
import com.fastasyncworldedit.core.function.mask.SingleBlockStateMask;
import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Collections;
import com.fastasyncworldedit.core.world.block.BlanketBaseBlock;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Iterator;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.function.Predicate;
import java.util.Arrays;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Collection;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.NullExtent;
import com.fastasyncworldedit.core.function.mask.ABlockMask;

public class BlockMask extends ABlockMask
{
    private final boolean[] ordinals;
    
    public BlockMask() {
        this(new NullExtent());
    }
    
    public BlockMask(final Extent extent) {
        this(extent, new boolean[BlockTypesCache.states.length]);
    }
    
    public BlockMask(final Extent extent, final boolean[] ordinals) {
        super((extent == null) ? new NullExtent() : extent);
        this.ordinals = ordinals;
    }
    
    @Deprecated
    public BlockMask(final Extent extent, final Collection<BaseBlock> blocks) {
        this(extent);
        Preconditions.checkNotNull((Object)blocks);
        this.add(blocks);
    }
    
    public BlockMask(final Extent extent, final BaseBlock... block) {
        this(extent, Arrays.asList((BaseBlock[])Preconditions.checkNotNull((Object)block)));
    }
    
    public BlockMask add(final Predicate<BlockState> predicate) {
        for (int i = 0; i < this.ordinals.length; ++i) {
            if (!this.ordinals[i]) {
                final BlockState state = BlockTypesCache.states[i];
                if (state != null) {
                    this.ordinals[i] = predicate.test(state);
                }
            }
        }
        return this;
    }
    
    public BlockMask add(final BlockState... states) {
        this.addStates(Arrays.asList(states));
        return this;
    }
    
    public BlockMask remove(final BlockState... states) {
        for (final BlockState state : states) {
            this.ordinals[state.getOrdinal()] = false;
        }
        return this;
    }
    
    public BlockMask clear() {
        Arrays.fill(this.ordinals, false);
        return this;
    }
    
    public boolean isEmpty() {
        for (final boolean value : this.ordinals) {
            if (value) {
                return false;
            }
        }
        return true;
    }
    
    private BlockMask addStates(final Collection<BlockState> states) {
        for (final BlockState state : states) {
            this.ordinals[state.getOrdinal()] = true;
        }
        return this;
    }
    
    public BlockMask add(final BlockType... types) {
        this.addTypes(Arrays.asList(types));
        return this;
    }
    
    private BlockMask addTypes(final Collection<BlockType> types) {
        for (final BlockType type : types) {
            for (final BlockState state : type.getAllStates()) {
                this.ordinals[state.getOrdinal()] = true;
            }
        }
        return this;
    }
    
    @Deprecated
    public void add(final Collection<BaseBlock> blocks) {
        Preconditions.checkNotNull((Object)blocks);
        for (final BaseBlock block : blocks) {
            if (block instanceof BlanketBaseBlock) {
                for (final BlockState state : block.getBlockType().getAllStates()) {
                    this.ordinals[state.getOrdinal()] = true;
                }
            }
            else {
                this.add(block.toBlockState());
            }
        }
    }
    
    public void add(final BaseBlock... block) {
        this.add(Arrays.asList((BaseBlock[])Preconditions.checkNotNull((Object)block)));
    }
    
    public Collection<BaseBlock> getBlocks() {
        return (Collection<BaseBlock>)Collections.emptyList();
    }
    
    @Override
    public boolean test(final BlockState state) {
        return this.ordinals[state.getOrdinal()] || (this.replacesAir() && state.getOrdinal() == 0);
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        final int test = this.getExtent().getBlock(vector).getOrdinal();
        return this.ordinals[test] || (this.replacesAir() && test == 0);
    }
    
    @Override
    public boolean replacesAir() {
        return this.ordinals[1] || this.ordinals[2] || this.ordinals[3];
    }
    
    @Override
    public Mask tryCombine(final Mask mask) {
        if (mask instanceof final ABlockMask other) {
            boolean modified = false;
            boolean hasAny = false;
            for (int i = 0; i < this.ordinals.length; ++i) {
                if (this.ordinals[i]) {
                    final boolean result = other.test(BlockState.getFromOrdinal(i));
                    hasAny |= result;
                    modified |= !result;
                    this.ordinals[i] = result;
                }
            }
            if (modified) {
                if (!hasAny) {
                    return Masks.alwaysFalse();
                }
                return this;
            }
        }
        return null;
    }
    
    @Override
    public Mask tryOr(final Mask mask) {
        if (mask instanceof final ABlockMask other) {
            boolean modified = false;
            for (int i = 0; i < this.ordinals.length; ++i) {
                if (!this.ordinals[i]) {
                    final boolean result = other.test(BlockState.getFromOrdinal(i));
                    modified |= result;
                    this.ordinals[i] = result;
                }
            }
            if (modified) {
                return this;
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return null;
    }
    
    @Override
    public Mask tryOptimize() {
        int setStates = 0;
        BlockState setState = null;
        BlockState unsetState = null;
        int totalStates = 0;
        int setTypes = 0;
        BlockType setType = null;
        BlockType unsetType = null;
        int totalTypes = 0;
        for (final BlockType type : BlockTypesCache.values) {
            if (type != null) {
                ++totalTypes;
                boolean hasAll = true;
                boolean hasAny = false;
                final List<BlockState> all = type.getAllStates();
                for (final BlockState state : all) {
                    ++totalStates;
                    final boolean result = this.test(state);
                    hasAll &= result;
                    hasAny |= result;
                }
                if (hasAll) {
                    ++setTypes;
                    setType = type;
                    setStates += all.size();
                    setState = type.getDefaultState();
                }
                else if (hasAny) {
                    for (final BlockState state : all) {
                        if (this.test(state)) {
                            ++setStates;
                            setState = state;
                        }
                        else {
                            unsetState = state;
                        }
                    }
                }
                else if (all.size() == 1) {
                    unsetState = all.get(0);
                }
                else {
                    unsetType = type;
                }
            }
        }
        if (setStates == 0) {
            return Masks.alwaysFalse();
        }
        if (setStates == totalStates) {
            return Masks.alwaysTrue();
        }
        if (setStates == 1) {
            return new SingleBlockStateMask(this.getExtent(), setState);
        }
        if (setStates == totalStates - 1) {
            if (unsetState != null) {
                return new InverseSingleBlockStateMask(this.getExtent(), unsetState);
            }
            throw new IllegalArgumentException("unsetState cannot be null when passed to InverseSingleBlockStateMask");
        }
        else {
            if (setTypes == 1) {
                return new SingleBlockTypeMask(this.getExtent(), setType);
            }
            if (setTypes != totalTypes - 1) {
                return null;
            }
            if (unsetType != null) {
                return new InverseSingleBlockTypeMask(this.getExtent(), unsetType);
            }
            throw new IllegalArgumentException("unsetType cannot be null when passed to InverseSingleBlockTypeMask");
        }
    }
    
    @Override
    public Mask inverse() {
        final boolean[] cloned = new boolean[this.ordinals.length];
        for (int i = 0; i < cloned.length; ++i) {
            cloned[i] = !this.ordinals[i];
        }
        if (this.replacesAir()) {
            cloned[1] = (cloned[0] = false);
            cloned[3] = (cloned[2] = false);
        }
        return new BlockMask(this.getExtent(), cloned);
    }
    
    @Override
    public Mask copy() {
        return new BlockMask(this.getExtent(), this.ordinals.clone());
    }
}
