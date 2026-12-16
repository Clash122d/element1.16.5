// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import java.util.Iterator;
import java.util.Set;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import javax.annotation.Nullable;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.concurrent.Future;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.extent.processor.IBatchProcessorHolder;
import java.io.Flushable;

public interface IQueueExtent<T extends IChunk> extends Flushable, Trimable, IChunkExtent<T>, IBatchProcessorHolder
{
    default boolean isQueueEnabled() {
        return true;
    }
    
    void enableQueue();
    
    void disableQueue();
    
    void init(final Extent extent, final IChunkCache<IChunkGet> get, final IChunkCache<IChunkSet> set);
    
    IChunkGet getCachedGet(final int chunkX, final int chunkZ);
    
    IChunkSet getCachedSet(final int chunkX, final int chunkZ);
    
     <V extends Future<V>> V submit(final T chunk);
    
    default BlockVector3 getMinimumPoint() {
        return BlockVector3.at(-30000000, this.getMinY(), -30000000);
    }
    
    default BlockVector3 getMaximumPoint() {
        return BlockVector3.at(30000000, this.getMaxY(), 30000000);
    }
    
    void setFastMode(final boolean fastMode);
    
    boolean isFastMode();
    
    T create(final boolean isFull);
    
    default T wrap(final T root) {
        return root;
    }
    
    @Nullable
    default Operation commit() {
        this.flush();
        return null;
    }
    
    void flush();
    
    ChunkFilterBlock initFilterBlock();
    
    int size();
    
    boolean isEmpty();
    
    default ChunkFilterBlock apply(ChunkFilterBlock block, final Filter filter, final Region region, final int chunkX, final int chunkZ, final boolean full) {
        if (!filter.appliesChunk(chunkX, chunkZ)) {
            return block;
        }
        T chunk = this.getOrCreateChunk(chunkX, chunkZ);
        chunk.init((IQueueExtent<IChunk>)this, chunkX, chunkZ);
        chunk.setFastMode(this.isFastMode());
        final T newChunk = filter.applyChunk(chunk, region);
        if (newChunk != null) {
            chunk = newChunk;
            if (block == null) {
                block = this.initFilterBlock();
            }
            chunk.filterBlocks(filter, block, region, full);
        }
        this.submit(chunk);
        return block;
    }
    
    default <T extends Filter> T apply(final Region region, final T filter, final boolean full) {
        final Set<BlockVector2> chunks = region.getChunks();
        ChunkFilterBlock block = null;
        for (final BlockVector2 chunk : chunks) {
            block = this.apply(block, filter, region, chunk.getX(), chunk.getZ(), full);
        }
        this.flush();
        return filter;
    }
}
