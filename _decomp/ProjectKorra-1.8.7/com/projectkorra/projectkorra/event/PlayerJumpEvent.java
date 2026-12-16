// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class PlayerJumpEvent extends Event
{
    private static final HandlerList HANDLERS;
    private final Player player;
    private final double height;
    
    public PlayerJumpEvent(final Player player, final double height) {
        this.player = player;
        this.height = height;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerJumpEvent.HANDLERS;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public double getHeight() {
        return this.height;
    }
    
    public HandlerList getHandlers() {
        return PlayerJumpEvent.HANDLERS;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
