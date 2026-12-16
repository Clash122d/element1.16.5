// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.protection.events;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class DisallowedPVPEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    private final Player attacker;
    private final Player defender;
    private final Event event;
    
    public DisallowedPVPEvent(final Player attacker, final Player defender, final Event event) {
        this.cancelled = false;
        this.attacker = attacker;
        this.defender = defender;
        this.event = event;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public Player getAttacker() {
        return this.attacker;
    }
    
    public Player getDefender() {
        return this.defender;
    }
    
    public Event getCause() {
        return this.event;
    }
    
    public HandlerList getHandlers() {
        return DisallowedPVPEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return DisallowedPVPEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
