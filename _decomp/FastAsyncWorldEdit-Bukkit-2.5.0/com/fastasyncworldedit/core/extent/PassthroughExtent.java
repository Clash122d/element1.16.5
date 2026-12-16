// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.fastasyncworldedit.core.queue.Filter;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Set;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.util.Countable;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.function.generator.Resource;
import com.sk89q.worldedit.session.ClipboardHolder;
import java.util.List;
import com.fastasyncworldedit.core.function.generator.GenBase;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.mask.Mask;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class PassthroughExtent extends AbstractDelegateExtent
{
    public PassthroughExtent(final Extent extent) {
        super(extent);
    }
    
    @Override
    public boolean regenerateChunk(final int x, final int z, @Nullable final BiomeType type, @Nullable final Long seed) {
        return this.getExtent().regenerateChunk(x, z, type, seed);
    }
    
    @Override
    public int getHighestTerrainBlock(final int x, final int z, final int minY, final int maxY) {
        return this.getExtent().getHighestTerrainBlock(x, z, minY, maxY);
    }
    
    @Override
    public int getHighestTerrainBlock(final int x, final int z, final int minY, final int maxY, final Mask filter) {
        return this.getExtent().getHighestTerrainBlock(x, z, minY, maxY, filter);
    }
    
    @Override
    public int getNearestSurfaceLayer(final int x, final int z, final int y, final int minY, final int maxY) {
        return this.getExtent().getNearestSurfaceLayer(x, z, y, minY, maxY);
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final boolean ignoreAir) {
        return this.getExtent().getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, ignoreAir);
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY) {
        return this.getExtent().getNearestSurfaceTerrainBlock(x, z, y, minY, maxY);
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final int failedMin, final int failedMax) {
        return this.getExtent().getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, failedMin, failedMax);
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final int failedMin, final int failedMax, final Mask mask) {
        return this.getExtent().getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, failedMin, failedMax, mask);
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final int failedMin, final int failedMax, final boolean ignoreAir) {
        return this.getExtent().getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, failedMin, failedMax, ignoreAir);
    }
    
    @Override
    public void addCaves(final Region region) throws WorldEditException {
        this.getExtent().addCaves(region);
    }
    
    @Override
    public void generate(final Region region, final GenBase gen) throws WorldEditException {
        this.getExtent().generate(region, gen);
    }
    
    @Override
    public void addSchems(final Region region, final Mask mask, final List<ClipboardHolder> clipboards, final int rarity, final boolean rotate) throws WorldEditException {
        this.getExtent().addSchems(region, mask, clipboards, rarity, rotate);
    }
    
    @Override
    public void spawnResource(final Region region, final Resource gen, final int rarity, final int frequency) throws WorldEditException {
        this.getExtent().spawnResource(region, gen, rarity, frequency);
    }
    
    @Override
    public boolean contains(final BlockVector3 pt) {
        return this.getExtent().contains(pt);
    }
    
    @Override
    public void addOre(final Region region, final Mask mask, final Pattern material, final int size, final int frequency, final int rarity, final int minY, final int maxY) throws WorldEditException {
        this.getExtent().addOre(region, mask, material, size, frequency, rarity, minY, maxY);
    }
    
    @Override
    public void addOres(final Region region, final Mask mask) throws WorldEditException {
        this.getExtent().addOres(region, mask);
    }
    
    @Override
    public List<Countable<BlockType>> getBlockDistribution(final Region region) {
        return this.getExtent().getBlockDistribution(region);
    }
    
    @Override
    public List<Countable<BlockState>> getBlockDistributionWithData(final Region region) {
        return this.getExtent().getBlockDistributionWithData(region);
    }
    
    @Override
    public Clipboard lazyCopy(final Region region) {
        return this.getExtent().lazyCopy(region);
    }
    
    @Override
    public int countBlocks(final Region region, final Set<BaseBlock> searchBlocks) {
        return this.getExtent().countBlocks(region, searchBlocks);
    }
    
    @Override
    public int countBlocks(final Region region, final Mask searchMask) {
        return this.getExtent().countBlocks(region, searchMask);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int setBlocks(final Region region, final B block) throws MaxChangedBlocksException {
        return this.getExtent().setBlocks(region, block);
    }
    
    @Override
    public int setBlocks(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        return this.getExtent().setBlocks(region, pattern);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int replaceBlocks(final Region region, final Set<BaseBlock> filter, final B replacement) throws MaxChangedBlocksException {
        return this.getExtent().replaceBlocks(region, filter, replacement);
    }
    
    @Override
    public int replaceBlocks(final Region region, final Set<BaseBlock> filter, final Pattern pattern) throws MaxChangedBlocksException {
        return this.getExtent().replaceBlocks(region, filter, pattern);
    }
    
    @Override
    public int replaceBlocks(final Region region, final Mask mask, final Pattern pattern) throws MaxChangedBlocksException {
        return this.getExtent().replaceBlocks(region, mask, pattern);
    }
    
    @Override
    public int center(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        return this.getExtent().center(region, pattern);
    }
    
    @Override
    public int setBlocks(final Set<BlockVector3> vset, final Pattern pattern) {
        return this.getExtent().setBlocks(vset, pattern);
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        return this.getExtent().getBlock(position);
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        return this.getExtent().getFullBlock(position);
    }
    
    @Deprecated
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 position, final T block) throws WorldEditException {
        return this.getExtent().setBlock(position, block);
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        return this.getExtent().setTile(x, y, z, tile);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.getExtent().setBiome(position, biome);
    }
    
    @Nullable
    @Override
    public Operation commit() {
        return this.getExtent().commit();
    }
    
    @Override
    public boolean cancel() {
        return this.getExtent().cancel();
    }
    
    @Override
    public boolean isQueueEnabled() {
        return this.getExtent().isQueueEnabled();
    }
    
    @Override
    public void enableQueue() {
        this.getExtent().enableQueue();
    }
    
    @Override
    public void disableQueue() {
        this.getExtent().disableQueue();
    }
    
    @Override
    public boolean isWorld() {
        return this.getExtent().isWorld();
    }
    
    @Override
    public <T extends Filter> T apply(final Region region, final T filter, final boolean full) {
        return this.getExtent().apply(region, filter, full);
    }
    
    @Override
    public <T extends Filter> T apply(final Iterable<BlockVector3> positions, final T filter) {
        return this.getExtent().apply(positions, filter);
    }
}
