// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.Location;
import net.citizensnpcs.api.event.NPCEvent;

public class NPCNeedsRespawnEvent extends NPCEvent
{
    private final Location spawn;
    private static final HandlerList handlers;
    
    public NPCNeedsRespawnEvent(final NPC npc, final Location at) {
        super(npc);
        this.spawn = at;
    }
    
    public HandlerList getHandlers() {
        return NPCNeedsRespawnEvent.handlers;
    }
    
    public Location getSpawnLocation() {
        return this.spawn.clone();
    }
    
    public static HandlerList getHandlerList() {
        return NPCNeedsRespawnEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
