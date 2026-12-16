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

public class QueueLeaveEvent extends QueueEvent
{
    private static final HandlerList handlers;
    private final Player source;
    
    public QueueLeaveEvent(@NotNull final Player source, @NotNull final DQueue queue) {
        super((CommandSender)source, queue);
        Objects.requireNonNull(source, "source");
        this.source = source;
    }
    
    public static HandlerList getHandlerList() {
        return QueueLeaveEvent.handlers;
    }
    
    @NotNull
    public Player getSource() {
        return this.source;
    }
    
    public HandlerList getHandlers() {
        return QueueLeaveEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
