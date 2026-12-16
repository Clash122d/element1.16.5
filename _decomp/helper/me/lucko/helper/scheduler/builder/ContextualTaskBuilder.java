// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler.builder;

import javax.annotation.Nonnull;
import me.lucko.helper.scheduler.Task;
import java.util.function.Consumer;

public interface ContextualTaskBuilder
{
    @Nonnull
    Task consume(@Nonnull final Consumer<Task> p0);
    
    @Nonnull
    Task run(@Nonnull final Runnable p0);
}
