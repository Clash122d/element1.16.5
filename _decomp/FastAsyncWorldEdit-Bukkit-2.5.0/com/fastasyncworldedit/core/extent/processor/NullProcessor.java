// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor;

import com.sk89q.worldedit.extent.NullExtent;
import com.sk89q.worldedit.extent.Extent;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import javax.annotation.Nonnull;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public final class NullProcessor implements IBatchProcessor
{
    private static final NullProcessor instance;
    
    public static NullProcessor getInstance() {
        return NullProcessor.instance;
    }
    
    @Nullable
    @Override
    public IChunkSet processSet(@Nonnull final IChunk chunk, @Nonnull final IChunkGet get, @Nonnull final IChunkSet set) {
        return null;
    }
    
    @Nonnull
    @Override
    public Extent construct(@Nonnull final Extent child) {
        return new NullExtent();
    }
    
    private NullProcessor() {
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.ADDING_BLOCKS;
    }
    
    static {
        instance = new NullProcessor();
    }
}
