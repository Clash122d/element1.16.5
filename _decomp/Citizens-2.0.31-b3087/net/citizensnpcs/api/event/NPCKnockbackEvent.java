// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.util.Vector;
import org.bukkit.event.Cancellable;

public class NPCKnockbackEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private double strength;
    private Vector vector;
    private static final HandlerList handlers;
    
    public NPCKnockbackEvent(final NPC npc, final double impulse, final double dx, final double dz) {
        super(npc);
        this.strength = impulse;
        this.vector = new Vector(dx, 0.0, dz);
    }
    
    public HandlerList getHandlers() {
        return NPCKnockbackEvent.handlers;
    }
    
    public Vector getKnockbackVector() {
        return this.vector;
    }
    
    public double getStrength() {
        return this.strength;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public void setKnockbackVector(final Vector vector) {
        this.vector = vector;
    }
    
    public void setStrength(final double strength) {
        this.strength = strength;
    }
    
    public static HandlerList getHandlerList() {
        return NPCKnockbackEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
