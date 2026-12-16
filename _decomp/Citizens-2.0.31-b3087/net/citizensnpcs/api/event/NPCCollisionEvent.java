// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Entity;

public class NPCCollisionEvent extends NPCEvent
{
    private final Entity entity;
    private static final HandlerList handlers;
    
    public NPCCollisionEvent(final NPC npc, final Entity entity) {
        super(npc);
        this.entity = entity;
    }
    
    public Entity getCollidedWith() {
        return this.entity;
    }
    
    public HandlerList getHandlers() {
        return NPCCollisionEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return NPCCollisionEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
