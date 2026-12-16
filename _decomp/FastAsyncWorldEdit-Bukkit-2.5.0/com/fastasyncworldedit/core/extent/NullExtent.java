// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.util.Countable;
import com.fastasyncworldedit.core.function.generator.Resource;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.fastasyncworldedit.core.function.generator.GenBase;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.MaxChangedBlocksException;
import java.util.Set;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.function.operation.Operation;
import java.util.Collection;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public class NullExtent extends FaweRegionExtent implements IBatchProcessor
{
    private final FaweException reason;
    
    public NullExtent(final Extent extent, final Component failReason) {
        this(extent, new FaweException(failReason));
    }
    
    public NullExtent(final Extent extent, final FaweException exception) {
        super(extent, FaweLimit.MAX);
        this.reason = exception;
    }
    
    public NullExtent() {
        this(new com.sk89q.worldedit.extent.NullExtent(), FaweCache.MANUAL);
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return BlockVector3.ZERO;
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return BlockVector3.ZERO;
    }
    
    @Override
    public List<Entity> getEntities(final Region region) {
        throw this.reason;
    }
    
    @Override
    public List<Entity> getEntities() {
        throw this.reason;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location arg0, final BaseEntity arg1) {
        throw this.reason;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location arg0, final BaseEntity arg1, final UUID arg2) {
        throw this.reason;
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        throw this.reason;
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        throw this.reason;
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        throw this.reason;
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        throw this.reason;
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        throw this.reason;
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        throw this.reason;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block) throws WorldEditException {
        throw this.reason;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        throw this.reason;
    }
    
    @Override
    public ResettableExtent setExtent(final Extent extent) {
        throw this.reason;
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        throw this.reason;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        throw this.reason;
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        throw this.reason;
    }
    
    @Override
    public boolean isQueueEnabled() {
        throw this.reason;
    }
    
    @Override
    public void enableQueue() {
        throw this.reason;
    }
    
    @Override
    public void disableQueue() {
        throw this.reason;
    }
    
    @Override
    public boolean isWorld() {
        throw this.reason;
    }
    
    @Override
    public boolean regenerateChunk(final int x, final int z, @Nullable final BiomeType type, @Nullable final Long seed) {
        throw this.reason;
    }
    
    @Override
    public int getHighestTerrainBlock(final int x, final int z, final int minY, final int maxY) {
        throw this.reason;
    }
    
    @Override
    public int getHighestTerrainBlock(final int x, final int z, final int minY, final int maxY, final Mask filter) {
        throw this.reason;
    }
    
    @Override
    public boolean contains(final int x, final int z) {
        throw this.reason;
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        throw this.reason;
    }
    
    @Override
    public Collection<Region> getRegions() {
        throw this.reason;
    }
    
    @Nullable
    @Override
    public Operation commit() {
        return null;
    }
    
    @Override
    public boolean cancel() {
        throw this.reason;
    }
    
    @Override
    public int getMaxY() {
        throw this.reason;
    }
    
    @Override
    public int getMinY() {
        throw this.reason;
    }
    
    @Override
    public Extent addProcessor(final IBatchProcessor processor) {
        return this;
    }
    
    @Override
    public Extent addPostProcessor(final IBatchProcessor processor) {
        return this;
    }
    
    @Override
    public BlockArrayClipboard lazyCopy(final Region region) {
        throw this.reason;
    }
    
    @Override
    public int countBlocks(final Region region, final Set<BaseBlock> searchBlocks) {
        throw this.reason;
    }
    
    @Override
    public int countBlocks(final Region region, final Mask searchMask) {
        throw this.reason;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int setBlocks(final Region region, final B block) throws MaxChangedBlocksException {
        throw this.reason;
    }
    
    @Override
    public int setBlocks(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        throw this.reason;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int replaceBlocks(final Region region, final Set<BaseBlock> filter, final B replacement) throws MaxChangedBlocksException {
        throw this.reason;
    }
    
    @Override
    public int replaceBlocks(final Region region, final Set<BaseBlock> filter, final Pattern pattern) throws MaxChangedBlocksException {
        throw this.reason;
    }
    
    @Override
    public int replaceBlocks(final Region region, final Mask mask, final Pattern pattern) throws MaxChangedBlocksException {
        throw this.reason;
    }
    
    @Override
    public int center(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        throw this.reason;
    }
    
    @Override
    public int setBlocks(final Set<BlockVector3> vset, final Pattern pattern) {
        throw this.reason;
    }
    
    @Override
    public int getNearestSurfaceLayer(final int x, final int z, final int y, final int minY, final int maxY) {
        throw this.reason;
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final int failedMin, final int failedMax, final Mask mask) {
        throw this.reason;
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final int failedMin, final int failedMax, final boolean ignoreAir) {
        throw this.reason;
    }
    
    @Override
    public void addCaves(final Region region) throws WorldEditException {
        throw this.reason;
    }
    
    @Override
    public void generate(final Region region, final GenBase gen) throws WorldEditException {
        throw this.reason;
    }
    
    @Override
    public void addSchems(final Region region, final Mask mask, final List<ClipboardHolder> clipboards, final int rarity, final boolean rotate) throws WorldEditException {
        throw this.reason;
    }
    
    @Override
    public void spawnResource(final Region region, final Resource gen, final int rarity, final int frequency) throws WorldEditException {
        throw this.reason;
    }
    
    @Override
    public void addOre(final Region region, final Mask mask, final Pattern material, final int size, final int frequency, final int rarity, final int minY, final int maxY) throws WorldEditException {
        throw this.reason;
    }
    
    @Override
    public void addOres(final Region region, final Mask mask) throws WorldEditException {
        throw this.reason;
    }
    
    @Override
    public List<Countable<BlockType>> getBlockDistribution(final Region region) {
        throw this.reason;
    }
    
    @Override
    public List<Countable<BlockState>> getBlockDistributionWithData(final Region region) {
        throw this.reason;
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        throw this.reason;
    }
    
    @Override
    public Future<?> postProcessSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        throw this.reason;
    }
    
    @Override
    public void postProcess(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        throw this.reason;
    }
    
    @Override
    public boolean processGet(final int chunkX, final int chunkZ) {
        throw this.reason;
    }
    
    @Override
    public Extent construct(final Extent child) {
        throw this.reason;
    }
    
    @Override
    public ProcessorScope getScope() {
        throw this.reason;
    }
}
