// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

public class NPCCommandDispatchEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private final Player player;
    private static final HandlerList handlers;
    
    public NPCCommandDispatchEvent(final NPC npc, final Player player) {
        super(npc);
        this.player = player;
    }
    
    public HandlerList getHandlers() {
        return NPCCommandDispatchEvent.handlers;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public static HandlerList getHandlerList() {
        return NPCCommandDispatchEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
