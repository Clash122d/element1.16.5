// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Entity;

public class NPCDamageEntityEvent extends NPCDamageEvent
{
    private final Entity damaged;
    private static final HandlerList handlers;
    
    public NPCDamageEntityEvent(final NPC npc, final EntityDamageByEntityEvent event) {
        super(npc, (EntityDamageEvent)event);
        this.damaged = event.getEntity();
    }
    
    public Entity getDamaged() {
        return this.damaged;
    }
    
    @Override
    public HandlerList getHandlers() {
        return NPCDamageEntityEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCDamageEntityEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
