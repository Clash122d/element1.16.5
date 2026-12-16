// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.Events;

import com.wimbli.WorldBorder.WorldFillTask;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class WorldBorderFillStartEvent extends Event
{
    private static final HandlerList handlers;
    private final WorldFillTask fillTask;
    
    public WorldBorderFillStartEvent(final WorldFillTask worldFillTask) {
        this.fillTask = worldFillTask;
    }
    
    public HandlerList getHandlers() {
        return WorldBorderFillStartEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return WorldBorderFillStartEvent.handlers;
    }
    
    public WorldFillTask getFillTask() {
        return this.fillTask;
    }
    
    static {
        handlers = new HandlerList();
    }
}
