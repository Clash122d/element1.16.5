// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import com.projectkorra.projectkorra.CanBendResultType;
import com.projectkorra.projectkorra.CanBendResult;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class AbilityCanBendCheckEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Ability ability;
    private final Player player;
    private CanBendResult result;
    
    public AbilityCanBendCheckEvent(final Ability ability, final Player player) {
        this.result = CanBendResultType.ALLOWED;
        this.ability = ability;
        this.player = player;
    }
    
    public HandlerList getHandlers() {
        return AbilityCanBendCheckEvent.handlers;
    }
    
    @Deprecated
    public void setCancelled(final boolean cancelled) {
        if (cancelled) {
            this.result = CanBendResultType.OTHER;
        }
        else {
            this.result = CanBendResultType.ALLOWED;
        }
    }
    
    @Deprecated
    public boolean isCancelled() {
        return !this.result.isAllowed();
    }
    
    public static HandlerList getHandlerList() {
        return AbilityCanBendCheckEvent.handlers;
    }
    
    @Generated
    public Ability getAbility() {
        return this.ability;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public CanBendResult getResult() {
        return this.result;
    }
    
    @Generated
    public void setResult(final CanBendResult result) {
        this.result = result;
    }
    
    static {
        handlers = new HandlerList();
    }
}
