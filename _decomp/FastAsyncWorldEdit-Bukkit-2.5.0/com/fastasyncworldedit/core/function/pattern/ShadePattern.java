// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.fastasyncworldedit.core.util.TextureHolder;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.TextureUtil;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class ShadePattern extends AbstractPattern
{
    private final TextureUtil util;
    private final Extent extent;
    private final boolean darken;
    
    public ShadePattern(final Extent extent, final TextureHolder holder, final boolean darken) {
        Preconditions.checkNotNull((Object)extent);
        this.extent = extent;
        this.util = holder.getTextureUtil();
        this.darken = darken;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        final BlockType block = this.extent.getBlock(position).getBlockType();
        BlockType type;
        if (block == BlockTypes.GRASS_BLOCK) {
            final int color = this.util.getColor(this.extent.getBiome(position));
            type = (this.darken ? this.util.getDarkerBlock(color) : this.util.getLighterBlock(color));
        }
        else {
            type = (this.darken ? this.util.getDarkerBlock(block) : this.util.getLighterBlock(block));
        }
        return type.getDefaultState().toBaseBlock();
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        final BlockType type = get.getBlock(extent).getBlockType();
        BlockType newType;
        if (type == BlockTypes.GRASS_BLOCK) {
            final int color = this.util.getColor(extent.getBiome(get));
            newType = (this.darken ? this.util.getDarkerBlock(color) : this.util.getLighterBlock(color));
        }
        else {
            newType = (this.darken ? this.util.getDarkerBlock(type) : this.util.getLighterBlock(type));
        }
        return type != newType && set.setBlock(extent, newType.getDefaultState());
    }
}
