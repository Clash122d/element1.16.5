// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.convolution;

import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.registry.state.PropertyGroup;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.MaxChangedBlocksException;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.regions.Regions;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.regions.Region;

public class HeightMap
{
    private final boolean layers;
    private final int[] data;
    private final int width;
    private final int height;
    private final Region region;
    private final EditSession session;
    private final int minSessionY;
    private final int maxSessionY;
    
    public HeightMap(final EditSession session, final Region region) {
        this(session, region, (Mask)null, false);
    }
    
    public HeightMap(final EditSession session, final Region region, @Nullable final Mask mask) {
        this(session, region, mask, false);
    }
    
    public HeightMap(final EditSession session, final Region region, @Nullable final Mask mask, final boolean layers) {
        Preconditions.checkNotNull((Object)session);
        Preconditions.checkNotNull((Object)region);
        this.session = session;
        this.region = region;
        this.width = region.getWidth();
        this.height = region.getLength();
        this.layers = layers;
        this.minSessionY = session.getMinY();
        this.maxSessionY = session.getMaxY();
        final int minX = region.getMinimumPoint().getBlockX();
        final int minY = region.getMinimumPoint().getBlockY();
        final int minZ = region.getMinimumPoint().getBlockZ();
        final int maxY = region.getMaximumPoint().getBlockY();
        this.data = new int[this.width * this.height];
        if (layers) {
            final BlockVector3 min = region.getMinimumPoint();
            final int bx = min.getBlockX();
            final int bz = min.getBlockZ();
            final Iterator<BlockVector2> flat = Regions.asFlatRegion(region).asFlatRegion().iterator();
            int layer = session.getMinY();
            while (flat.hasNext()) {
                final BlockVector2 pos = flat.next();
                final int x = pos.getBlockX();
                final int z = pos.getBlockZ();
                layer = session.getNearestSurfaceLayer(x, z, layer + 7 >> 3, session.getMinY(), maxY);
                this.data[(z - bz) * this.width + (x - bx)] = layer;
            }
        }
        else {
            int index = 0;
            for (int z2 = 0; z2 < this.height; ++z2) {
                for (int x2 = 0; x2 < this.width; ++x2, ++index) {
                    if (mask == null) {
                        this.data[index] = session.getHighestTerrainBlock(x2 + minX, z2 + minZ, minY, maxY);
                    }
                    else {
                        this.data[index] = session.getHighestTerrainBlock(x2 + minX, z2 + minZ, minY, maxY, mask);
                    }
                }
            }
        }
    }
    
    public HeightMap(final EditSession session, final Region region, final int[] data, final boolean layers) {
        this.session = session;
        this.region = region;
        this.width = region.getWidth();
        this.height = region.getLength();
        this.data = data;
        this.layers = layers;
        this.minSessionY = session.getMinY();
        this.maxSessionY = session.getMaxY();
    }
    
