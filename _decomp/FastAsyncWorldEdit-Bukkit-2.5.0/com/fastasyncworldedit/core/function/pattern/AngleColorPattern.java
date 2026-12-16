// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.TextureHolder;

public class AngleColorPattern extends AnglePattern
{
    protected transient TextureHolder holder;
    
    public AngleColorPattern(final Extent extent, final TextureHolder holder, final int distance) {
        super(extent, distance);
        this.holder = holder.getTextureUtil();
    }
    
    private int getColor(final int color, final int slope) {
        if (slope == 0) {
            return color;
        }
        final double newFactor = 1.0 - Math.min(1.0, slope * this.factor);
        final int newRed = (int)((color >> 16 & 0xFF) * newFactor);
        final int newGreen = (int)((color >> 8 & 0xFF) * newFactor);
        final int newBlue = (int)((color >> 0 & 0xFF) * newFactor);
        return ((color >> 24 & 0xFF) << 24) + (newRed << 16) + (newGreen << 8) + (newBlue << 0);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> int getSlope(final T block, final BlockVector3 vector, final Extent extent) {
        final int slope = super.getSlope(block, vector, extent);
        if (slope != -1) {
            final int x = vector.getBlockX();
            final int y = vector.getBlockY();
            final int z = vector.getBlockZ();
            final int height = extent.getNearestSurfaceTerrainBlock(x, z, y, this.minY, this.maxY);
            if (height > this.minY) {
                final BlockState below = extent.getBlock(x, height - 1, z);
                if (!below.getBlockType().getMaterial().isMovementBlocker()) {
                    return Integer.MAX_VALUE;
                }
            }
        }
        return slope;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        final BaseBlock block = this.extent.getFullBlock(position);
        final int slope = this.getSlope(block, position, this.extent);
        if (slope == -1) {
            return block;
        }
        final BlockType type = block.getBlockType();
        int color;
        if (type == BlockTypes.GRASS_BLOCK) {
            color = this.holder.getTextureUtil().getColor(this.extent.getBiome(position));
        }
        else {
            color = this.holder.getTextureUtil().getColor(type);
        }
        if (color == 0) {
            return block;
        }
        final int newColor = this.getColor(color, slope);
        return this.holder.getTextureUtil().getNearestBlock(newColor).getDefaultState().toBaseBlock();
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        final BlockState block = get.getBlock(extent);
        final int slope = this.getSlope(block, get, extent);
        if (slope == -1) {
            return false;
        }
        final BlockType type = block.getBlockType();
        int color;
        if (type == BlockTypes.GRASS_BLOCK) {
            color = this.holder.getTextureUtil().getColor(extent.getBiome(get));
        }
        else {
            color = this.holder.getTextureUtil().getColor(type);
        }
        if (color == 0) {
            return false;
        }
        final int newColor = this.getColor(color, slope);
        final BlockType newBlock = this.holder.getTextureUtil().getNearestBlock(newColor);
        return newBlock != null && set.setBlock(extent, newBlock.getDefaultState());
    }
}
