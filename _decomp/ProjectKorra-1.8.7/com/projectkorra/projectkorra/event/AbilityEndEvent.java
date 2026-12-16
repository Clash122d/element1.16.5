// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class AbilityEndEvent extends Event
{
    private static final HandlerList HANDLERS;
    Ability ability;
    
    public AbilityEndEvent(final Ability ability) {
        this.ability = ability;
    }
    
    public static HandlerList getHandlerList() {
        return AbilityEndEvent.HANDLERS;
    }
    
    public Ability getAbility() {
        return this.ability;
    }
    
    public HandlerList getHandlers() {
        return AbilityEndEvent.HANDLERS;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
