// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.block.Block;

public class NPCDamageByBlockEvent extends NPCDamageEvent
{
    private final Block damager;
    private static final HandlerList handlers;
    
    public NPCDamageByBlockEvent(final NPC npc, final EntityDamageByBlockEvent event) {
        super(npc, (EntityDamageEvent)event);
        this.damager = event.getDamager();
    }
    
    public Block getDamager() {
        return this.damager;
    }
    
    @Override
    public HandlerList getHandlers() {
        return NPCDamageByBlockEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCDamageByBlockEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
