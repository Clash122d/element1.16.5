// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.event;

import org.bukkit.event.HandlerList;

public class DecentHologramsReloadEvent extends DecentHologramsEvent
{
    private static final HandlerList HANDLERS;
    
    public DecentHologramsReloadEvent() {
        super(true);
    }
    
    public HandlerList getHandlers() {
        return DecentHologramsReloadEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return DecentHologramsReloadEvent.HANDLERS;
    }
    
    public static boolean isRegistered() {
        return DecentHologramsReloadEvent.HANDLERS.getRegisteredListeners().length > 0;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
