// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.event;

import xuan.cat.fartherviewdistance.api.data.PlayerView;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public final class PlayerSendViewDistanceEvent extends ExtendChunkEvent implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancel;
    private int distance;
    
    public PlayerSendViewDistanceEvent(final PlayerView view, final int distance) {
        super(view);
        this.cancel = false;
        this.distance = distance;
    }
    
    public int getDistance() {
        return this.distance;
    }
    
    public void setDistance(final int distance) {
        this.distance = distance;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancel = cancel;
    }
    
    public HandlerList getHandlers() {
        return PlayerSendViewDistanceEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerSendViewDistanceEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
