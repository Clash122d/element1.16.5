// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.event;

import org.bukkit.event.HandlerList;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MVWorldDeleteEvent extends Event implements Cancellable
{
    private boolean cancelled;
    private final MultiverseWorld world;
    private final boolean removeFromConfig;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public MVWorldDeleteEvent(final MultiverseWorld world, final boolean removeFromConfig) {
        this.cancelled = false;
        if (world == null) {
            throw new IllegalArgumentException("world can't be null!");
        }
        this.world = world;
        this.removeFromConfig = removeFromConfig;
    }
    
    public HandlerList getHandlers() {
        return MVWorldDeleteEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return MVWorldDeleteEvent.HANDLERS;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public MultiverseWorld getWorld() {
        return this.world;
    }
    
    public boolean removeWorldFromConfig() {
        return this.removeFromConfig;
    }
}
