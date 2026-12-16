// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class AbilityStartEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final BendingPlayer bendingPlayer;
    private final Ability ability;
    private final boolean isPassive;
    private boolean cancelled;
    
    public AbilityStartEvent(final BendingPlayer bendingPlayer, final Ability ability) {
        this.cancelled = false;
        this.bendingPlayer = bendingPlayer;
        this.ability = ability;
        this.isPassive = (ability instanceof PassiveAbility);
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return AbilityStartEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return AbilityStartEvent.handlers;
    }
    
    @Generated
    public BendingPlayer getBendingPlayer() {
        return this.bendingPlayer;
    }
    
    @Generated
    public Ability getAbility() {
        return this.ability;
    }
    
    @Generated
    public boolean isPassive() {
        return this.isPassive;
    }
    
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Generated
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
