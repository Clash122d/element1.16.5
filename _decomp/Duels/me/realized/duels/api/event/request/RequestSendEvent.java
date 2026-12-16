// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.request;

import me.realized.duels.api.request.Request;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class RequestSendEvent extends RequestEvent implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    
    public RequestSendEvent(@NotNull final Player source, @NotNull final Player target, @NotNull final Request request) {
        super(source, target, request);
    }
    
    public static HandlerList getHandlerList() {
        return RequestSendEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return RequestSendEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
