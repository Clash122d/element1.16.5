// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.branch.packet;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public final class PacketUnloadChunkEvent extends PacketEvent
{
    private static final HandlerList handlers;
    private final int chunkX;
    private final int chunkZ;
    
    public HandlerList getHandlers() {
        return PacketUnloadChunkEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PacketUnloadChunkEvent.handlers;
    }
    
    public PacketUnloadChunkEvent(final Player player, final int chunkX, final int chunkZ) {
        super(player);
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
    }
    
    public int getChunkX() {
        return this.chunkX;
    }
    
    public int getChunkZ() {
        return this.chunkZ;
    }
    
    static {
        handlers = new HandlerList();
    }
}
