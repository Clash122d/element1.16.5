// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor;

import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.history.changeset.AbstractChangeSet;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.sk89q.worldedit.extent.Extent;

public abstract class ExtentBatchProcessorHolder extends BatchProcessorHolder implements Extent
{
    @Override
    public Extent addProcessor(final IBatchProcessor processor) {
        this.join(processor);
        return this;
    }
    
    @Override
    public Extent addPostProcessor(final IBatchProcessor processor) {
        this.joinPost(processor);
        return this;
    }
    
    @Override
    public Extent enableHistory(final AbstractChangeSet changeSet) {
        if (Settings.settings().HISTORY.SEND_BEFORE_HISTORY) {
            return this.addPostProcessor(changeSet);
        }
        return this.addProcessor(changeSet);
    }
    
    @Override
    public Extent disableHistory() {
        this.remove(AbstractChangeSet.class);
        return this;
    }
}
