// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.shape;

import java.util.Iterator;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.BitSet;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.regions.Region;

public abstract class ArbitraryBiomeShape
{
    private final Region extent;
    private final int cacheOffsetX;
    private final int cacheOffsetY;
    private final int cacheOffsetZ;
    private final int cacheSizeX;
    private final int cacheSizeY;
    private final int cacheSizeZ;
    private final BiomeType[] cache;
    private final BitSet isCached;
    
    public ArbitraryBiomeShape(final Region extent) {
        this.extent = extent;
        final BlockVector3 min = extent.getMinimumPoint();
        final BlockVector3 max = extent.getMaximumPoint();
        this.cacheOffsetX = min.getBlockX() - 1;
        this.cacheOffsetY = min.getBlockY() - 1;
        this.cacheOffsetZ = min.getBlockZ() - 1;
        this.cacheSizeX = max.getX() - this.cacheOffsetX + 2;
        this.cacheSizeY = max.getY() - this.cacheOffsetY + 2;
        this.cacheSizeZ = max.getZ() - this.cacheOffsetZ + 2;
        this.cache = new BiomeType[this.cacheSizeX * this.cacheSizeY * this.cacheSizeZ];
        this.isCached = new BitSet(this.cache.length);
    }
    
    protected Iterable<BlockVector3> getExtent() {
        return this.extent;
    }
    
    protected abstract BiomeType getBiome(final int x, final int y, final int z, final BiomeType defaultBaseBiome);
    
    private BiomeType getBiomeCached(final int x, final int y, final int z, final BiomeType baseBiome) {
        final int index = y - this.cacheOffsetY + (z - this.cacheOffsetZ) * this.cacheSizeY + (x - this.cacheOffsetX) * this.cacheSizeY * this.cacheSizeZ;
        if (!this.isCached.get(index)) {
            final BiomeType material = this.getBiome(x, y, z, baseBiome);
            this.isCached.set(index);
            return this.cache[index] = material;
        }
        return this.cache[index];
    }
    
    private boolean isInsideCached(final int x, final int y, final int z, final BiomeType baseBiome) {
        final int index = y - this.cacheOffsetY + (z - this.cacheOffsetZ) * this.cacheSizeY + (x - this.cacheOffsetX) * this.cacheSizeY * this.cacheSizeZ;
        final BiomeType cacheEntry = this.cache[index];
        if (cacheEntry == null) {
            return this.getBiomeCached(x, y, z, baseBiome) != null;
        }
        return cacheEntry != BiomeTypes.THE_VOID;
    }
    
    private boolean isOutside(final int x, final int y, final int z, final BiomeType baseBiome) {
        return this.getBiomeCached(x, y, z, baseBiome) == null;
    }
    
    public int generate(final EditSession editSession, final BiomeType baseBiome, final boolean hollow) {
        int affected = 0;
        for (final BlockVector3 position : this.getExtent()) {
            final int x = position.getBlockX();
            final int y = position.getBlockY();
            final int z = position.getBlockZ();
            if (!hollow) {
                final BiomeType material = this.getBiome(x, y, z, baseBiome);
                if (material == null) {
                    continue;
                }
                editSession.setBiome(position, material);
                ++affected;
            }
            else {
                final BiomeType material = this.getBiomeCached(x, y, z, baseBiome);
                if (material == null) {
                    continue;
                }
                if (!this.shouldDraw(x, y, z, material)) {
                    continue;
                }
                editSession.setBiome(position, material);
                ++affected;
            }
        }
        return affected;
    }
    
    private boolean shouldDraw(final int x, final int y, final int z, final BiomeType material) {
        return this.isOutside(x + 1, y, z, material) || this.isOutside(x - 1, y, z, material) || this.isOutside(x, y, z + 1, material) || this.isOutside(x, y, z - 1, material) || this.isOutside(x, y + 1, z, material) || this.isOutside(x, y - 1, z, material);
    }
}
