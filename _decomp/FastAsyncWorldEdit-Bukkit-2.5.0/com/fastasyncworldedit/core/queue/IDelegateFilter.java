// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import javax.annotation.Nullable;
import com.sk89q.worldedit.regions.Region;

public interface IDelegateFilter extends Filter
{
    Filter getParent();
    
    default boolean appliesChunk(final int chunkX, final int chunkZ) {
        return this.getParent().appliesChunk(chunkX, chunkZ);
    }
    
    default <V extends IChunk> V applyChunk(final V chunk, @Nullable final Region region) {
        return this.getParent().applyChunk(chunk, region);
    }
    
    default boolean appliesLayer(final IChunk chunk, final int layer) {
        return this.getParent().appliesLayer(chunk, layer);
    }
    
    default void applyBlock(final FilterBlock block) {
        this.getParent().applyBlock(block);
    }
    
    default void finishChunk(final IChunk chunk) {
        this.getParent().finishChunk(chunk);
    }
    
    default void join() {
        this.getParent().join();
    }
    
    default Filter fork() {
        final Filter fork = this.getParent().fork();
        if (fork != this.getParent()) {
            return this.newInstance(fork);
        }
        return this;
    }
    
    Filter newInstance(final Filter other);
}
