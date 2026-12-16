// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.HandlerList;

public class CitizensPreReloadEvent extends CitizensEvent
{
    private static final HandlerList handlers;
    
    public HandlerList getHandlers() {
        return CitizensPreReloadEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return CitizensPreReloadEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
