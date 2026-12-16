// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCRemoveEvent extends NPCEvent
{
    private static final HandlerList handlers;
    
    public NPCRemoveEvent(final NPC npc) {
        super(npc);
    }
    
    public HandlerList getHandlers() {
        return NPCRemoveEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCRemoveEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
