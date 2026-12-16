// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler.builder;

import java.util.concurrent.TimeUnit;
import me.lucko.helper.promise.ThreadContext;
import javax.annotation.Nonnull;

public interface TaskBuilder
{
    @Nonnull
    default TaskBuilder newBuilder() {
        return TaskBuilderImpl.INSTANCE;
    }
    
    @Nonnull
    default ThreadContextual on(@Nonnull final ThreadContext context) {
        switch (context) {
            case SYNC: {
                return this.sync();
            }
            case ASYNC: {
                return this.async();
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    @Nonnull
    ThreadContextual sync();
    
    @Nonnull
    ThreadContextual async();
    
    public interface DelayedTime extends Delayed
    {
        @Nonnull
        ContextualTaskBuilder every(final long p0, final TimeUnit p1);
    }
    
    public interface Delayed extends ContextualPromiseBuilder
    {
    }
    
    public interface DelayedTick extends Delayed
    {
        @Nonnull
        ContextualTaskBuilder every(final long p0);
    }
    
    public interface ThreadContextual
    {
        @Nonnull
        ContextualPromiseBuilder now();
        
        @Nonnull
        DelayedTick after(final long p0);
        
        @Nonnull
        DelayedTime after(final long p0, @Nonnull final TimeUnit p1);
        
        @Nonnull
        ContextualTaskBuilder afterAndEvery(final long p0);
        
        @Nonnull
        ContextualTaskBuilder afterAndEvery(final long p0, @Nonnull final TimeUnit p1);
        
        @Nonnull
        ContextualTaskBuilder every(final long p0);
        
        @Nonnull
        ContextualTaskBuilder every(final long p0, @Nonnull final TimeUnit p1);
    }
}
