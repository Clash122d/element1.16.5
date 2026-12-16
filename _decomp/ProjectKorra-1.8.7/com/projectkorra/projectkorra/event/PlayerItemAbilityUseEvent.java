// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class PlayerItemAbilityUseEvent extends Event implements Cancellable
{
    private static final HandlerList HANDLERS;
    private boolean cancelled;
    private final Player player;
    private final CoreAbility ability;
    
    public PlayerItemAbilityUseEvent(final Player player, final CoreAbility ability) {
        this.player = player;
        this.ability = ability;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean b) {
        this.cancelled = b;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerItemAbilityUseEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerItemAbilityUseEvent.HANDLERS;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public CoreAbility getAbility() {
        return this.ability;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
