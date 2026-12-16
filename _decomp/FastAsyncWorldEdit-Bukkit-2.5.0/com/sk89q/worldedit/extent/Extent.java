// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent;

import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import com.fastasyncworldedit.core.extent.filter.block.ExtentFilterBlock;
import com.fastasyncworldedit.core.queue.Filter;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.history.changeset.AbstractChangeSet;
import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.MathUtils;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.RegionMaskingFilter;
import com.sk89q.worldedit.function.block.BlockReplace;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.function.pattern.BlockPattern;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.visitor.RegionVisitor;
import java.util.Objects;
import java.util.Collection;
import com.sk89q.worldedit.function.mask.BlockMask;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Set;
import com.fastasyncworldedit.core.extent.clipboard.WorldCopyClipboard;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.core.extent.NullExtent;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.sk89q.worldedit.function.operation.Operation;
import java.util.ArrayList;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.util.Countable;
import com.fastasyncworldedit.core.function.generator.OreGen;
import com.sk89q.worldedit.function.pattern.Pattern;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import com.fastasyncworldedit.core.function.generator.Resource;
import com.fastasyncworldedit.core.function.generator.SchemGen;
import com.sk89q.worldedit.session.ClipboardHolder;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.function.generator.GenBase;
import com.fastasyncworldedit.core.function.generator.CavesGen;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.fastasyncworldedit.core.registry.state.PropertyGroup;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import java.util.Collections;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;

public interface Extent extends InputExtent, OutputExtent
{
    BlockVector3 getMinimumPoint();
    
    BlockVector3 getMaximumPoint();
    
    default List<? extends Entity> getEntities(final Region region) {
        return Collections.emptyList();
    }
    
    default List<? extends Entity> getEntities() {
        return Collections.emptyList();
    }
    
    @Nullable
    default Entity createEntity(final Location location, final BaseEntity entity) {
        return null;
    }
    
