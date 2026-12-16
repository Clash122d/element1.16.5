// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.api;

import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class UARIntervalChangeEvent extends Event implements Cancellable
{
    private boolean isCancelled;
    private int interval;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public UARIntervalChangeEvent(final int interval1) {
        this.isCancelled = false;
        this.interval = interval1;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    public void setInterval(final int interval1) {
        this.interval = interval1;
    }
    
    public int getInterval() {
        return this.interval;
    }
    
    public HandlerList getHandlers() {
        return UARIntervalChangeEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return UARIntervalChangeEvent.HANDLERS;
    }
}
