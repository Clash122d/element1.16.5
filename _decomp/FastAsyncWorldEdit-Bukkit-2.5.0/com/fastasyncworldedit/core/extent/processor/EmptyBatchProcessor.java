// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor;

import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public final class EmptyBatchProcessor implements IBatchProcessor
{
    private static final EmptyBatchProcessor instance;
    
    public static EmptyBatchProcessor getInstance() {
        return EmptyBatchProcessor.instance;
    }
    
    @Nonnull
    @Override
    public Extent construct(@Nullable final Extent child) {
        return child;
    }
    
    @Nonnull
    @Override
    public IChunkSet processSet(@Nullable final IChunk chunk, @Nullable final IChunkGet get, @Nullable final IChunkSet set) {
        return set;
    }
    
    @Nonnull
    @Override
    public IBatchProcessor join(@Nullable final IBatchProcessor other) {
        return other;
    }
    
    @Nonnull
    @Override
    public IBatchProcessor joinPost(@Nullable final IBatchProcessor other) {
        return other;
    }
    
    private EmptyBatchProcessor() {
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.ADDING_BLOCKS;
    }
    
    static {
        instance = new EmptyBatchProcessor();
    }
}
