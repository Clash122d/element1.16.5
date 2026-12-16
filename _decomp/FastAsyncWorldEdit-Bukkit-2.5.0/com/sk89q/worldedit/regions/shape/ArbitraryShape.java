// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.shape;

import com.sk89q.worldedit.MaxChangedBlocksException;
import java.util.Iterator;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;

public abstract class ArbitraryShape
{
    protected final Region extent;
    private final int cacheOffsetX;
    private final int cacheOffsetY;
    private final int cacheOffsetZ;
    private final int cacheSizeX;
    private final int cacheSizeY;
    private final int cacheSizeZ;
    private final byte[] cache;
    
    public ArbitraryShape(final Region extent) {
        this.extent = extent;
        final BlockVector3 min = extent.getMinimumPoint();
        final BlockVector3 max = extent.getMaximumPoint();
        this.cacheOffsetX = min.getBlockX() - 1;
        this.cacheOffsetY = min.getBlockY() - 1;
        this.cacheOffsetZ = min.getBlockZ() - 1;
        this.cacheSizeX = max.getX() - this.cacheOffsetX + 2;
        this.cacheSizeY = max.getY() - this.cacheOffsetY + 2;
        this.cacheSizeZ = max.getZ() - this.cacheOffsetZ + 2;
        this.cache = new byte[this.cacheSizeX * this.cacheSizeY * this.cacheSizeZ];
    }
    
    protected Region getExtent() {
        return this.extent;
    }
    
    protected abstract BaseBlock getMaterial(final int x, final int y, final int z, final BaseBlock defaultMaterial);
    
    public int generate(final EditSession editSession, final Pattern pattern, final boolean hollow) throws MaxChangedBlocksException {
        int affected = 0;
        for (final BlockVector3 position : this.getExtent()) {
            final int x = position.getBlockX();
            final int y = position.getBlockY();
            final int z = position.getBlockZ();
            if (!hollow) {
                final BaseBlock material = this.getMaterial(x, y, z, pattern.applyBlock(position));
                if (material == null || !editSession.setBlock(position, material)) {
                    continue;
                }
                ++affected;
            }
            else {
                final BaseBlock material = this.getMaterial(x, y, z, pattern.applyBlock(position));
                if (material == null) {
                    final int index = y - this.cacheOffsetY + (z - this.cacheOffsetZ) * this.cacheSizeY + (x - this.cacheOffsetX) * this.cacheSizeY * this.cacheSizeZ;
                    this.cache[index] = -1;
                }
                else {
                    boolean draw = false;
                    if (!this.isInsideCached(x + 1, y, z, pattern)) {
                        draw = true;
                    }
                    else if (!this.isInsideCached(x - 1, y, z, pattern)) {
                        draw = true;
                    }
                    else if (!this.isInsideCached(x, y, z + 1, pattern)) {
                        draw = true;
                    }
                    else if (!this.isInsideCached(x, y, z - 1, pattern)) {
                        draw = true;
                    }
                    else if (!this.isInsideCached(x, y + 1, z, pattern)) {
                        draw = true;
                    }
                    else if (!this.isInsideCached(x, y - 1, z, pattern)) {
                        draw = true;
                    }
                    if (!draw) {
                        continue;
                    }
                    if (!editSession.setBlock(position, material)) {
                        continue;
                    }
                    ++affected;
                }
            }
        }
        return affected;
    }
    
    private boolean isInsideCached(final int x, final int y, final int z, final Pattern pattern) {
        final int index = y - this.cacheOffsetY + (z - this.cacheOffsetZ) * this.cacheSizeY + (x - this.cacheOffsetX) * this.cacheSizeY * this.cacheSizeZ;
        switch (this.cache[index]) {
            case 0: {
                final BaseBlock mat = this.getMaterial(x, y, z, pattern.applyBlock(BlockVector3.at(x, y, z)));
                if (mat == null) {
                    this.cache[index] = -1;
                    return false;
                }
                this.cache[index] = 1;
                return true;
            }
            case -1: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
}
