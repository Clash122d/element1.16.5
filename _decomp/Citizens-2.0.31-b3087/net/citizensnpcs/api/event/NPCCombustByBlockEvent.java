// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.block.Block;
import org.bukkit.event.entity.EntityCombustEvent;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityCombustByBlockEvent;

public class NPCCombustByBlockEvent extends NPCCombustEvent
{
    private final EntityCombustByBlockEvent event;
    private static final HandlerList handlers;
    
    public NPCCombustByBlockEvent(final EntityCombustByBlockEvent event, final NPC npc) {
        super((EntityCombustEvent)event, npc);
        this.event = event;
    }
    
    public Block getCombuster() {
        return this.event.getCombuster();
    }
    
    @Override
    public HandlerList getHandlers() {
        return NPCCombustByBlockEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCCombustByBlockEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
