// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.queue;

import java.util.Objects;
import org.bukkit.command.CommandSender;
import me.realized.duels.api.queue.DQueue;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class QueueJoinEvent extends QueueEvent implements Cancellable
{
    private static final HandlerList handlers;
    private final Player source;
    private boolean cancelled;
    
    public QueueJoinEvent(@NotNull final Player source, @NotNull final DQueue queue) {
        super((CommandSender)source, queue);
        Objects.requireNonNull(source, "source");
        this.source = source;
    }
    
    public static HandlerList getHandlerList() {
        return QueueJoinEvent.handlers;
    }
    
    @NotNull
    public Player getSource() {
        return this.source;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return QueueJoinEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
