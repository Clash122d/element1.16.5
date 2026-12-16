// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.HandlerList;

public class CitizensEnableEvent extends CitizensEvent
{
    private static final HandlerList handlers;
    
    public HandlerList getHandlers() {
        return CitizensEnableEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return CitizensEnableEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
