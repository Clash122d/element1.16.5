// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.events;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class PlayerFreezeQuitEvent extends Event
{
    private static HandlerList handlers;
    private Player frozen;
    
    public PlayerFreezeQuitEvent(final Player frozen) {
        this.frozen = frozen;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerFreezeQuitEvent.handlers;
    }
    
    public Player getFrozen() {
        return this.frozen;
    }
    
    public HandlerList getHandlers() {
        return PlayerFreezeQuitEvent.handlers;
    }
    
    static {
        PlayerFreezeQuitEvent.handlers = new HandlerList();
    }
}
