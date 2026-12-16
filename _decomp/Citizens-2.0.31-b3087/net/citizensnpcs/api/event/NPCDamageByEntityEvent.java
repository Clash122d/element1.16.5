// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Entity;

public class NPCDamageByEntityEvent extends NPCDamageEvent
{
    private final Entity damager;
    private static final HandlerList handlers;
    
    public NPCDamageByEntityEvent(final NPC npc, final EntityDamageByEntityEvent event) {
        super(npc, (EntityDamageEvent)event);
        this.damager = event.getDamager();
    }
    
    public Entity getDamager() {
        return this.damager;
    }
    
    @Override
    public HandlerList getHandlers() {
        return NPCDamageByEntityEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCDamageByEntityEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
