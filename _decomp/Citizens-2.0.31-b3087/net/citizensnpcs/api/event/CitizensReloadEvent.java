// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.HandlerList;

public class CitizensReloadEvent extends CitizensEvent
{
    private static final HandlerList handlers;
    
    public HandlerList getHandlers() {
        return CitizensReloadEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return CitizensReloadEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
