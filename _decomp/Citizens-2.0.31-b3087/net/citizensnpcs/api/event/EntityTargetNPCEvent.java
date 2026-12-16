// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.Cancellable;

public class EntityTargetNPCEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private final EntityTargetEvent event;
    private static final HandlerList handlers;
    
    public EntityTargetNPCEvent(final EntityTargetEvent event, final NPC npc) {
        super(npc);
        this.event = event;
    }
    
    public Entity getEntity() {
        return this.event.getEntity();
    }
    
    public HandlerList getHandlers() {
        return EntityTargetNPCEvent.handlers;
    }
    
    public EntityTargetEvent.TargetReason getReason() {
        return this.event.getReason();
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public static HandlerList getHandlerList() {
        return EntityTargetNPCEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
