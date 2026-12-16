// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import com.projectkorra.projectkorra.ability.util.Collision;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class AbilityCollisionEvent extends Event implements Cancellable
{
    private static final HandlerList HANDLERS;
    private boolean cancelled;
    private Collision collision;
    
    public AbilityCollisionEvent(final Collision collision) {
        this.collision = collision;
        this.cancelled = false;
    }
    
    public static HandlerList getHandlerList() {
        return AbilityCollisionEvent.HANDLERS;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public Collision getCollision() {
        return this.collision;
    }
    
    public void setCollision(final Collision collision) {
        this.collision = collision;
    }
    
    public HandlerList getHandlers() {
        return AbilityCollisionEvent.HANDLERS;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
