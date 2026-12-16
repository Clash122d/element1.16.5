// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

public class NPCSeenByPlayerEvent extends NPCEvent implements Cancellable
{
    private boolean cancel;
    private final Player player;
    private static final HandlerList handlers;
    
    public NPCSeenByPlayerEvent(final NPC npc, final Player player) {
        super(npc);
        this.player = player;
    }
    
    public HandlerList getHandlers() {
        return NPCSeenByPlayerEvent.handlers;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancel = cancel;
    }
    
    public static HandlerList getHandlerList() {
        return NPCSeenByPlayerEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
