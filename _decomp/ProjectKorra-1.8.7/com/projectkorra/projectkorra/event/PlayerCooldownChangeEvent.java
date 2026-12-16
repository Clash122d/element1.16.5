// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public final class PlayerCooldownChangeEvent extends Event implements Cancellable
{
    private static final HandlerList HANDLERS;
    private final Player player;
    private final String ability;
    private final Result result;
    private boolean cancelled;
    private long cooldown;
    
    public PlayerCooldownChangeEvent(final Player player, final String abilityName, final long cooldown, final Result result) {
        this.cancelled = false;
        this.player = player;
        this.ability = abilityName;
        this.cooldown = cooldown;
        this.result = result;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerCooldownChangeEvent.HANDLERS;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public HandlerList getHandlers() {
        return PlayerCooldownChangeEvent.HANDLERS;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public String getAbility() {
        return this.ability;
    }
    
    @Generated
    public Result getResult() {
        return this.result;
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public enum Result
    {
        REMOVED, 
        ADDED;
    }
}
