// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityCombustEvent;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityCombustByEntityEvent;

public class NPCCombustByEntityEvent extends NPCCombustEvent
{
    private final EntityCombustByEntityEvent event;
    private static final HandlerList handlers;
    
    public NPCCombustByEntityEvent(final EntityCombustByEntityEvent event, final NPC npc) {
        super((EntityCombustEvent)event, npc);
        this.event = event;
    }
    
    public Entity getCombuster() {
        return this.event.getCombuster();
    }
    
    @Override
    public HandlerList getHandlers() {
        return NPCCombustByEntityEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCCombustByEntityEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
