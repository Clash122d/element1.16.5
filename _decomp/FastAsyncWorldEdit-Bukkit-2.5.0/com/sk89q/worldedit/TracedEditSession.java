// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.internal.util.ErrorReporting;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.util.eventbus.EventBus;
import java.lang.ref.Cleaner;

class TracedEditSession extends EditSession
{
    private static final Cleaner cleaner;
    private final TraceRecord record;
    private final Cleaner.Cleanable cleanable;
    
    @Deprecated
    TracedEditSession(final EventBus eventBus, @Nullable final World world, final int maxBlocks, @Nullable final BlockBag blockBag, @Nullable final Actor actor, final boolean tracing) {
        super(new EditSessionBuilder(eventBus).world(world).maxBlocks(maxBlocks).blockBag(blockBag).actor(actor).tracing(tracing));
        this.record = new TraceRecord(actor);
        this.cleanable = TracedEditSession.cleaner.register(this, this.record);
    }
    
    @Override
    public void close() {
        try {
            super.close();
        }
        finally {
            this.record.committed = true;
            this.cleanable.clean();
        }
    }
    
    static {
        cleaner = Cleaner.create();
    }
    
    private static final class TraceRecord implements Runnable
    {
        private final Throwable stacktrace;
        private final Actor actor;
        private volatile boolean committed;
        
        private TraceRecord(final Actor actor) {
            this.stacktrace = new Throwable("An EditSession was not closed.");
            this.committed = false;
            this.actor = actor;
        }
        
        @Override
        public void run() {
            if (!this.committed) {
                WorldEdit.logger.warn("####### EDIT SESSION NOT CLOSED #######");
                WorldEdit.logger.warn("This means that some code did not close their EditSession.");
                WorldEdit.logger.warn("Here is a stacktrace from the creation of this EditSession:", this.stacktrace);
                ErrorReporting.trigger(this.actor, this.stacktrace);
            }
        }
    }
}
