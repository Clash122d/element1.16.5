// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class AbilityDamageEntityEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Entity entity;
    private final Ability ability;
    private double damage;
    private double ignoreArmorPercent;
    private boolean cancelled;
    
    public AbilityDamageEntityEvent(final Entity entity, final Ability ability, final double damage, final double ignoreArmorPercent) {
        this.cancelled = false;
        this.entity = entity;
        this.ability = ability;
        this.damage = damage;
        this.ignoreArmorPercent = ignoreArmorPercent;
    }
    
    public static HandlerList getHandlerList() {
        return AbilityDamageEntityEvent.handlers;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public Entity getEntity() {
        return this.entity;
    }
    
    public Ability getAbility() {
        return this.ability;
    }
    
    public double getIgnoreArmorPercent() {
        return this.ignoreArmorPercent;
    }
    
    public void setIgnoreArmorPercent(final double ignoreArmorPercent) {
        this.ignoreArmorPercent = ignoreArmorPercent;
    }
    
    public Player getSource() {
        return this.ability.getPlayer();
    }
    
    public HandlerList getHandlers() {
        return AbilityDamageEntityEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @Generated
    public String toString() {
        return "AbilityDamageEntityEvent(entity=" + String.valueOf(this.getEntity()) + ", ability=" + String.valueOf(this.getAbility()) + ", damage=" + this.getDamage() + ", ignoreArmorPercent=" + this.getIgnoreArmorPercent() + ", cancelled=" + this.isCancelled();
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbilityDamageEntityEvent)) {
            return false;
        }
        final AbilityDamageEntityEvent other = (AbilityDamageEntityEvent)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (Double.compare(this.getDamage(), other.getDamage()) != 0) {
            return false;
        }
        if (Double.compare(this.getIgnoreArmorPercent(), other.getIgnoreArmorPercent()) != 0) {
            return false;
        }
        if (this.isCancelled() != other.isCancelled()) {
            return false;
        }
        final Object this$entity = this.getEntity();
        final Object other$entity = other.getEntity();
        Label_0110: {
            if (this$entity == null) {
                if (other$entity == null) {
                    break Label_0110;
                }
            }
            else if (this$entity.equals(other$entity)) {
                break Label_0110;
            }
            return false;
        }
        final Object this$ability = this.getAbility();
        final Object other$ability = other.getAbility();
        if (this$ability == null) {
            if (other$ability == null) {
                return true;
            }
        }
        else if (this$ability.equals(other$ability)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AbilityDamageEntityEvent;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $damage = Double.doubleToLongBits(this.getDamage());
        result = result * 59 + (int)($damage >>> 32 ^ $damage);
        final long $ignoreArmorPercent = Double.doubleToLongBits(this.getIgnoreArmorPercent());
        result = result * 59 + (int)($ignoreArmorPercent >>> 32 ^ $ignoreArmorPercent);
        result = result * 59 + (this.isCancelled() ? 79 : 97);
        final Object $entity = this.getEntity();
        result = result * 59 + (($entity == null) ? 43 : $entity.hashCode());
        final Object $ability = this.getAbility();
        result = result * 59 + (($ability == null) ? 43 : $ability.hashCode());
        return result;
    }
    
    static {
        handlers = new HandlerList();
    }
}
