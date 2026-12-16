// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.buffer;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.collection.BlockMap;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import com.sk89q.worldedit.extent.AbstractBufferingExtent;

public class ExtentBuffer extends AbstractBufferingExtent
{
    private final Map<BlockVector3, BaseBlock> buffer;
    private final Mask mask;
    
    public ExtentBuffer(final Extent delegate) {
        this(delegate, Masks.alwaysTrue());
    }
    
    public ExtentBuffer(final Extent delegate, final Mask mask) {
        super(delegate);
        this.buffer = (Map<BlockVector3, BaseBlock>)BlockMap.create();
        Preconditions.checkNotNull((Object)delegate);
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    @Override
    protected BaseBlock getBufferedFullBlock(final BlockVector3 position) {
        if (this.mask.test(position)) {
            return this.buffer.computeIfAbsent(position, pos -> this.getExtent().getFullBlock(pos));
        }
        return null;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 location, final T block) throws WorldEditException {
        if (this.mask.test(location)) {
            this.buffer.put(location, block.toBaseBlock());
            return true;
        }
        return false;
    }
}
