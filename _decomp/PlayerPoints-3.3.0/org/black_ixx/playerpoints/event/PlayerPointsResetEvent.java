// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.event;

import java.util.UUID;
import org.bukkit.event.HandlerList;

public class PlayerPointsResetEvent extends PlayerPointsEvent
{
    private static final HandlerList handlers;
    
    public PlayerPointsResetEvent(final UUID id) {
        super(id, 0);
    }
    
    public static HandlerList getHandlerList() {
        return PlayerPointsResetEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return PlayerPointsResetEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
