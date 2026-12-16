// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class AbilityProgressEvent extends Event
{
    private static final HandlerList handlers;
    Ability ability;
    
    public AbilityProgressEvent(final Ability ability) {
        this.ability = ability;
    }
    
    public static HandlerList getHandlerList() {
        return AbilityProgressEvent.handlers;
    }
    
    public Ability getAbility() {
        return this.ability;
    }
    
    public HandlerList getHandlers() {
        return AbilityProgressEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
