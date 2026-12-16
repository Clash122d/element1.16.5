// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import javax.annotation.Nullable;
import com.sk89q.jnbt.CompoundTag;
import java.util.UUID;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.extent.InputExtent;

public interface IChunkGet extends IBlocks, Trimable, InputExtent, ITileInput
{
    BaseBlock getFullBlock(final int x, final int y, final int z);
    
    BiomeType getBiomeType(final int x, final int y, final int z);
    
    default BiomeType getBiome(final BlockVector3 position) {
        return this.getBiomeType(position.getX(), position.getY(), position.getZ());
    }
    
    BlockState getBlock(final int x, final int y, final int z);
    
    int getSkyLight(final int x, final int y, final int z);
    
    int getEmittedLight(final int x, final int y, final int z);
    
    int[] getHeightMap(final HeightMapType type);
    
    default void optimize() {
    }
    
     <T extends Future<T>> T call(final IChunkSet set, final Runnable finalize);
    
    CompoundTag getEntity(final UUID uuid);
    
    boolean isCreateCopy();
    
    void setCreateCopy(final boolean createCopy);
    
    @Nullable
    default IChunkGet getCopy() {
        return null;
    }
    
    void setLightingToGet(final char[][] lighting, final int startSectionIndex, final int endSectionIndex);
    
    void setSkyLightingToGet(final char[][] lighting, final int startSectionIndex, final int endSectionIndex);
    
    void setHeightmapToGet(final HeightMapType type, final int[] data);
    
    int getMaxY();
    
    int getMinY();
}
