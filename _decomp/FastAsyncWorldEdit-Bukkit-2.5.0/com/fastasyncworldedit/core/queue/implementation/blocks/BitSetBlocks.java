// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.blocks;

import com.fastasyncworldedit.core.queue.IBlocks;
import java.util.Set;
import java.util.Collections;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import javax.annotation.Nullable;
import java.util.Arrays;
import com.fastasyncworldedit.core.FaweCache;
import java.util.UUID;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.util.collection.MemBlockSet;
import com.fastasyncworldedit.core.queue.IChunkSet;

public class BitSetBlocks implements IChunkSet
{
    private final MemBlockSet.RowZ row;
    private final BlockState blockState;
    private final int minSectionPosition;
    private final int maxSectionPosition;
    private final int layers;
    
    public BitSetBlocks(final BlockState blockState, final int minSectionPosition, final int maxSectionPosition) {
        this.row = new MemBlockSet.RowZ(minSectionPosition, maxSectionPosition);
        this.blockState = blockState;
        this.minSectionPosition = minSectionPosition;
        this.maxSectionPosition = maxSectionPosition;
        this.layers = maxSectionPosition - minSectionPosition + 1;
    }
    
    @Override
    public boolean hasSection(int layer) {
        layer -= this.minSectionPosition;
        return this.row.rows[layer] != MemBlockSet.NULL_ROW_Y;
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return false;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, int y, final int z, final T holder) {
        y -= this.minSectionPosition << 4;
        this.row.set(null, x, y, z, this.minSectionPosition, this.maxSectionPosition);
        return true;
    }
    
    @Override
    public void setBlocks(int layer, final char[] data) {
        layer -= this.minSectionPosition;
        this.row.reset(layer);
        final int by = layer << 4;
        int y = 0;
        int index = 0;
        while (y < 16) {
            for (int z = 0; z < 16; ++z) {
                for (int x = 0; x < 16; ++x, ++index) {
                    if (data[index] != '\0') {
                        this.row.set(null, x, by + y, z, this.minSectionPosition, this.maxSectionPosition);
                    }
                }
            }
            ++y;
        }
    }
    
    @Override
    public boolean isEmpty() {
        return this.row.isEmpty();
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) {
        return false;
    }
    
    @Override
    public void setBlockLight(final int x, final int y, final int z, final int value) {
    }
    
    @Override
    public void setSkyLight(final int x, final int y, final int z, final int value) {
    }
    
    @Override
    public void setHeightMap(final HeightMapType type, final int[] heightMap) {
    }
    
    @Override
    public void setLightLayer(final int layer, final char[] toSet) {
    }
    
    @Override
    public void setSkyLightLayer(final int layer, final char[] toSet) {
    }
    
    @Override
    public void removeSectionLighting(final int layer, final boolean sky) {
    }
    
    @Override
    public void setFullBright(final int layer) {
    }
    
    @Override
    public void setEntity(final CompoundTag tag) {
    }
    
    @Override
    public void removeEntity(final UUID uuid) {
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        if (this.row.get(null, x, y, z)) {
            return this.blockState;
        }
        return null;
    }
    
    @Override
    public char[] load(int layer) {
        layer -= this.minSectionPosition;
        final char[] arr = FaweCache.INSTANCE.SECTION_BITS_TO_CHAR.get();
        final MemBlockSet.IRow nullRowY = this.row.getRow(layer);
        if (nullRowY instanceof final MemBlockSet.RowY rowY) {
            final char value = this.blockState.getOrdinalChar();
            final long[] bits = rowY.getBits();
            int y = 0;
            int longIndex = 0;
            int blockIndex = 0;
            while (y < 16) {
                for (int z = 0; z < 16; z += 4, ++longIndex, blockIndex += 64) {
                    long bitBuffer = bits[longIndex];
                    if (bitBuffer != 0L) {
                        if (bitBuffer == -1L) {
                            Arrays.fill(arr, blockIndex, blockIndex + 64, value);
                        }
                        else {
                            Arrays.fill(arr, '\0');
                            do {
                                final long lowBit = Long.lowestOneBit(bitBuffer);
                                final int bitIndex = Long.bitCount(lowBit - 1L);
                                arr[blockIndex + bitIndex] = value;
                                bitBuffer ^= lowBit;
                            } while (bitBuffer != 0L);
                        }
                    }
                }
                ++y;
            }
        }
        return arr;
    }
    
    @Nullable
    @Override
    public char[] loadIfPresent(final int layer) {
        return this.load(layer);
    }
    
    @Override
    public BiomeType[][] getBiomes() {
        return null;
    }
    
    @Override
    public char[][] getLight() {
        return new char[0][];
    }
    
    @Override
    public char[][] getSkyLight() {
        return new char[0][];
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        return null;
    }
    
    @Override
    public Map<BlockVector3, CompoundTag> getTiles() {
        return Collections.emptyMap();
    }
    
    @Override
    public CompoundTag getTile(final int x, final int y, final int z) {
        return null;
    }
    
    @Override
    public Set<CompoundTag> getEntities() {
        return Collections.emptySet();
    }
    
    @Override
    public Set<UUID> getEntityRemoves() {
        return null;
    }
    
    @Override
    public IChunkSet reset() {
        this.row.reset();
        return this;
    }
    
    @Override
    public boolean hasBiomes(final int layer) {
        return false;
    }
    
    @Override
    public int getSectionCount() {
        return this.layers;
    }
    
    @Override
    public int getMaxSectionPosition() {
        return this.minSectionPosition;
    }
    
    @Override
    public int getMinSectionPosition() {
        return this.maxSectionPosition;
    }
    
    @Override
    public boolean trim(final boolean aggressive) {
        return false;
    }
    
    @Override
    public boolean trim(final boolean aggressive, final int layer) {
        return false;
    }
}
