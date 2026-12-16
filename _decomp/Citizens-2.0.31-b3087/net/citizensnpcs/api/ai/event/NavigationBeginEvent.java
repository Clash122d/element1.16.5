// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.event;

import net.citizensnpcs.api.ai.Navigator;
import org.bukkit.event.HandlerList;

public class NavigationBeginEvent extends NavigationEvent
{
    private static final HandlerList handlers;
    
    public NavigationBeginEvent(final Navigator navigator) {
        super(navigator);
    }
    
    public HandlerList getHandlers() {
        return NavigationBeginEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NavigationBeginEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
