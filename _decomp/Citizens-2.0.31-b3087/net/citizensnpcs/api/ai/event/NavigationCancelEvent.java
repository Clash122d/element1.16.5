// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.event;

import net.citizensnpcs.api.ai.Navigator;
import org.bukkit.event.HandlerList;

public class NavigationCancelEvent extends NavigationCompleteEvent
{
    private final CancelReason reason;
    private static final HandlerList handlers;
    
    public NavigationCancelEvent(final Navigator navigator, final CancelReason reason) {
        super(navigator);
        this.reason = reason;
    }
    
    public CancelReason getCancelReason() {
        return this.reason;
    }
    
    @Override
    public HandlerList getHandlers() {
        return NavigationCancelEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NavigationCancelEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
