// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.event;

import java.util.UUID;
import org.bukkit.event.HandlerList;

public class PlayerPointsChangeEvent extends PlayerPointsEvent
{
    private static final HandlerList handlers;
    
    public PlayerPointsChangeEvent(final UUID playerId, final int change) {
        super(playerId, change);
    }
    
    public static HandlerList getHandlerList() {
        return PlayerPointsChangeEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return PlayerPointsChangeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
