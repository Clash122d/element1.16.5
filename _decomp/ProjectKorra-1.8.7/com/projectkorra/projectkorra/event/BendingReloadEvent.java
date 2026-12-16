// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class BendingReloadEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final CommandSender sender;
    private boolean cancelled;
    
    public BendingReloadEvent(final CommandSender sender) {
        this.cancelled = false;
        this.sender = sender;
    }
    
    public static HandlerList getHandlerList() {
        return BendingReloadEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return BendingReloadEvent.handlers;
    }
    
    public CommandSender getSender() {
        return this.sender;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    static {
        handlers = new HandlerList();
    }
}
