// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.Iterator;
import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import com.fastasyncworldedit.core.extent.filter.block.ExtentFilterBlock;
import java.util.Collection;
import com.fastasyncworldedit.core.queue.Filter;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Set;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.util.Countable;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.function.generator.Resource;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.fastasyncworldedit.core.function.generator.GenBase;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import java.util.Collections;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class LimitExtent extends AbstractDelegateExtent
{
    private final FaweLimit limit;
    
    public LimitExtent(final Extent extent, final FaweLimit limit) {
        super(extent);
        this.limit = limit;
    }
    
    @Override
    public List<? extends Entity> getEntities(final Region region) {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        try {
            return super.getEntities(region);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return Collections.emptyList();
        }
    }
    
    @Override
    public List<? extends Entity> getEntities() {
        this.limit.THROW_MAX_CHECKS();
        try {
            return super.getEntities();
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return Collections.emptyList();
        }
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        this.limit.THROW_MAX_CHANGES();
        this.limit.THROW_MAX_ENTITIES();
        try {
            return super.createEntity(location, entity);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return null;
        }
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        this.limit.THROW_MAX_CHANGES();
        this.limit.THROW_MAX_ENTITIES();
        try {
            return super.createEntity(location, entity, uuid);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return null;
        }
    }
    
    @Override
    public void removeEntity(final int x, final int y, final int z, final UUID uuid) {
        this.limit.THROW_MAX_CHANGES();
        this.limit.THROW_MAX_ENTITIES();
        try {
            super.removeEntity(x, y, z, uuid);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
        }
    }
    
    @Override
    public boolean regenerateChunk(final int x, final int z, @Nullable final BiomeType type, @Nullable final Long seed) {
        this.limit.THROW_MAX_CHANGES(65535);
        try {
            return super.regenerateChunk(x, z, type, seed);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return false;
        }
    }
    
    @Override
    public int getHighestTerrainBlock(final int x, final int z, final int minY, final int maxY) {
        this.limit.THROW_MAX_CHECKS(maxY - minY + 1);
        try {
            return super.getHighestTerrainBlock(x, z, minY, maxY);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return minY;
        }
    }
    
    @Override
    public int getHighestTerrainBlock(final int x, final int z, final int minY, final int maxY, final Mask filter) {
        this.limit.THROW_MAX_CHECKS(maxY - minY + 1);
        try {
            return super.getHighestTerrainBlock(x, z, minY, maxY, filter);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return minY;
        }
    }
    
    @Override
    public int getNearestSurfaceLayer(final int x, final int z, final int y, final int minY, final int maxY) {
        this.limit.THROW_MAX_CHECKS(maxY - minY + 1);
        try {
            return super.getNearestSurfaceLayer(x, z, y, minY, maxY);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return minY;
        }
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final boolean ignoreAir) {
        this.limit.THROW_MAX_CHECKS(maxY - minY + 1);
        try {
            return super.getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, ignoreAir);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return minY;
        }
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY) {
        this.limit.THROW_MAX_CHECKS(maxY - minY + 1);
        try {
            return super.getNearestSurfaceTerrainBlock(x, z, y, minY, maxY);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return minY;
        }
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final int failedMin, final int failedMax) {
        this.limit.THROW_MAX_CHECKS(maxY - minY + 1);
        try {
            return super.getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, failedMin, failedMax);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return minY;
        }
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final int failedMin, final int failedMax, final Mask mask) {
        this.limit.THROW_MAX_CHECKS(maxY - minY + 1);
        try {
            return super.getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, failedMin, failedMax, mask);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return minY;
        }
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final int failedMin, final int failedMax, final boolean ignoreAir) {
        this.limit.THROW_MAX_CHECKS(maxY - minY + 1);
        try {
            return super.getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, failedMin, failedMax, ignoreAir);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return minY;
        }
    }
    
    @Override
    public void addCaves(final Region region) throws WorldEditException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        super.addCaves(region);
    }
    
    @Override
    public void generate(final Region region, final GenBase gen) throws WorldEditException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        super.generate(region, gen);
    }
    
    @Override
    public void addSchems(final Region region, final Mask mask, final List<ClipboardHolder> clipboards, final int rarity, final boolean rotate) throws WorldEditException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        super.addSchems(region, mask, clipboards, rarity, rotate);
    }
    
    @Override
    public void spawnResource(final Region region, final Resource gen, final int rarity, final int frequency) throws WorldEditException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        super.spawnResource(region, gen, rarity, frequency);
    }
    
    @Override
    public void addOre(final Region region, final Mask mask, final Pattern material, final int size, final int frequency, final int rarity, final int minY, final int maxY) throws WorldEditException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        super.addOre(region, mask, material, size, frequency, rarity, minY, maxY);
    }
    
    @Override
    public void addOres(final Region region, final Mask mask) throws WorldEditException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        super.addOres(region, mask);
    }
    
    @Override
    public List<Countable<BlockType>> getBlockDistribution(final Region region) {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        return super.getBlockDistribution(region);
    }
    
    @Override
    public List<Countable<BlockState>> getBlockDistributionWithData(final Region region) {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        return super.getBlockDistributionWithData(region);
    }
    
    @Override
    public int countBlocks(final Region region, final Set<BaseBlock> searchBlocks) {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        return super.countBlocks(region, searchBlocks);
    }
    
    @Override
    public int countBlocks(final Region region, final Mask searchMask) {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        return super.countBlocks(region, searchMask);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int setBlocks(final Region region, final B block) throws MaxChangedBlocksException {
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        return super.setBlocks(region, block);
    }
    
    @Override
    public int setBlocks(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        return super.setBlocks(region, pattern);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int replaceBlocks(final Region region, final Set<BaseBlock> filter, final B replacement) throws MaxChangedBlocksException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        return super.replaceBlocks(region, filter, replacement);
    }
    
    @Override
    public int replaceBlocks(final Region region, final Set<BaseBlock> filter, final Pattern pattern) throws MaxChangedBlocksException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        return super.replaceBlocks(region, filter, pattern);
    }
    
    @Override
    public int replaceBlocks(final Region region, final Mask mask, final Pattern pattern) throws MaxChangedBlocksException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        return super.replaceBlocks(region, mask, pattern);
    }
    
    @Override
    public int center(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        return super.center(region, pattern);
    }
    
    @Override
    public int setBlocks(final Set<BlockVector3> vset, final Pattern pattern) {
        this.limit.THROW_MAX_CHANGES(vset.size());
        return super.setBlocks(vset, pattern);
    }
    
    @Override
    public <T extends Filter> T apply(final Region region, final T filter, final boolean full) {
        this.limit.THROW_MAX_CHECKS(region.getVolume());
        this.limit.THROW_MAX_CHANGES(region.getVolume());
        return super.apply(region, filter, full);
    }
    
    @Override
    public <T extends Filter> T apply(final Iterable<BlockVector3> positions, final T filter) {
        int size;
        if (positions instanceof final Collection collection) {
            size = collection.size();
        }
        else if (positions instanceof final Region region) {
            final BlockVector3 dim = region.getDimensions();
            size = dim.getX() * dim.getY() * dim.getZ();
        }
        else {
            if (!(positions instanceof Extent)) {
                final ExtentFilterBlock block = new ExtentFilterBlock(this);
                for (final BlockVector3 pos : positions) {
                    this.limit.THROW_MAX_CHECKS();
                    try {
                        filter.applyBlock(block.init(pos));
                    }
                    catch (final FaweException e) {
                        if (!this.limit.MAX_FAILS()) {
                            throw e;
                        }
                        continue;
                    }
                }
                return filter;
            }
            final BlockVector3 min = ((Extent)positions).getMinimumPoint();
            final BlockVector3 max = ((Extent)positions).getMinimumPoint();
            final BlockVector3 dim2 = max.subtract(min).add(BlockVector3.ONE);
            size = dim2.getX() * dim2.getY() * dim2.getZ();
        }
        this.limit.THROW_MAX_CHECKS(size);
        this.limit.THROW_MAX_CHANGES(size);
        return super.apply(positions, filter);
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        this.limit.THROW_MAX_CHECKS();
        try {
            return super.getBlock(position);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return BlockTypes.AIR.getDefaultState();
        }
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        this.limit.THROW_MAX_CHECKS();
        try {
            return super.getBlock(x, y, z);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return BlockTypes.AIR.getDefaultState();
        }
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        this.limit.THROW_MAX_CHECKS();
        try {
            return super.getFullBlock(position);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        this.limit.THROW_MAX_CHECKS();
        try {
            return super.getFullBlock(x, y, z);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        this.limit.THROW_MAX_CHECKS();
        try {
            return super.getBiome(position);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return BiomeTypes.FOREST;
        }
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        this.limit.THROW_MAX_CHECKS();
        try {
            return super.getBiomeType(x, y, z);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return BiomeTypes.FOREST;
        }
    }
    
    @Deprecated
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 position, final T block) throws WorldEditException {
        this.limit.THROW_MAX_CHANGES();
        if (block.getNbtData() != null || block.getBlockType().getMaterial().isTile()) {
            this.limit.THROW_MAX_BLOCKSTATES();
        }
        try {
            return super.setBlock(position, block);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return false;
        }
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        this.limit.THROW_MAX_CHANGES();
        if (block.getNbtData() != null || block.getBlockType().getMaterial().isTile()) {
            this.limit.THROW_MAX_BLOCKSTATES();
        }
        try {
            return super.setBlock(x, y, z, block);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return false;
        }
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        this.limit.THROW_MAX_CHANGES();
        this.limit.MAX_BLOCKSTATES();
        try {
            return super.setTile(x, y, z, tile);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return false;
        }
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        this.limit.THROW_MAX_CHANGES();
        try {
            return super.setBiome(position, biome);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return false;
        }
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        this.limit.THROW_MAX_CHANGES();
        try {
            return super.setBiome(x, y, z, biome);
        }
        catch (final FaweException e) {
            if (!this.limit.MAX_FAILS()) {
                throw e;
            }
            return false;
        }
    }
}
