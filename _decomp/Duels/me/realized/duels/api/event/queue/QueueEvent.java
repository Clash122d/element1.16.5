// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.queue;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import me.realized.duels.api.queue.DQueue;
import me.realized.duels.api.event.SourcedEvent;

public abstract class QueueEvent extends SourcedEvent
{
    private final DQueue queue;
    
    QueueEvent(@Nullable final CommandSender source, @NotNull final DQueue queue) {
        super(source);
        Objects.requireNonNull(queue, "queue");
        this.queue = queue;
    }
    
    @NotNull
    public DQueue getQueue() {
        return this.queue;
    }
}
