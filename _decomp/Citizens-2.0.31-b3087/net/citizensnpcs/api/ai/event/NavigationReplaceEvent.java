// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.event;

import net.citizensnpcs.api.ai.Navigator;
import org.bukkit.event.HandlerList;

public class NavigationReplaceEvent extends NavigationCancelEvent
{
    private static final HandlerList handlers;
    
    public NavigationReplaceEvent(final Navigator navigator) {
        super(navigator, CancelReason.REPLACE);
    }
    
    @Override
    public HandlerList getHandlers() {
        return NavigationReplaceEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NavigationReplaceEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
