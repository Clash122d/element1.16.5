// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor.lighting;

import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public class RelightProcessor implements IBatchProcessor
{
    private final Relighter relighter;
    
    public RelightProcessor(final Relighter relighter) {
        if (relighter instanceof NullRelighter) {
            throw new IllegalArgumentException("NullRelighter cannot be used for a RelightProcessor");
        }
        this.relighter = relighter;
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        if (Settings.settings().LIGHTING.MODE == 2) {
            this.relighter.addChunk(chunk.getX(), chunk.getZ(), null, chunk.getBitMask());
        }
        else if (Settings.settings().LIGHTING.MODE == 1) {
            final byte[] fix = new byte[get.getSectionCount()];
            boolean relight = false;
            for (int i = get.getMaxSectionPosition(); i >= get.getMinSectionPosition(); --i) {
                if (set.hasSection(i)) {
                    relight = true;
                    break;
                }
                fix[i - get.getMinSectionPosition()] = 1;
            }
            if (relight) {
                this.relighter.addChunk(chunk.getX(), chunk.getZ(), fix, chunk.getBitMask());
            }
        }
        return set;
    }
    
    @Nullable
    @Override
    public Extent construct(final Extent child) {
        throw new UnsupportedOperationException("Processing only");
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.READING_SET_BLOCKS;
    }
}
