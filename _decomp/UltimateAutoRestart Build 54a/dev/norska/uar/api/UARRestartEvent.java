// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.api;

import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UARRestartEvent extends Event implements Cancellable
{
    private boolean isCancelled;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public UARRestartEvent() {
        this.isCancelled = false;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    public HandlerList getHandlers() {
        return UARRestartEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return UARRestartEvent.HANDLERS;
    }
}
