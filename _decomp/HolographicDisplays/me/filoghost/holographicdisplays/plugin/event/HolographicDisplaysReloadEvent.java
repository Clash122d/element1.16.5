// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.event;

import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class HolographicDisplaysReloadEvent extends Event
{
    private static final HandlerList handlers;
    
    public HandlerList getHandlers() {
        return HolographicDisplaysReloadEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return HolographicDisplaysReloadEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
