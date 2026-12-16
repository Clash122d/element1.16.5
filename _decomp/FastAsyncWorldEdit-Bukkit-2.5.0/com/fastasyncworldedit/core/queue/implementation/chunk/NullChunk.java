// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.chunk;

import com.fastasyncworldedit.core.queue.IChunkSet;
import java.util.Collections;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import java.util.Set;
import java.util.UUID;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.biome.BiomeType;
import javax.annotation.Nullable;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import javax.annotation.Nonnull;
import com.fastasyncworldedit.core.queue.Filter;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IQueueChunk;

public final class NullChunk implements IQueueChunk
{
    private static final NullChunk instance;
    
    public static NullChunk getInstance() {
        return NullChunk.instance;
    }
    
    @Override
    public int getX() {
        return 0;
    }
    
    @Override
    public int getZ() {
        return 0;
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public Future call() {
        return null;
    }
    
    @Override
    public void filterBlocks(@Nonnull final Filter filter, @Nonnull final ChunkFilterBlock block, @Nullable final Region region, final boolean full) {
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, @Nonnull final BiomeType biome) {
        return false;
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, @Nonnull final CompoundTag tag) {
        return false;
    }
    
    @Override
    public void setEntity(@Nonnull final CompoundTag tag) {
    }
    
    @Override
    public void removeEntity(@Nonnull final UUID uuid) {
    }
    
    @Nullable
    @Override
    public Set<UUID> getEntityRemoves() {
        return null;
    }
    
    @Override
    public int getSkyLight(final int x, final int y, final int z) {
        return 15;
    }
    
    @Nonnull
    @Override
    public char[][] getLight() {
        return new char[0][];
    }
    
    @Nonnull
    @Override
    public char[][] getSkyLight() {
        return new char[0][];
    }
    
    @Override
    public boolean hasBiomes(final int layer) {
        return false;
    }
    
    @Nonnull
    @Override
    public int[] getHeightMap(@Nullable final HeightMapType type) {
        return new int[256];
    }
    
    @Override
    public int getEmittedLight(final int x, final int y, final int z) {
        return 15;
    }
    
    @Override
    public void setSkyLight(final int x, final int y, final int z, final int value) {
    }
    
    @Override
    public void setHeightMap(@Nullable final HeightMapType type, @Nullable final int[] heightMap) {
    }
    
    @Override
    public boolean fullySupports3DBiomes() {
        return false;
    }
    
    @Override
    public void setBlockLight(final int x, final int y, final int z, final int value) {
    }
    
    @Override
    public void setFullBright(final int layer) {
    }
    
    @Override
    public void removeSectionLighting(final int layer, final boolean sky) {
    }
    
    @Override
    public void setSkyLightLayer(final int layer, @Nullable final char[] toSet) {
    }
    
    @Override
    public void setLightLayer(final int layer, @Nullable final char[] toSet) {
    }
    
    @Nullable
    @Override
    public BiomeType[][] getBiomes() {
        return null;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T holder) {
        return false;
    }
    
    @Override
    public void setBlocks(final int layer, @Nonnull final char[] data) {
    }
    
    @Nullable
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        return null;
    }
    
    @Override
    public boolean hasSection(final int layer) {
        return false;
    }
    
    @Nonnull
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return BlockTypes.__RESERVED__.getDefaultState();
    }
    
    @Nonnull
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        return BlockTypes.__RESERVED__.getDefaultState().toBaseBlock();
    }
    
    @Nonnull
    @Override
    public Map<BlockVector3, CompoundTag> getTiles() {
        return Collections.emptyMap();
    }
    
    @Nullable
    @Override
    public CompoundTag getTile(final int x, final int y, final int z) {
        return null;
    }
    
    @Nonnull
    @Override
    public Set<CompoundTag> getEntities() {
        return Collections.emptySet();
    }
    
    @Nullable
    @Override
    public char[] load(final int layer) {
        return null;
    }
    
    @Nullable
    @Override
    public char[] loadIfPresent(final int layer) {
        return null;
    }
    
    @Nullable
    @Override
    public CompoundTag getEntity(@Nonnull final UUID uuid) {
        return null;
    }
    
    @Override
    public void setCreateCopy(final boolean createCopy) {
    }
    
    @Override
    public boolean isCreateCopy() {
        return false;
    }
    
    @Override
    public void setLightingToGet(final char[][] lighting, final int minSectionPosition, final int maxSectionPosition) {
    }
    
    @Override
    public void setSkyLightingToGet(final char[][] lighting, final int minSectionPosition, final int maxSectionPosition) {
    }
    
    @Override
    public void setHeightmapToGet(final HeightMapType type, final int[] data) {
    }
    
    @Override
    public int getMaxY() {
        return 0;
    }
    
    @Override
    public int getMinY() {
        return 0;
    }
    
    @Override
    public int getMaxSectionPosition() {
        return 0;
    }
    
    @Override
    public int getMinSectionPosition() {
        return 0;
    }
    
    @Nullable
    @Override
    public <T extends Future<T>> T call(@Nullable final IChunkSet set, @Nullable final Runnable finalize) {
        return null;
    }
    
    @Override
    public boolean trim(final boolean aggressive) {
        return true;
    }
    
    @Override
    public boolean trim(final boolean aggressive, final int layer) {
        return true;
    }
    
    @Override
    public int getSectionCount() {
        return 0;
    }
    
    private NullChunk() {
    }
    
    static {
        instance = new NullChunk();
    }
}
