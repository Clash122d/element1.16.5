// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor;

import com.sk89q.worldedit.extent.Extent;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public interface IBatchProcessorHolder extends IBatchProcessor
{
    IBatchProcessor getProcessor();
    
    IBatchProcessor getPostProcessor();
    
    void setProcessor(final IBatchProcessor set);
    
    void setPostProcessor(final IBatchProcessor set);
    
    default IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return this.getProcessor().processSet(chunk, get, set);
    }
    
    default Future<?> postProcessSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return this.getPostProcessor().postProcessSet(chunk, get, set);
    }
    
    default void postProcess(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        this.getPostProcessor().postProcess(chunk, get, set);
    }
    
    default boolean processGet(final int chunkX, final int chunkZ) {
        return this.getProcessor().processGet(chunkX, chunkZ);
    }
    
    default Extent construct(final Extent child) {
        return this.getProcessor().construct(child);
    }
    
    default IBatchProcessor join(final IBatchProcessor other) {
        this.setProcessor(this.getProcessor().join(other));
        return this;
    }
    
    default IBatchProcessor joinPost(final IBatchProcessor other) {
        this.setPostProcessor(this.getPostProcessor().joinPost(other));
        return this;
    }
    
    default <T extends IBatchProcessor> IBatchProcessor remove(final Class<T> clazz) {
        this.setProcessor(this.getProcessor().remove(clazz));
        return this;
    }
}
