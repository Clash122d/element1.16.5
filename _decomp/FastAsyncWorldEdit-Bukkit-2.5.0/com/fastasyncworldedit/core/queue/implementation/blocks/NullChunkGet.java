// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.blocks;

import com.fastasyncworldedit.core.queue.IBlocks;
import com.fastasyncworldedit.core.FaweCache;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import java.util.UUID;
import java.util.Set;
import java.util.Collections;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockState;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.world.biome.BiomeType;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.fastasyncworldedit.core.queue.IChunkGet;

public final class NullChunkGet implements IChunkGet
{
    private static final NullChunkGet instance;
    
    public static NullChunkGet getInstance() {
        return NullChunkGet.instance;
    }
    
    @Nonnull
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        return BlockTypes.AIR.getDefaultState().toBaseBlock();
    }
    
    @Nullable
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        return BiomeTypes.FOREST;
    }
    
    @Override
    public void removeSectionLighting(final int layer, final boolean sky) {
    }
    
    @Nonnull
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return BlockTypes.AIR.getDefaultState();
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
    
    @Nullable
    @Override
    public Set<CompoundTag> getEntities() {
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
    public void setLightingToGet(final char[][] lighting, final int startSectionIndex, final int endSectionIndex) {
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
    
    @Override
    public boolean trim(final boolean aggressive) {
        return true;
    }
    
    @Override
    public boolean trim(final boolean aggressive, final int layer) {
        return true;
    }
    
    @Nullable
    @Override
    public <T extends Future<T>> T call(@Nonnull final IChunkSet set, @Nonnull final Runnable finalize) {
        return null;
    }
    
    @Nonnull
    @Override
    public char[] load(final int layer) {
        return FaweCache.INSTANCE.EMPTY_CHAR_4096;
    }
    
    @Nullable
    @Override
    public char[] loadIfPresent(final int layer) {
        return null;
    }
    
    @Override
    public boolean hasSection(final int layer) {
        return false;
    }
    
    @Override
    public int getEmittedLight(final int x, final int y, final int z) {
        return 15;
    }
    
    @Override
    public int getSkyLight(final int x, final int y, final int z) {
        return 15;
    }
    
    @Nonnull
    @Override
    public int[] getHeightMap(@Nullable final HeightMapType type) {
        return new int[256];
    }
    
    @Nullable
    @Override
    public IBlocks reset() {
        return null;
    }
    
    @Override
    public int getSectionCount() {
        return 0;
    }
    
    private NullChunkGet() {
    }
    
    static {
        instance = new NullChunkGet();
    }
}
