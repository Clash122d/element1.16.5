// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Set;
import java.util.HashSet;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.block.BlockTypes;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Collection;
import com.sk89q.worldedit.extent.Extent;

public class BlockTypeMask extends AbstractExtentMask
{
    private final boolean[] types;
    private boolean hasAir;
    
    public BlockTypeMask(final Extent extent, @Nonnull final Collection<BlockType> blocks) {
        this(extent, (BlockType[])blocks.toArray(new BlockType[0]));
    }
    
    public BlockTypeMask(final Extent extent, @Nonnull final BlockType... block) {
        super(extent);
        this.types = new boolean[BlockTypes.size()];
        for (final BlockType type : block) {
            this.add(type);
        }
    }
    
    private BlockTypeMask(final Extent extent, final boolean[] types, final boolean hasAir) {
        super(extent);
        this.types = types;
        this.hasAir = hasAir;
    }
    
    public void add(@Nonnull final Collection<BlockType> blocks) {
        Preconditions.checkNotNull((Object)blocks);
        for (final BlockType type : blocks) {
            this.add(type);
        }
    }
    
    public void add(@Nonnull final BlockType... block) {
        for (final BlockType type : block) {
            if (!this.hasAir && (type == BlockTypes.AIR || type == BlockTypes.CAVE_AIR || type == BlockTypes.VOID_AIR)) {
                this.hasAir = true;
            }
            this.types[type.getInternalId()] = true;
        }
    }
    
    public Collection<BlockType> getBlocks() {
        final Set<BlockType> blocks = new HashSet<BlockType>();
        for (int i = 0; i < this.types.length; ++i) {
            if (this.types[i]) {
                blocks.add(BlockTypes.get(i));
            }
        }
        return blocks;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return this.test(this.getExtent().getBlock(vector).getBlockType());
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        return this.test(extent.getBlock(vector).getBlockType());
    }
    
    @Override
    public boolean replacesAir() {
        return this.hasAir;
    }
    
    public boolean test(final BlockType block) {
        return this.types[block.getInternalId()];
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return null;
    }
    
    @Override
    public Mask copy() {
        return new BlockTypeMask(this.getExtent(), this.types.clone(), this.hasAir);
    }
}
