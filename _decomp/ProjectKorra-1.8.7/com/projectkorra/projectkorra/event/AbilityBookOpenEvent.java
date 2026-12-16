// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class AbilityBookOpenEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private boolean cancelled;
    
    public static HandlerList getHandlerList() {
        return AbilityBookOpenEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return AbilityBookOpenEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Generated
    public AbilityBookOpenEvent(final Player player) {
        this.player = player;
    }
    
    @Generated
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
