// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.request;

import me.realized.duels.api.request.Request;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class RequestDenyEvent extends RequestEvent
{
    private static final HandlerList handlers;
    
    public RequestDenyEvent(@NotNull final Player source, @NotNull final Player target, @NotNull final Request request) {
        super(source, target, request);
    }
    
    public static HandlerList getHandlerList() {
        return RequestDenyEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return RequestDenyEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
