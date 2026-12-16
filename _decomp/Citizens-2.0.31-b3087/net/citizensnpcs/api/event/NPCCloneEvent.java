// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.npc.NPC;

public class NPCCloneEvent extends NPCEvent
{
    private final NPC clone;
    private static final HandlerList handlers;
    
    public NPCCloneEvent(final NPC npc, final NPC clone) {
        super(npc);
        this.clone = clone;
    }
    
    public NPC getClone() {
        return this.clone;
    }
    
    public HandlerList getHandlers() {
        return NPCCloneEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCCloneEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
