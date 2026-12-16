// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.validation;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class DataValidatorExtent extends AbstractDelegateExtent
{
    private final World world;
    
    public DataValidatorExtent(final Extent extent, final World world) {
        super(extent);
        Preconditions.checkNotNull((Object)world);
        this.world = world;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        final int y = location.getBlockY();
        final BlockType type = block.getBlockType();
        return y >= this.world.getMinY() && y <= this.world.getMaxY() && type != null && super.setBlock(location, block);
    }
}
