// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent;

import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import com.sk89q.worldedit.internal.util.NonAbstractForCompatibility;
import com.sk89q.worldedit.internal.util.DeprecationUtil;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.math.BlockVector3;

public interface InputExtent
{
    default BlockState getBlock(final BlockVector3 position) {
        return this.getBlock(position.getX(), position.getY(), position.getZ());
    }
    
    default BlockState getBlock(final int x, final int y, final int z) {
        return this.getBlock(MutableBlockVector3.get(x, y, z));
    }
    
    default BaseBlock getFullBlock(final BlockVector3 position) {
        return this.getFullBlock(position.getX(), position.getY(), position.getZ());
    }
    
    default BaseBlock getFullBlock(final int x, final int y, final int z) {
        return this.getFullBlock(MutableBlockVector3.get(x, y, z));
    }
    
    @Deprecated
    default BiomeType getBiome(final BlockVector2 position) {
        return this.getBiomeType(position.getX(), 0, position.getZ());
    }
    
    default BiomeType getBiomeType(final int x, final int y, final int z) {
        return this.getBiome(MutableBlockVector3.get(x, y, z));
    }
    
    @NonAbstractForCompatibility(delegateName = "getBiome", delegateParams = { BlockVector2.class })
    default BiomeType getBiome(final BlockVector3 position) {
        DeprecationUtil.checkDelegatingOverride(this.getClass());
        return this.getBiome(position.toBlockVector2());
    }
    
    default int getEmittedLight(final BlockVector3 position) {
        return this.getEmittedLight(position.getX(), position.getY(), position.getZ());
    }
    
    default int getEmittedLight(final int x, final int y, final int z) {
        return 0;
    }
    
    default int getSkyLight(final MutableBlockVector3 position) {
        return this.getSkyLight(position.getX(), position.getY(), position.getZ());
    }
    
    default int getSkyLight(final int x, final int y, final int z) {
        return 0;
    }
    
    default int getBrightness(final MutableBlockVector3 position) {
        return this.getBrightness(position.getX(), position.getY(), position.getZ());
    }
    
    default int getBrightness(final int x, final int y, final int z) {
        return this.getFullBlock(x, y, z).getMaterial().getLightValue();
    }
    
    default int getOpacity(final MutableBlockVector3 position) {
        return this.getOpacity(position.getX(), position.getY(), position.getZ());
    }
    
    default int getOpacity(final int x, final int y, final int z) {
        return this.getFullBlock(x, y, z).getMaterial().getLightOpacity();
    }
    
    default int[] getHeightMap(final HeightMapType type) {
        return new int[256];
    }
}
