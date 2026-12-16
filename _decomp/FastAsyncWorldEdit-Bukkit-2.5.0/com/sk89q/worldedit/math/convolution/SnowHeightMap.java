// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.convolution;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.registry.state.Property;

public class SnowHeightMap
{
    private static final Property<Integer> LAYERS;
    private final float[] data;
    private final int width;
    private final int height;
    private final Region region;
    private final EditSession session;
    
    public SnowHeightMap(final EditSession session, final Region region, @Nullable final Mask mask) {
        Preconditions.checkNotNull((Object)session);
        Preconditions.checkNotNull((Object)region);
        this.session = session;
        this.region = region;
        this.width = region.getWidth();
        this.height = region.getLength();
        final int minX = region.getMinimumPoint().getBlockX();
        final int minY = region.getMinimumPoint().getBlockY();
        final int minZ = region.getMinimumPoint().getBlockZ();
        final int maxY = region.getMaximumPoint().getBlockY();
        this.data = new float[this.width * this.height];
        for (int z = 0; z < this.height; ++z) {
            for (int x = 0; x < this.width; ++x) {
                int highestBlockY;
                if (mask != null) {
                    highestBlockY = session.getHighestTerrainBlock(x + minX, z + minZ, minY, maxY, mask);
                }
                else {
                    highestBlockY = session.getHighestTerrainBlock(x + minX, z + minZ, minY, maxY);
                }
                final BlockState upper = session.getBlock(x + minX, highestBlockY + 1, z + minZ);
                if (upper.getBlockType() == BlockTypes.SNOW) {
                    final Integer amountLayers = upper.getState(SnowHeightMap.LAYERS);
                    this.data[z * this.width + x] = highestBlockY + 1 + (amountLayers - 1.0f) / 8.0f;
                }
                else {
                    final BlockState block = session.getBlock(x + minX, highestBlockY, z + minZ);
                    if (block.getBlockType().getMaterial().isAir()) {
                        this.data[z * this.width + x] = (float)highestBlockY;
                    }
                    else {
                        this.data[z * this.width + x] = (float)(highestBlockY + 1);
                    }
                }
            }
        }
    }
    
    public float[] applyFilter(final HeightMapFilter filter, final int iterations) {
        Preconditions.checkNotNull((Object)filter);
        float[] newData = new float[this.data.length];
        System.arraycopy(this.data, 0, newData, 0, this.data.length);
        for (int i = 0; i < iterations; ++i) {
            newData = filter.filter(newData, this.width, this.height, 0.0625f);
        }
        return newData;
    }
    
    public int applyChanges(final float[] data, final int layerBlocks) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)data);
        final BlockVector3 minY = this.region.getMinimumPoint();
        final int originX = minY.getBlockX();
        final int originY = minY.getBlockY();
        final int originZ = minY.getBlockZ();
        final int maxY = this.region.getMaximumPoint().getBlockY();
        final BlockState fillerAir = BlockTypes.AIR.getDefaultState();
        final BlockState fillerSnow = BlockTypes.SNOW_BLOCK.getDefaultState();
        int blocksChanged = 0;
        for (int z = 0; z < this.height; ++z) {
            for (int x = 0; x < this.width; ++x) {
                final int index = z * this.width + x;
                final float curHeight = this.data[index];
                if (curHeight != originY) {
                    final float newHeight = Math.min((float)maxY, data[index]);
                    final int xr = x + originX;
                    final int zr = z + originZ;
                    final double scale = (curHeight - originY) / (double)(newHeight - originY);
                    if (newHeight >= curHeight) {
                        final BlockState existing = this.session.getBlock(xr, (int)Math.floor(curHeight), zr);
                        if (!existing.getBlockType().getMaterial().isLiquid()) {
                            this.setSnowLayer(xr, zr, newHeight);
                            ++blocksChanged;
                            for (int y = (int)Math.floor(newHeight - 1.0f - originY); y >= 0; --y) {
                                if (y >= Math.floor(newHeight - 1.0f - originY - layerBlocks)) {
                                    this.session.setBlock(xr, originY + y, zr, fillerSnow);
                                }
                                else {
                                    final int copyFrom = (int)Math.floor(y * scale);
                                    final BlockState block = this.session.getBlock(xr, originY + copyFrom, zr);
                                    this.session.setBlock(xr, originY + y, zr, block);
                                }
                                ++blocksChanged;
                            }
                        }
                    }
                    else {
                        for (int y2 = 0; y2 < (int)Math.floor(newHeight - originY); ++y2) {
                            if (y2 >= (int)Math.floor(newHeight - originY - layerBlocks)) {
                                this.session.setBlock(xr, originY + y2, zr, fillerSnow);
                            }
                            else {
                                final int copyFrom2 = (int)Math.floor(y2 * scale);
                                final BlockState block2 = this.session.getBlock(xr, originY + copyFrom2, zr);
                                this.session.setBlock(xr, originY + y2, zr, block2);
                            }
                            ++blocksChanged;
                        }
                        this.setSnowLayer(xr, zr, newHeight);
                        ++blocksChanged;
                        for (int y2 = (int)Math.floor(newHeight + 1.0f); y2 <= Math.floor(curHeight); ++y2) {
                            this.session.setBlock(xr, y2, zr, fillerAir);
                            ++blocksChanged;
                        }
                    }
                }
            }
        }
        return blocksChanged;
    }
    
    private void setSnowLayer(final int x, final int z, final float newHeight) throws MaxChangedBlocksException {
        final int y = (int)Math.floor(newHeight);
        final int numOfLayers = (int)((newHeight - y) * 8.0f) + 1;
        this.session.setBlock(x, y, z, BlockTypes.SNOW.getDefaultState().with(SnowHeightMap.LAYERS, Integer.valueOf(numOfLayers)));
    }
    
    static {
        LAYERS = BlockTypes.SNOW.getProperty("layers");
    }
}
