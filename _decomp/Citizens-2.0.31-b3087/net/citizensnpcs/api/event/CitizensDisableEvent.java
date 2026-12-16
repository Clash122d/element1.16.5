// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.HandlerList;

public class CitizensDisableEvent extends CitizensEvent
{
    private static final HandlerList handlers;
    
    public HandlerList getHandlers() {
        return CitizensDisableEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return CitizensDisableEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
