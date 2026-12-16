// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.api;

import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UARForceEvent extends Event implements Cancellable
{
    private boolean isCancelled;
    private int seconds;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public UARForceEvent(final int seconds1) {
        this.isCancelled = false;
        this.seconds = seconds1;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    public void setSeconds(final int seconds1) {
        this.seconds = seconds1;
    }
    
    public int getSeconds() {
        return this.seconds;
    }
    
    public HandlerList getHandlers() {
        return UARForceEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return UARForceEvent.HANDLERS;
    }
}
