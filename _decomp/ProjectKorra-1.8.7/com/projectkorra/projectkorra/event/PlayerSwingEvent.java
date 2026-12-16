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

public class PlayerSwingEvent extends Event implements Cancellable
{
    private static final HandlerList HANDLERS;
    private boolean cancelled;
    private Player player;
    
    public PlayerSwingEvent(final Player player) {
        this.player = player;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean b) {
        this.cancelled = b;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerSwingEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerSwingEvent.HANDLERS;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
