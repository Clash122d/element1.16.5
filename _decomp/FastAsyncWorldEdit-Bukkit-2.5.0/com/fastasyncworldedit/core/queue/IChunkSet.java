// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import javax.annotation.Nullable;
import com.sk89q.worldedit.function.operation.Operation;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.extent.OutputExtent;

public interface IChunkSet extends IBlocks, OutputExtent
{
    boolean setBiome(final int x, final int y, final int z, final BiomeType biome);
    
    default boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.setBiome(position.getX(), position.getY(), position.getZ(), biome);
    }
    
     <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T holder);
    
    void setBlocks(final int layer, final char[] data);
    
    boolean isEmpty();
    
    boolean setTile(final int x, final int y, final int z, final CompoundTag tile);
    
    void setBlockLight(final int x, final int y, final int z, final int value);
    
    void setSkyLight(final int x, final int y, final int z, final int value);
    
    void setHeightMap(final HeightMapType type, final int[] heightMap);
    
    void setLightLayer(final int layer, final char[] toSet);
    
    void setSkyLightLayer(final int layer, final char[] toSet);
    
    void setFullBright(final int layer);
    
    void setEntity(final CompoundTag tag);
    
    void removeEntity(final UUID uuid);
    
    Set<UUID> getEntityRemoves();
    
    BiomeType[][] getBiomes();
    
    default boolean hasBiomes() {
        return this.getBiomes() != null;
    }
    
    char[][] getLight();
    
    char[][] getSkyLight();
    
    default boolean hasLight() {
        return this.getLight() != null;
    }
    
    default void setFastMode(final boolean fastMode) {
    }
    
    default boolean isFastMode() {
        return false;
    }
    
    default void setBitMask(final int bitMask) {
    }
    
    default int getBitMask() {
        return -1;
    }
    
    default Map<HeightMapType, int[]> getHeightMaps() {
        return new HashMap<HeightMapType, int[]>();
    }
    
    IChunkSet reset();
    
    @Nullable
    default Operation commit() {
        return null;
    }
    
    boolean hasBiomes(final int layer);
}
