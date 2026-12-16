// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.Location;
import org.bukkit.event.Cancellable;

public class NPCTeleportEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private final Location to;
    private static final HandlerList handlers;
    
    public NPCTeleportEvent(final NPC npc, final Location to) {
        super(npc);
        this.to = to;
    }
    
    public Location getFrom() {
        return this.npc.getStoredLocation();
    }
    
    public HandlerList getHandlers() {
        return NPCTeleportEvent.handlers;
    }
    
    public Location getTo() {
        return this.to;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public static HandlerList getHandlerList() {
        return NPCTeleportEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
