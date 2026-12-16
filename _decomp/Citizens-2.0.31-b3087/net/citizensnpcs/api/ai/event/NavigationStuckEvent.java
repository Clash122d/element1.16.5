// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.event;

import net.citizensnpcs.api.ai.Navigator;
import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.ai.StuckAction;

public class NavigationStuckEvent extends NavigationEvent
{
    private StuckAction action;
    private static final HandlerList handlers;
    
    public NavigationStuckEvent(final Navigator navigator, final StuckAction action) {
        super(navigator);
        this.action = action;
    }
    
    public StuckAction getAction() {
        return this.action;
    }
    
    public HandlerList getHandlers() {
        return NavigationStuckEvent.handlers;
    }
    
    public void setAction(final StuckAction action) {
        this.action = action;
    }
    
    public static HandlerList getHandlerList() {
        return NavigationStuckEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
