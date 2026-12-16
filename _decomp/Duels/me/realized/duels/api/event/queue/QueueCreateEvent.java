// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.queue;

import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.queue.DQueue;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class QueueCreateEvent extends QueueEvent
{
    private static final HandlerList handlers;
    
    public QueueCreateEvent(@Nullable final CommandSender source, @NotNull final DQueue queue) {
        super(source, queue);
    }
    
    public static HandlerList getHandlerList() {
        return QueueCreateEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return QueueCreateEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
