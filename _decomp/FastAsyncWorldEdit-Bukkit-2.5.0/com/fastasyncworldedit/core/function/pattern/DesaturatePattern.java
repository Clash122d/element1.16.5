// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.util.TextureUtil;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.TextureHolder;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class DesaturatePattern extends AbstractPattern
{
    private final TextureHolder holder;
    private final Extent extent;
    private final double value;
    
    public DesaturatePattern(final Extent extent, final TextureHolder holder, final double value) {
        this.extent = extent;
        this.holder = holder;
        this.value = Math.max(0.0, Math.min(1.0, value));
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        final BlockType type = this.extent.getBlock(position).getBlockType();
        final TextureUtil util = this.holder.getTextureUtil();
        int color;
        if (type == BlockTypes.GRASS_BLOCK) {
            color = this.holder.getTextureUtil().getColor(this.extent.getBiome(position));
        }
        else {
            color = this.holder.getTextureUtil().getColor(type);
        }
        return util.getNearestBlock(color).getDefaultState().toBaseBlock();
    }
    
    private int getColor(final int color) {
        final int r = color >> 16 & 0xFF;
        final int g = color >> 8 & 0xFF;
        final int b = color >> 0 & 0xFF;
        final int alpha = color >> 24 & 0xFF;
        final double l = 0.3f * r + 0.6f * g + 0.1f * b;
        final int red = (int)(r + this.value * (l - r));
        final int green = (int)(g + this.value * (l - g));
        final int blue = (int)(b + this.value * (l - b));
        return (alpha << 24) + (red << 16) + (green << 8) + (blue << 0);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        final BlockType type = get.getBlock(extent).getBlockType();
        final TextureUtil util = this.holder.getTextureUtil();
        int color;
        if (type == BlockTypes.GRASS_BLOCK) {
            color = this.holder.getTextureUtil().getColor(extent.getBiome(get));
        }
        else {
            color = this.holder.getTextureUtil().getColor(type);
        }
        final int newColor = this.getColor(color);
        if (newColor == color) {
            return false;
        }
        final BlockType newType = util.getNextNearestBlock(newColor);
        return !type.equals(newType) && set.setBlock(extent, newType.getDefaultState());
    }
}
