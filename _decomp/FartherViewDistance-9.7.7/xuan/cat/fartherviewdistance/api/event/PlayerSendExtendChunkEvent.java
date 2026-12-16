// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.event;

import xuan.cat.fartherviewdistance.api.data.PlayerView;
import org.bukkit.World;
import xuan.cat.fartherviewdistance.api.branch.BranchChunk;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public final class PlayerSendExtendChunkEvent extends ExtendChunkEvent implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancel;
    private final BranchChunk chunk;
    private final World world;
    
    public PlayerSendExtendChunkEvent(final PlayerView view, final BranchChunk chunk, final World world) {
        super(view);
        this.cancel = false;
        this.chunk = chunk;
        this.world = world;
    }
    
    public BranchChunk getChunk() {
        return this.chunk;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancel = cancel;
    }
    
    public HandlerList getHandlers() {
        return PlayerSendExtendChunkEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerSendExtendChunkEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
