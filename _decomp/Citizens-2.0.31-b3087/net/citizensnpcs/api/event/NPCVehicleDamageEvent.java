// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.event.vehicle.VehicleDamageEvent;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;

public class NPCVehicleDamageEvent extends NPCEvent implements Cancellable
{
    private final Entity damager;
    private final VehicleDamageEvent event;
    private static final HandlerList handlers;
    
    public NPCVehicleDamageEvent(final NPC npc, final VehicleDamageEvent event) {
        super(npc);
        this.event = event;
        this.damager = event.getAttacker();
    }
    
    public Entity getDamager() {
        return this.damager;
    }
    
    public VehicleDamageEvent getEvent() {
        return this.event;
    }
    
    public HandlerList getHandlers() {
        return NPCVehicleDamageEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.event.isCancelled();
    }
    
    public void setCancelled(final boolean cancelled) {
        this.event.setCancelled(cancelled);
    }
    
    public static HandlerList getHandlerList() {
        return NPCVehicleDamageEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
