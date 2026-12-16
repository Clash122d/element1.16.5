// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import com.fastasyncworldedit.core.extent.SingleRegionExtent;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.queue.IBlocks;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import com.fastasyncworldedit.core.queue.Filter;
import com.fastasyncworldedit.core.queue.IChunk;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Set;
import com.sk89q.worldedit.internal.util.NonAbstractForCompatibility;
import com.sk89q.worldedit.internal.util.DeprecationUtil;
import com.sk89q.worldedit.math.Vector3;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.sk89q.worldedit.math.BlockVector3;

public interface Region extends Iterable<BlockVector3>, Cloneable, IBatchProcessor
{
    BlockVector3 getMinimumPoint();
    
    BlockVector3 getMaximumPoint();
    
    default BlockVector3 getDimensions() {
        return this.getMaximumPoint().subtract(this.getMinimumPoint()).add(1, 1, 1);
    }
    
    default CuboidRegion getBoundingBox() {
        return new CuboidRegion(this.getMinimumPoint(), this.getMaximumPoint());
    }
    
    default Vector3 getCenter() {
        return this.getMinimumPoint().add(this.getMaximumPoint()).toVector3().divide(2.0);
    }
    
    @Deprecated
    default int getArea() {
        return (int)this.getVolume();
    }
    
    @NonAbstractForCompatibility(delegateName = "getArea", delegateParams = {})
    default long getVolume() {
        DeprecationUtil.checkDelegatingOverride(this.getClass());
        return this.getArea();
    }
    
    int getWidth();
    
    int getHeight();
    
    int getLength();
    
    void expand(final BlockVector3... changes) throws RegionOperationException;
    
    void contract(final BlockVector3... changes) throws RegionOperationException;
    
    void shift(final BlockVector3 change) throws RegionOperationException;
    
    boolean contains(final BlockVector3 position);
    
    Set<BlockVector2> getChunks();
    
    Set<BlockVector3> getChunkCubes();
    
    @Nullable
    World getWorld();
    
    void setWorld(@Nullable final World world);
    
    Region clone();
    
    List<BlockVector2> polygonize(final int maxPoints);
    
    default boolean contains(final int x, final int y, final int z) {
        return this.contains(BlockVector3.at(x, y, z));
    }
    
    default boolean contains(final int x, final int z) {
        return this.contains(BlockVector3.at(x, 0, z));
    }
    
    default boolean isGlobal() {
        final BlockVector3 pos1 = this.getMinimumPoint();
        final BlockVector3 pos2 = this.getMaximumPoint();
        return pos1.getBlockX() == Integer.MIN_VALUE && pos1.getBlockZ() == Integer.MIN_VALUE && pos2.getBlockX() == Integer.MAX_VALUE && pos2.getBlockZ() == Integer.MAX_VALUE && pos1.getBlockY() <= WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY() && pos2.getBlockY() >= WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY();
    }
    
    default int getMinimumY() {
        return this.getMinimumPoint().getY();
    }
    
    default int getMaximumY() {
        return this.getMaximumPoint().getY();
    }
    
    default void filter(final IChunk chunk, final Filter filter, ChunkFilterBlock block, final IChunkGet get, final IChunkSet set, final boolean full) {
        final int minSection = Math.max(get.getMinSectionPosition(), this.getMinimumY() >> 4);
        final int maxSection = Math.min(get.getMaxSectionPosition(), this.getMaximumY() >> 4);
        block = block.initChunk(chunk.getX(), chunk.getZ());
        for (int layer = minSection; layer <= maxSection; ++layer) {
            if ((!full && !get.hasSection(layer)) || !filter.appliesLayer(chunk, layer)) {
                return;
            }
            block = block.initLayer(get, set, layer);
            block.filter(filter, this);
        }
    }
    
    default void filter(final IChunk chunk, final Filter filter, final ChunkFilterBlock block, final IChunkGet get, final IChunkSet set, final int minY, final int maxY, final boolean full) {
        int minSection = minY >> 4;
        int maxSection = maxY >> 4;
        final int yStart = minY & 0xF;
        final int yEnd = maxY & 0xF;
        if (minSection == maxSection) {
            this.filter(chunk, filter, block, get, set, minSection, yStart, yEnd, full);
            return;
        }
        if (yStart != 0) {
            this.filter(chunk, filter, block, get, set, minSection, yStart, 15, full);
            ++minSection;
        }
        if (yEnd != 15) {
            this.filter(chunk, filter, block, get, set, maxSection, 0, yEnd, full);
            --maxSection;
        }
        for (int layer = minSection; layer <= maxSection; ++layer) {
            this.filter(chunk, filter, block, get, set, layer, full);
        }
    }
    
    default void filter(final IChunk chunk, final Filter filter, ChunkFilterBlock block, final IChunkGet get, final IChunkSet set, final int layer, final boolean full) {
        if ((!full && !get.hasSection(layer)) || !filter.appliesLayer(chunk, layer)) {
            return;
        }
        block = block.initLayer(get, set, layer);
        block.filter(filter);
    }
    
