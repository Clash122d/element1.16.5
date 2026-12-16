// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.Cancellable;

public class NPCDamageEvent extends NPCEvent implements Cancellable
{
    private final EntityDamageEvent event;
    private static final HandlerList handlers;
    
    public NPCDamageEvent(final NPC npc, final EntityDamageEvent event) {
        super(npc);
        this.event = event;
    }
    
    public EntityDamageEvent.DamageCause getCause() {
        return this.event.getCause();
    }
    
    public double getDamage() {
        return this.event.getDamage();
    }
    
    public EntityDamageEvent getEvent() {
        return this.event;
    }
    
    public HandlerList getHandlers() {
        return NPCDamageEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.event.isCancelled();
    }
    
    public void setCancelled(final boolean cancel) {
        this.event.setCancelled(cancel);
    }
    
    public void setDamage(final double damage) {
        this.event.setDamage(damage);
    }
    
    public void setDamage(final int damage) {
        this.event.setDamage((double)damage);
    }
    
    public static HandlerList getHandlerList() {
        return NPCDamageEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
