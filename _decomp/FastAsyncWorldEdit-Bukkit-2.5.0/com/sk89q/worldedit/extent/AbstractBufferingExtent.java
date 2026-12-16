// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent;

import javax.annotation.Nullable;
import com.sk89q.worldedit.internal.util.NonAbstractForCompatibility;
import com.sk89q.worldedit.internal.util.DeprecationUtil;
import java.util.Optional;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;

public abstract class AbstractBufferingExtent extends AbstractDelegateExtent
{
    protected AbstractBufferingExtent(final Extent extent) {
        super(extent);
    }
    
    @Override
    public abstract <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 location, final T block) throws WorldEditException;
    
    protected final <T extends BlockStateHolder<T>> boolean setDelegateBlock(final BlockVector3 location, final T block) throws WorldEditException {
        return super.setBlock(location, block);
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        final BaseBlock block = this.getBufferedFullBlock(position);
        if (block == null) {
            return super.getBlock(position);
        }
        return block.toImmutableState();
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        final BaseBlock block = this.getBufferedFullBlock(position);
        if (block == null) {
            return super.getFullBlock(position);
        }
        return block;
    }
    
    @Deprecated
    protected Optional<BaseBlock> getBufferedBlock(final BlockVector3 position) {
        throw new IllegalStateException("Invalid BufferingExtent provided. Must override `getBufferedFullBlock(BlockVector3)`.");
    }
    
    @NonAbstractForCompatibility(delegateName = "getBufferedBlock", delegateParams = { BlockVector3.class })
    @Nullable
    protected BaseBlock getBufferedFullBlock(final BlockVector3 position) {
        DeprecationUtil.checkDelegatingOverride(this.getClass());
        return this.getBufferedBlock(position).orElse(null);
    }
}
