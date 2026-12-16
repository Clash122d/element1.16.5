// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.branch.packet;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public final class PacketKeepAliveEvent extends PacketEvent
{
    private static final HandlerList handlers;
    private final long id;
    
    public HandlerList getHandlers() {
        return PacketKeepAliveEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PacketKeepAliveEvent.handlers;
    }
    
    public PacketKeepAliveEvent(final Player player, final long id) {
        super(player);
        this.id = id;
    }
    
    public long getId() {
        return this.id;
    }
    
    static {
        handlers = new HandlerList();
    }
}
