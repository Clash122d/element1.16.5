// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.queue.sign;

import me.realized.duels.api.queue.sign.QueueSign;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class QueueSignRemoveEvent extends QueueSignEvent
{
    private static final HandlerList handlers;
    
    public QueueSignRemoveEvent(@NotNull final Player source, @NotNull final QueueSign queueSign) {
        super(source, queueSign);
    }
    
    public static HandlerList getHandlerList() {
        return QueueSignRemoveEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return QueueSignRemoveEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
