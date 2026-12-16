// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.events;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class PlayerFreezeAddEvent extends Event
{
    private static HandlerList handlers;
    private Player staff;
    private Player frozen;
    
    public PlayerFreezeAddEvent(final Player staff, final Player frozen) {
        this.staff = staff;
        this.frozen = frozen;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerFreezeAddEvent.handlers;
    }
    
    public Player getStaff() {
        return this.staff;
    }
    
    public Player getFrozen() {
        return this.frozen;
    }
    
    public HandlerList getHandlers() {
        return PlayerFreezeAddEvent.handlers;
    }
    
    static {
        PlayerFreezeAddEvent.handlers = new HandlerList();
    }
}
