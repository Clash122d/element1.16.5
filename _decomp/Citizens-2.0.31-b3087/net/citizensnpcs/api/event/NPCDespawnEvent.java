// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class NPCDespawnEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private final DespawnReason reason;
    private static final HandlerList handlers;
    
    public NPCDespawnEvent(final NPC npc, final DespawnReason reason) {
        super(npc);
        this.reason = reason;
    }
    
    public HandlerList getHandlers() {
        return NPCDespawnEvent.handlers;
    }
    
    public DespawnReason getReason() {
        return this.reason;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public static HandlerList getHandlerList() {
        return NPCDespawnEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
