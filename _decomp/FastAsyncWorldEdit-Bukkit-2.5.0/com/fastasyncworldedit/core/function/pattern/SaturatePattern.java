// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockType;
import com.fastasyncworldedit.core.util.TextureUtil;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import java.awt.Color;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.TextureHolder;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class SaturatePattern extends AbstractPattern
{
    private final TextureHolder holder;
    private final int color;
    private final Extent extent;
    
    public SaturatePattern(final Extent extent, final TextureHolder holder, final int r, final int g, final int b, final int a) {
        this.extent = extent;
        this.holder = holder;
        this.color = new Color(MathMan.clamp(r, 0, 255), MathMan.clamp(g, 0, 255), MathMan.clamp(b, 0, 255), MathMan.clamp(a, 0, 255)).getRGB();
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        final BlockType type = this.extent.getBlock(position).getBlockType();
        final TextureUtil util = this.holder.getTextureUtil();
        int currentColor;
        if (type == BlockTypes.GRASS_BLOCK) {
            currentColor = this.holder.getTextureUtil().getColor(this.extent.getBiome(position));
        }
        else {
            currentColor = this.holder.getTextureUtil().getColor(type);
        }
        final int newColor = TextureUtil.multiplyColor(currentColor, this.color);
        return util.getNearestBlock(newColor).getDefaultState().toBaseBlock();
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        final BlockType type = get.getBlock(extent).getBlockType();
        final TextureUtil util = this.holder.getTextureUtil();
        int currentColor;
        if (type == BlockTypes.GRASS_BLOCK) {
            currentColor = this.holder.getTextureUtil().getColor(extent.getBiome(get));
        }
        else {
            currentColor = this.holder.getTextureUtil().getColor(type);
        }
        if (currentColor == 0) {
            return false;
        }
        final int newColor = TextureUtil.multiplyColor(currentColor, this.color);
        final BlockType newBlock = util.getNearestBlock(newColor);
        return newBlock != null && !newBlock.equals(type) && set.setBlock(extent, newBlock.getDefaultState());
    }
}
