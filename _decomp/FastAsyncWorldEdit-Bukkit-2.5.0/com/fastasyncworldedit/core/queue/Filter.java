// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import javax.annotation.Nullable;
import com.sk89q.worldedit.regions.Region;

public interface Filter
{
    default boolean appliesChunk(final int chunkX, final int chunkZ) {
        return true;
    }
    
    default <T extends IChunk> T applyChunk(final T chunk, @Nullable final Region region) {
        return chunk;
    }
    
    default boolean appliesLayer(final IChunk chunk, final int layer) {
        return true;
    }
    
    default void applyBlock(final FilterBlock block) {
    }
    
    default void finishChunk(final IChunk chunk) {
    }
    
    default Filter fork() {
        return this;
    }
    
    default void join() {
    }
}
