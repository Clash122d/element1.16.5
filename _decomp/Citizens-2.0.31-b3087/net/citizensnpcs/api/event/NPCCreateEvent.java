// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCCreateEvent extends NPCEvent
{
    private static final HandlerList handlers;
    
    public NPCCreateEvent(final NPC npc) {
        super(npc);
    }
    
    public HandlerList getHandlers() {
        return NPCCreateEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCCreateEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
