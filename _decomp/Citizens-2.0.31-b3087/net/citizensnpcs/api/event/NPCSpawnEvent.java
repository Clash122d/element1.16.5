// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.Location;
import org.bukkit.event.Cancellable;

public class NPCSpawnEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private final Location location;
    private final SpawnReason reason;
    private static final HandlerList handlers;
    
    public NPCSpawnEvent(final NPC npc, final Location location, final SpawnReason reason) {
        super(npc);
        this.cancelled = false;
        this.location = location;
        this.reason = reason;
    }
    
    public HandlerList getHandlers() {
        return NPCSpawnEvent.handlers;
    }
    
    public Location getLocation() {
        return this.location.clone();
    }
    
    public SpawnReason getReason() {
        return this.reason;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public static HandlerList getHandlerList() {
        return NPCSpawnEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
