// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.branch.packet;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public final class PacketViewDistanceEvent extends PacketEvent
{
    private static final HandlerList handlers;
    private final int viewDistance;
    
    public HandlerList getHandlers() {
        return PacketViewDistanceEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PacketViewDistanceEvent.handlers;
    }
    
    public PacketViewDistanceEvent(final Player player, final int viewDistance) {
        super(player);
        this.viewDistance = viewDistance;
    }
    
    public int getViewDistance() {
        return this.viewDistance;
    }
    
    static {
        handlers = new HandlerList();
    }
}
