// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.event;

import xuan.cat.fartherviewdistance.api.data.PlayerView;
import org.bukkit.event.HandlerList;

public final class PlayerInitViewEvent extends ExtendChunkEvent
{
    private static final HandlerList handlers;
    
    public PlayerInitViewEvent(final PlayerView view) {
        super(view);
    }
    
    public HandlerList getHandlers() {
        return PlayerInitViewEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerInitViewEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