    default void filter(final IChunk chunk, final Filter filter, ChunkFilterBlock block, final IChunkGet get, final IChunkSet set, final int layer, final int minX, final int minY, final int minZ, final int maxX, final int maxY, final int maxZ, final boolean full) {
        if ((!full && !get.hasSection(layer)) || !filter.appliesLayer(chunk, layer)) {
            return;
        }
        block = block.initLayer(get, set, layer);
        block.filter(filter, minX, minY, minZ, maxX, maxY, maxZ);
    }
    
    default void filter(final IChunk chunk, final Filter filter, ChunkFilterBlock block, final IChunkGet get, final IChunkSet set, final int layer, final int yStart, final int yEnd, final boolean full) {
        if ((!full && !get.hasSection(layer)) || !filter.appliesLayer(chunk, layer)) {
            return;
        }
        block = block.initLayer(get, set, layer);
        block.filter(filter, yStart, yEnd);
    }
    
    default boolean containsEntireCuboid(final int bx, final int tx, final int by, final int ty, final int bz, final int tz) {
        return this.contains(bx, by, bz) && this.contains(bx, by, tz) && this.contains(tx, by, bz) && this.contains(tx, by, tz) && this.contains(bx, ty, bz) && this.contains(bx, ty, tz) && this.contains(tx, ty, bz) && this.contains(tx, ty, tz);
    }
    
    default boolean containsChunk(final int chunkX, final int chunkZ) {
        final int bx = chunkX << 4;
        final int bz = chunkZ << 4;
        final int tx = bx + 15;
        final int tz = bz + 15;
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        return tx >= min.getX() && bx <= max.getX() && tz >= min.getZ() && bz <= max.getZ();
    }
    
    default IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final int bx = chunk.getX() << 4;
        final int bz = chunk.getZ() << 4;
        final int tx = bx + 15;
        final int tz = bz + 15;
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        if (tx >= min.getX() && bx <= max.getX() && tz >= min.getZ() && bz <= max.getZ()) {
            boolean processExtra = false;
            for (int layer = this.getMinimumY() >> 4; layer <= this.getMaximumY() >> 4; ++layer) {
                final int by = layer << 4;
                final int ty = by + 15;
                if (!this.containsEntireCuboid(bx, tx, by, ty, bz, tz)) {
                    processExtra = true;
                    final char[] arr = set.load(layer);
                    int y = 0;
                    int index = 0;
                    while (y < 16) {
                        for (int z = 0; z < 16; ++z) {
                            for (int x = 0; x < 16; ++x, ++index) {
                                if (arr[index] != '\0' && !this.contains(x, y, z)) {
                                    arr[index] = '\0';
                                }
                            }
                        }
                        ++y;
                    }
                    set.setBlocks(layer, arr);
                }
            }
            if (processExtra) {
                this.trimNBT(set, this::contains);
            }
            return set;
        }
        return null;
    }
    
    default IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set, final boolean asBlacklist) {
        if (!asBlacklist) {
            return this.processSet(chunk, get, set);
        }
        final int bx = chunk.getX() << 4;
        final int bz = chunk.getZ() << 4;
        final int tx = bx + 15;
        final int tz = bz + 15;
        final BlockVector3 min = this.getMinimumPoint();
        final BlockVector3 max = this.getMaximumPoint();
        if (tx >= min.getX() && bx <= max.getX() && tz >= min.getZ() && bz <= max.getZ()) {
            boolean processExtra = false;
            for (int layer = this.getMinimumY() >> 4; layer <= this.getMaximumY() >> 4; ++layer) {
                final int by = layer << 4;
                final int ty = by + 15;
                if (this.containsEntireCuboid(bx, tx, by, ty, bz, tz)) {
                    set.setBlocks(layer, FaweCache.INSTANCE.EMPTY_CHAR_4096);
                    processExtra = true;
                }
                else {
                    final char[] arr = set.load(layer);
                    int y = 0;
                    int index = 0;
                    while (y < 16) {
                        for (int z = 0; z < 16; ++z) {
                            for (int x = 0; x < 16; ++x, ++index) {
                                if (arr[index] != '\0' && this.contains(x, y, z)) {
                                    arr[index] = '\0';
                                    processExtra = true;
                                }
                            }
                        }
                        ++y;
                    }
                    if (processExtra) {
                        set.setBlocks(layer, arr);
                    }
                }
            }
            if (processExtra) {
                this.trimNBT(set, bv3 -> !this.contains(bv3));
            }
            return set;
        }
        return null;
    }
    
    default Extent construct(final Extent child) {
        if (this.isGlobal()) {
            return child;
        }
        return new SingleRegionExtent(child, FaweLimit.MAX, this);
    }
    
    default ProcessorScope getScope() {
        return ProcessorScope.REMOVING_BLOCKS;
    }
}
