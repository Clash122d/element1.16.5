// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class EntityBendingDeathEvent extends Event
{
    public static final HandlerList handlers;
    private final Player attacker;
    private final Entity entity;
    private final Ability ability;
    private final double damage;
    
    public EntityBendingDeathEvent(final Player attacker, final Entity entity, final double damage, final Ability ability) {
        this.attacker = attacker;
        this.entity = entity;
        this.ability = ability;
        this.damage = damage;
    }
    
    public static HandlerList getHandlerList() {
        return EntityBendingDeathEvent.handlers;
    }
    
    public Entity getEntity() {
        return this.entity;
    }
    
    public Player getAttacker() {
        return this.attacker;
    }
    
    public Ability getAbility() {
        return this.ability;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public HandlerList getHandlers() {
        return EntityBendingDeathEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
