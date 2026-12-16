// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.Events;

import com.wimbli.WorldBorder.WorldTrimTask;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class WorldBorderTrimStartEvent extends Event
{
    private static final HandlerList handlers;
    private final WorldTrimTask trimTask;
    
    public WorldBorderTrimStartEvent(final WorldTrimTask trimTask) {
        this.trimTask = trimTask;
    }
    
    public HandlerList getHandlers() {
        return WorldBorderTrimStartEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return WorldBorderTrimStartEvent.handlers;
    }
    
    public WorldTrimTask getTrimTask() {
        return this.trimTask;
    }
    
    static {
        handlers = new HandlerList();
    }
}
