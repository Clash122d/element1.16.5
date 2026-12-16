// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.api.event;

import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class BukkitTABLoadEvent extends Event
{
    private static final HandlerList handlers;
    
    public HandlerList getHandlers() {
        return BukkitTABLoadEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return BukkitTABLoadEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
