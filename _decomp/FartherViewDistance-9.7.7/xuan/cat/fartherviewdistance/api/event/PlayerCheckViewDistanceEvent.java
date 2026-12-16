// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.event;

import xuan.cat.fartherviewdistance.api.data.PlayerView;
import org.bukkit.event.HandlerList;

public final class PlayerCheckViewDistanceEvent extends ExtendChunkEvent
{
    private static final HandlerList handlers;
    private final int serverDistance;
    private final int clientDistance;
    private final int maxDistance;
    private Integer forciblyDistance;
    
    public PlayerCheckViewDistanceEvent(final PlayerView view, final int serverDistance, final int clientDistance, final int maxDistance) {
        super(view);
        this.serverDistance = serverDistance;
        this.clientDistance = clientDistance;
        this.maxDistance = maxDistance;
    }
    
    public int getClientDistance() {
        return this.clientDistance;
    }
    
    public int getMaxDistance() {
        return this.maxDistance;
    }
    
    public int getServerDistance() {
        return this.serverDistance;
    }
    
    public Integer getForciblyDistance() {
        return this.forciblyDistance;
    }
    
    public void setForciblyDistance(final Integer forciblyDistance) {
        this.forciblyDistance = forciblyDistance;
    }
    
    public HandlerList getHandlers() {
        return PlayerCheckViewDistanceEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerCheckViewDistanceEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