    @Nullable
    default Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        return null;
    }
    
    default void removeEntity(final int x, final int y, final int z, final UUID uuid) {
    }
    
    default boolean isQueueEnabled() {
        return false;
    }
    
    default void enableQueue() {
        if (!this.isQueueEnabled()) {
            throw FaweException._enableQueue;
        }
    }
    
    default void disableQueue() {
        if (this.isQueueEnabled()) {
            throw FaweException._disableQueue;
        }
    }
    
    default boolean isWorld() {
        return false;
    }
    
    default boolean regenerateChunk(final int x, final int z, @Nullable final BiomeType type, @Nullable final Long seed) {
        return false;
    }
    
    default int getHighestTerrainBlock(final int x, final int z, final int minY, final int maxY) {
        for (int y = maxY; y >= minY; --y) {
            final BlockState block = this.getBlock(x, y, z);
            if (block.getBlockType().getMaterial().isMovementBlocker()) {
                return y;
            }
        }
        return minY;
    }
    
    default int getHighestTerrainBlock(final int x, final int z, int minY, int maxY, final Mask filter) {
        maxY = Math.min(maxY, this.getMaxY());
        minY = Math.max(this.getMinY(), minY);
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        for (int y = maxY; y >= minY; --y) {
            if (filter.test(mutable.setComponents(x, y, z))) {
                return y;
            }
        }
        return minY;
    }
    
    default int getNearestSurfaceLayer(final int x, final int z, final int y, final int minY, final int maxY) {
        final int clearanceAbove = maxY - y;
        final int clearanceBelow = y - minY;
        final int clearance = Math.min(clearanceAbove, clearanceBelow);
        BlockState block = this.getBlock(x, y, z);
        final boolean state = !block.getBlockType().getMaterial().isMovementBlocker();
        int data2;
        int data1 = data2 = PropertyGroup.LEVEL.get((BlockStateHolder<BlockStateHolder>)block);
        final int offset = state ? 0 : 1;
        for (int d = 0; d <= clearance; ++d) {
            final int y2 = y + d;
            block = this.getBlock(x, y2, z);
            if (block.getBlockType().getMaterial().isMovementBlocker() == state) {
                return (y2 - offset << 4) - (15 - (state ? PropertyGroup.LEVEL.get((BlockStateHolder<BlockStateHolder>)block) : data1));
            }
            data1 = PropertyGroup.LEVEL.get((BlockStateHolder<BlockStateHolder>)block);
            final int y3 = y - d;
            block = this.getBlock(x, y3, z);
            if (block.getBlockType().getMaterial().isMovementBlocker() == state) {
                return (y3 + offset << 4) - (15 - (state ? PropertyGroup.LEVEL.get((BlockStateHolder<BlockStateHolder>)block) : data2));
            }
            data2 = PropertyGroup.LEVEL.get((BlockStateHolder<BlockStateHolder>)block);
        }
        if (clearanceAbove != clearanceBelow) {
            if (clearanceAbove < clearanceBelow) {
                for (int layer = y - clearance - 1; layer >= minY; --layer) {
                    block = this.getBlock(x, layer, z);
                    if (block.getBlockType().getMaterial().isMovementBlocker() == state) {
                        return layer + offset << 4;
                    }
                    data1 = PropertyGroup.LEVEL.get((BlockStateHolder<BlockStateHolder>)block);
                }
            }
            else {
                for (int layer = y + clearance + 1; layer <= maxY; ++layer) {
                    block = this.getBlock(x, layer, z);
                    if (block.getBlockType().getMaterial().isMovementBlocker() == state) {
                        return (layer - offset << 4) - (15 - (state ? PropertyGroup.LEVEL.get((BlockStateHolder<BlockStateHolder>)block) : data2));
                    }
                    data2 = PropertyGroup.LEVEL.get((BlockStateHolder<BlockStateHolder>)block);
                }
            }
        }
        return (state ? minY : maxY) << 4;
    }
    
    default int getNearestSurfaceTerrainBlock(final int x, final int z, int y, final int minY, final int maxY, final int failedMin, final int failedMax, final Mask mask) {
        y = Math.max(minY, Math.min(maxY, y));
        final int clearanceAbove = maxY - y;
        final int clearanceBelow = y - minY;
        final int clearance = Math.min(clearanceAbove, clearanceBelow);
        final BlockVector3 pos = MutableBlockVector3.get(x, y, z);
        final boolean state = !mask.test(pos);
        final int offset = state ? 0 : 1;
        for (int d = 0; d <= clearance; ++d) {
            final int y2 = y + d;
            if (mask.test(pos.mutY(y2)) != state) {
                return y2 - offset;
            }
            final int y3 = y - d;
            if (mask.test(pos.mutY(y3)) != state) {
                return y3 + offset;
            }
        }
        if (clearanceAbove != clearanceBelow) {
            if (clearanceAbove < clearanceBelow) {
                for (int layer = y - clearance - 1; layer >= minY; --layer) {
                    if (mask.test(pos.mutY(layer)) != state) {
                        return layer + offset;
                    }
                }
            }
            else {
                for (int layer = y + clearance + 1; layer <= maxY; ++layer) {
                    if (mask.test(pos.mutY(layer)) != state) {
                        return layer - offset;
                    }
                }
            }
        }
        return state ? failedMin : failedMax;
    }
    
    default int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final boolean ignoreAir) {
        return this.getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, minY, maxY, ignoreAir);
    }
    
    default int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY) {
        return this.getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, minY, maxY);
    }
    
    default int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY, final int failedMin, final int failedMax) {
        return this.getNearestSurfaceTerrainBlock(x, z, y, minY, maxY, failedMin, failedMax, true);
    }
    
    default int getNearestSurfaceTerrainBlock(final int x, final int z, int y, final int minY, final int maxY, final int failedMin, final int failedMax, final boolean ignoreAir) {
        y = Math.max(minY, Math.min(maxY, y));
        final int clearanceAbove = maxY - y;
        final int clearanceBelow = y - minY;
        final int clearance = Math.min(clearanceAbove, clearanceBelow);
        BlockState block = this.getBlock(x, y, z);
        final boolean state = !block.getBlockType().getMaterial().isMovementBlocker();
        final int offset = state ? 0 : 1;
        for (int d = 0; d <= clearance; ++d) {
            final int y2 = y + d;
            block = this.getBlock(x, y2, z);
            if (block.getMaterial().isMovementBlocker() == state && block.getBlockType() != BlockTypes.__RESERVED__) {
                return y2 - offset;
            }
            final int y3 = y - d;
            block = this.getBlock(x, y3, z);
            if (block.getMaterial().isMovementBlocker() == state && block.getBlockType() != BlockTypes.__RESERVED__) {
                return y3 + offset;
            }
        }
        if (clearanceAbove != clearanceBelow) {
            if (clearanceAbove < clearanceBelow) {
                for (int layer = y - clearance - 1; layer >= minY; --layer) {
                    block = this.getBlock(x, layer, z);
                    if (block.getMaterial().isMovementBlocker() == state && block.getBlockType() != BlockTypes.__RESERVED__) {
                        return layer + offset;
                    }
                }
            }
            else {
                for (int layer = y + clearance + 1; layer <= maxY; ++layer) {
                    block = this.getBlock(x, layer, z);
                    if (block.getMaterial().isMovementBlocker() == state && block.getBlockType() != BlockTypes.__RESERVED__) {
                        return layer - offset;
                    }
                }
            }
        }
        final int result = state ? failedMin : failedMax;
        if (result > minY && !ignoreAir) {
            block = this.getBlock(x, result, z);
            return block.getBlockType().getMaterial().isAir() ? -1 : result;
        }
        return result;
    }
    
    default void addCaves(final Region region) throws WorldEditException {
        this.generate(region, new CavesGen(8));
    }
    
    default void generate(final Region region, final GenBase gen) throws WorldEditException {
        for (final BlockVector2 chunkPos : region.getChunks()) {
            gen.generate(chunkPos, this);
        }
    }
    
    default void addSchems(final Region region, final Mask mask, final List<ClipboardHolder> clipboards, final int rarity, final boolean rotate) throws WorldEditException {
        this.spawnResource(region, new SchemGen(mask, this, clipboards, rotate), rarity, 1);
    }
    
    default void spawnResource(final Region region, final Resource gen, final int rarity, final int frequency) throws WorldEditException {
        final ThreadLocalRandom random = ThreadLocalRandom.current();
        for (final BlockVector2 chunkPos : region.getChunks()) {
            for (int i = 0; i < frequency; ++i) {
                if (random.nextInt(100) <= rarity) {
                    final int x = (chunkPos.getBlockX() << 4) + random.nextInt(16);
                    final int z = (chunkPos.getBlockZ() << 4) + random.nextInt(16);
                    gen.spawn(random, x, z);
                }
            }
        }
    }
    
    default boolean contains(final BlockVector3 pt) {
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return pt.containedWithin(min, max);
    }
    
    default boolean contains(final int x, final int y, final int z) {
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return min.getX() <= x && max.getX() >= x && min.getY() <= y && max.getY() >= y && min.getZ() <= z && max.getZ() >= z;
    }
    
    default void addOre(final Region region, final Mask mask, final Pattern material, final int size, final int frequency, final int rarity, final int minY, final int maxY) throws WorldEditException {
        this.spawnResource(region, new OreGen(this, mask, material, size, minY, maxY), rarity, frequency);
    }
    
    default void addOres(final Region region, final Mask mask) throws WorldEditException {
        this.addOre(region, mask, BlockTypes.DIRT.getDefaultState(), 33, 10, 100, this.getMinY(), this.getMaxY());
        this.addOre(region, mask, BlockTypes.GRAVEL.getDefaultState(), 33, 8, 100, this.getMinY(), this.getMaxY());
        this.addOre(region, mask, BlockTypes.ANDESITE.getDefaultState(), 33, 10, 100, this.getMinY(), 79);
        this.addOre(region, mask, BlockTypes.DIORITE.getDefaultState(), 33, 10, 100, this.getMinY(), 79);
        this.addOre(region, mask, BlockTypes.GRANITE.getDefaultState(), 33, 10, 100, this.getMinY(), 79);
        this.addOre(region, mask, BlockTypes.COAL_ORE.getDefaultState(), 17, 20, 100, 0, 127);
        this.addOre(region, mask, BlockTypes.IRON_ORE.getDefaultState(), 9, 20, 100, 0, 63);
        this.addOre(region, mask, BlockTypes.GOLD_ORE.getDefaultState(), 9, 2, 100, 0, 31);
        this.addOre(region, mask, BlockTypes.REDSTONE_ORE.getDefaultState(), 8, 8, 100, 0, 15);
        this.addOre(region, mask, BlockTypes.DIAMOND_ORE.getDefaultState(), 8, 1, 100, 0, 15);
        this.addOre(region, mask, BlockTypes.LAPIS_ORE.getDefaultState(), 7, 1, 100, 0, 15);
        this.addOre(region, mask, BlockTypes.EMERALD_ORE.getDefaultState(), 5, 1, 100, 4, 31);
    }
    
    default List<Countable<BlockType>> getBlockDistribution(final Region region) {
        final int[] counter = new int[BlockTypes.size()];
        for (final BlockVector3 pt : region) {
            final BlockType type = this.getBlock(pt).getBlockType();
            if (type == BlockTypes.__RESERVED__) {
                final int[] array = counter;
                final int n = 1;
                ++array[n];
            }
            else {
                final int[] array2 = counter;
                final int internalId = type.getInternalId();
                ++array2[internalId];
            }
        }
        final List<Countable<BlockType>> distribution = new ArrayList<Countable<BlockType>>();
        for (int i = 0; i < counter.length; ++i) {
            final int count = counter[i];
            if (count != 0) {
                distribution.add(new Countable<BlockType>(BlockTypes.get(i), count));
            }
        }
        Collections.sort(distribution);
        return distribution;
    }
    
    default List<Countable<BlockState>> getBlockDistributionWithData(final Region region) {
        final int[][] counter = new int[BlockTypes.size()][];
        for (final BlockVector3 pt : region) {
            final BlockState blk = this.getBlock(pt);
            final BlockType type = blk.getBlockType();
            if (type == BlockTypes.__RESERVED__) {
                int[] stateCounter = counter[1];
                if (stateCounter == null) {
                    stateCounter = (counter[1] = new int[BlockTypes.AIR.getMaxStateId() + 1]);
                }
                final int[] array = stateCounter;
                final int internalPropertiesId = BlockTypes.AIR.getDefaultState().getInternalPropertiesId();
                ++array[internalPropertiesId];
            }
            int[] stateCounter = counter[type.getInternalId()];
            if (stateCounter == null) {
                stateCounter = (counter[type.getInternalId()] = new int[type.getMaxStateId() + 1]);
            }
            final int[] array2 = stateCounter;
            final int internalPropertiesId2 = blk.getInternalPropertiesId();
            ++array2[internalPropertiesId2];
        }
        final List<Countable<BlockState>> distribution = new ArrayList<Countable<BlockState>>();
        for (int typeId = 0; typeId < counter.length; ++typeId) {
            final BlockType type2 = BlockTypes.get(typeId);
            final int[] stateCount = counter[typeId];
            if (stateCount != null) {
                for (int propId = 0; propId < stateCount.length; ++propId) {
                    final int count = stateCount[propId];
                    if (count != 0) {
                        final BlockState state = type2.withPropertyId(propId);
                        distribution.add(new Countable<BlockState>(state, count));
                    }
                }
            }
        }
        return distribution;
    }
    
    @Nullable
    default Operation commit() {
        return null;
    }
    
    default boolean cancel() {
        final ExtentTraverser<Extent> traverser = new ExtentTraverser<Extent>(this);
        final NullExtent nullExtent = new NullExtent(this, FaweCache.MANUAL);
        final ExtentTraverser<Extent> next = traverser.next();
        if (next != null) {
            final Extent child = next.get();
            if (child instanceof NullExtent) {
                return true;
            }
            traverser.setNext(nullExtent);
            child.cancel();
        }
        this.addProcessor(nullExtent);
        this.addPostProcessor(nullExtent);
        return true;
    }
    
    default int getMinY() {
        return this.getMinimumPoint().getY();
    }
    
    default int getMaxY() {
        return this.getMaximumPoint().getY();
    }
    
    default Clipboard lazyCopy(final Region region) {
        final WorldCopyClipboard faweClipboard = new WorldCopyClipboard(() -> this, region);
        faweClipboard.setOrigin(region.getMinimumPoint());
        return faweClipboard;
    }
    
    default int countBlocks(final Region region, final Set<BaseBlock> searchBlocks) {
        final BlockMask mask = new BlockMask(this, searchBlocks);
        return this.countBlocks(region, mask);
    }
    
    default int countBlocks(final Region region, final Mask searchMask) {
        Objects.requireNonNull(searchMask);
        final RegionVisitor visitor = new RegionVisitor(region, searchMask::test, this);
        Operations.completeBlindly(visitor);
        return visitor.getAffected();
    }
    
    default <B extends BlockStateHolder<B>> int setBlocks(final Region region, final B block) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)block);
        final boolean hasNbt = block instanceof BaseBlock && block.hasNbtData();
        int changes = 0;
        for (final BlockVector3 pos : region) {
            if (this.setBlock(pos, block)) {
                ++changes;
            }
        }
        return changes;
    }
    
    default int setBlocks(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)pattern);
        if (pattern instanceof final BlockPattern blockPattern) {
            return this.setBlocks(region, blockPattern.getBlock());
        }
        if (pattern instanceof final BlockStateHolder blockStateHolder) {
            return this.setBlocks(region, blockStateHolder);
        }
        int count = 0;
        for (final BlockVector3 pos : region) {
            if (pattern.apply(this, pos, pos)) {
                ++count;
            }
        }
        return count;
    }
    
    default <B extends BlockStateHolder<B>> int replaceBlocks(final Region region, final Set<BaseBlock> filter, final B replacement) throws MaxChangedBlocksException {
        return this.replaceBlocks(region, filter, (Pattern)replacement);
    }
    
    default int replaceBlocks(final Region region, final Set<BaseBlock> filter, final Pattern pattern) throws MaxChangedBlocksException {
        final Mask mask = (filter == null) ? new ExistingBlockMask(this) : new BlockMask(this, filter);
        return this.replaceBlocks(region, mask, pattern);
    }
    
    default int replaceBlocks(final Region region, final Mask mask, final Pattern pattern) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)mask);
        Preconditions.checkNotNull((Object)pattern);
        final BlockReplace replace = new BlockReplace(this, pattern);
        final RegionMaskingFilter filter = new RegionMaskingFilter(this, mask, replace);
        final RegionVisitor visitor = new RegionVisitor(region, filter, this);
        Operations.completeLegacy(visitor);
        return visitor.getAffected();
    }
    
    default int center(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)pattern);
        final Vector3 center = region.getCenter();
        final Region centerRegion = new CuboidRegion((this instanceof World) ? ((World)this) : null, BlockVector3.at((int)center.getX(), (int)center.getY(), (int)center.getZ()), BlockVector3.at(MathUtils.roundHalfUp(center.getX()), center.getY(), MathUtils.roundHalfUp(center.getZ())));
        return this.setBlocks(centerRegion, pattern);
    }
    
    default int setBlocks(final Set<BlockVector3> vset, final Pattern pattern) {
        if (vset instanceof final Region region) {
            return this.setBlocks(region, pattern);
        }
        int count = 0;
        for (final BlockVector3 pos : vset) {
            if (pattern.apply(this, pos, pos)) {
                ++count;
            }
        }
        return count;
    }
    
    default boolean relight(final int x, final int y, final int z) {
        return false;
    }
    
    default boolean relightBlock(final int x, final int y, final int z) {
        return false;
    }
    
    default boolean relightSky(final int x, final int y, final int z) {
        return false;
    }
    
    default Extent addProcessor(final IBatchProcessor processor) {
        return processor.construct(this);
    }
    
    default Extent addPostProcessor(final IBatchProcessor processor) {
        if (processor.getScope() != ProcessorScope.READING_SET_BLOCKS) {
            throw new IllegalArgumentException("You cannot alter blocks in a PostProcessor");
        }
        return processor.construct(this);
    }
    
    default Extent enableHistory(final AbstractChangeSet changeSet) {
        if (Settings.settings().HISTORY.SEND_BEFORE_HISTORY) {
            return this.addPostProcessor(changeSet);
        }
        return this.addProcessor(changeSet);
    }
    
    default Extent disableHistory() {
        return this;
    }
    
    default <T extends Filter> T apply(final Region region, final T filter, final boolean full) {
        return this.apply(region, filter);
    }
    
    default <T extends Filter> T apply(final Iterable<BlockVector3> positions, final T filter) {
        final ExtentFilterBlock block = new ExtentFilterBlock(this);
        for (final BlockVector3 pos : positions) {
            filter.applyBlock(block.init(pos));
        }
        return filter;
    }
}
