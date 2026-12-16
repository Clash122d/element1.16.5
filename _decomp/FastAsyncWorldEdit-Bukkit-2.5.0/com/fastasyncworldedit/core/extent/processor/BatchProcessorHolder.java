// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor;

import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public class BatchProcessorHolder implements IBatchProcessorHolder
{
    private IBatchProcessor processor;
    private IBatchProcessor postProcessor;
    
    public BatchProcessorHolder() {
        this.processor = EmptyBatchProcessor.getInstance();
        this.postProcessor = EmptyBatchProcessor.getInstance();
    }
    
    @Override
    public IBatchProcessor getProcessor() {
        return this.processor;
    }
    
    @Override
    public IBatchProcessor getPostProcessor() {
        return this.postProcessor;
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return this.getProcessor().processSet(chunk, get, set);
    }
    
    @Override
    public Future<?> postProcessSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return this.getPostProcessor().postProcessSet(chunk, get, set);
    }
    
    @Override
    public void postProcess(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        this.getPostProcessor().postProcess(chunk, get, set);
    }
    
    @Override
    public void flush() {
        this.getProcessor().flush();
    }
    
    @Override
    public void setProcessor(final IBatchProcessor set) {
        this.processor = set;
    }
    
    @Override
    public void setPostProcessor(final IBatchProcessor set) {
        this.postProcessor = set;
    }
    
    @Override
    public String toString() {
        final IBatchProcessor tmp = this.getProcessor();
        return super.toString() + "{" + ((tmp == this) ? "" : this.getProcessor());
    }
    
    @Override
    public ProcessorScope getScope() {
        return this.getProcessor().getScope();
    }
}