    public int applyFilter(final HeightMapFilter filter, final int iterations) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)filter);
        int[] newData = new int[this.data.length];
        System.arraycopy(this.data, 0, newData, 0, this.data.length);
        for (int i = 0; i < iterations; ++i) {
            newData = filter.filter(newData, this.width, this.height, 0.5f);
        }
        return this.layers ? this.applyLayers(newData) : this.apply(newData);
    }
    
    public int applyLayers(final int[] data) {
        Preconditions.checkNotNull((Object)data);
        final BlockVector3 min = this.region.getMinimumPoint();
        final int originX = min.getBlockX();
        final int originZ = min.getBlockZ();
        final int maxY = this.region.getMaximumPoint().getBlockY();
        final BlockState fillerAir = BlockTypes.AIR.getDefaultState();
        int blocksChanged = 0;
        BlockStateHolder<BlockState> tmpBlock = BlockTypes.AIR.getDefaultState();
        final int maxY2 = maxY << 4;
        int index = 0;
        for (int z = 0; z < this.height; ++z) {
            final int zr = z + originZ;
            for (int x = 0; x < this.width; ++x) {
                final int curHeight = this.data[index];
                final int newHeight = Math.min(maxY2, data[index++]);
                final int curBlock = curHeight >> 4;
                final int newBlock = newHeight + 15 >> 4;
                final int xr = x + originX;
                if (newHeight > curHeight) {
                    BlockStateHolder<BlockState> existing = this.session.getBlock(xr, curBlock, zr);
                    if (!existing.getBlockType().getMaterial().isLiquid()) {
                        for (int setY = newBlock - 1, getY = curBlock; setY >= curBlock; --setY, --getY) {
                            final BlockStateHolder<BlockState> get = this.session.getBlock(xr, getY, zr);
                            if (get != BlockTypes.AIR.getDefaultState()) {
                                tmpBlock = get;
                            }
                            this.session.setBlock(xr, setY, zr, (Pattern)tmpBlock);
                            ++blocksChanged;
                        }
                        final int setData = newHeight & 0xF;
                        if (setData != 0) {
                            existing = PropertyGroup.LEVEL.set(existing, setData - 1);
                            this.session.setBlock(xr, newBlock, zr, (Pattern)existing);
                            ++blocksChanged;
                        }
                        else {
                            existing = PropertyGroup.LEVEL.set(existing, 15);
                            this.session.setBlock(xr, newBlock, zr, (Pattern)existing);
                            ++blocksChanged;
                        }
                    }
                }
                else if (curHeight > newHeight) {
                    for (int y = newBlock + 1; y <= curHeight + 15 >> 4; ++y) {
                        this.session.setBlock(xr, y, zr, fillerAir);
                        ++blocksChanged;
                    }
                    final int setData2 = newHeight & 0xF;
                    BlockStateHolder<BlockState> existing2 = this.session.getBlock(xr, curBlock, zr);
                    if (setData2 != 0) {
                        existing2 = PropertyGroup.LEVEL.set(existing2, setData2 - 1);
                        this.session.setBlock(xr, newBlock, zr, (Pattern)existing2);
                    }
                    else {
                        existing2 = PropertyGroup.LEVEL.set(existing2, 15);
                        this.session.setBlock(xr, newBlock, zr, (Pattern)existing2);
                    }
                    ++blocksChanged;
                }
            }
        }
        return blocksChanged;
    }
    
    public int apply(final int[] data) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)data);
        final BlockVector3 min = this.region.getMinimumPoint();
        final int originX = min.getBlockX();
        final int originY = min.getBlockY();
        final int originZ = min.getBlockZ();
        final int maxY = this.region.getMaximumPoint().getBlockY();
        final BlockState fillerAir = BlockTypes.AIR.getDefaultState();
        int blocksChanged = 0;
        BlockState tmpBlock = BlockTypes.AIR.getDefaultState();
        int index = 0;
        for (int z = 0; z < this.height; ++z) {
            final int zr = z + originZ;
            for (int x = 0; x < this.width; ++x, ++index) {
                final int curHeight = this.data[index];
                final int newHeight = Math.min(maxY, data[index]);
                final int xr = x + originX;
                if (newHeight > curHeight) {
                    final BlockState existing = this.session.getBlock(xr, curHeight, zr);
                    if (existing.getBlockType().getMaterial().isMovementBlocker()) {
                        int setY;
                        for (int y0 = setY = newHeight - 1, getY = curHeight - 1; setY >= curHeight; --setY, --getY) {
                            BlockState get;
                            if (getY >= this.minSessionY && getY <= this.maxSessionY) {
                                get = this.session.getBlock(xr, getY, zr);
                            }
                            else {
                                get = BlockTypes.AIR.getDefaultState();
                            }
                            if (get != BlockTypes.AIR.getDefaultState()) {
                                tmpBlock = get;
                            }
                            this.session.setBlock(xr, setY, zr, tmpBlock);
                            ++blocksChanged;
                        }
                        this.session.setBlock(xr, newHeight, zr, existing);
                        ++blocksChanged;
                    }
                }
                else if (curHeight > newHeight) {
                    for (int setY2 = originY, getY2 = newHeight; setY2 <= newHeight; ++setY2, ++getY2) {
                        BlockState get2;
                        if (getY2 >= this.minSessionY && getY2 <= this.maxSessionY) {
                            get2 = this.session.getBlock(xr, getY2, zr);
                        }
                        else {
                            get2 = BlockTypes.AIR.getDefaultState();
                        }
                        if (get2 != BlockTypes.AIR.getDefaultState()) {
                            tmpBlock = get2;
                        }
                        this.session.setBlock(xr, setY2, zr, tmpBlock);
                        ++blocksChanged;
                    }
                    this.session.setBlock(xr, newHeight, zr, this.session.getBlock(xr, curHeight, zr));
                    ++blocksChanged;
                    for (int y2 = newHeight + 1; y2 <= curHeight; ++y2) {
                        this.session.setBlock(xr, y2, zr, fillerAir);
                        ++blocksChanged;
                    }
                }
            }
        }
        return blocksChanged;
    }
}
