// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.api;

import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UARAutoDelayEvent extends Event implements Cancellable
{
    private boolean isCancelled;
    private static final HandlerList HANDLERS;
    private int delayedBySeconds;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public UARAutoDelayEvent(final int delayedBySeconds1) {
        this.delayedBySeconds = delayedBySeconds1;
        this.isCancelled = false;
    }
    
    public int getDelayedBySeconds() {
        return this.delayedBySeconds;
    }
    
    public void setDelayedBySeconds(final int delayedBySeconds1) {
        this.delayedBySeconds = delayedBySeconds1;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    public HandlerList getHandlers() {
        return UARAutoDelayEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return UARAutoDelayEvent.HANDLERS;
    }
}
