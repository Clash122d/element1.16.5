// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.event;

import net.citizensnpcs.api.ai.Navigator;
import org.bukkit.event.HandlerList;

public class NavigationCompleteEvent extends NavigationEvent
{
    private static final HandlerList handlers;
    
    public NavigationCompleteEvent(final Navigator navigator) {
        super(navigator);
    }
    
    public HandlerList getHandlers() {
        return NavigationCompleteEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NavigationCompleteEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
