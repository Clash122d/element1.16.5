// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.api.event;

import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class VulcanPunishmentLogCreateEvent extends Event implements Cancellable
{
    private boolean cancelled;
    private final Player player;
    private static final HandlerList handlers;
    
    public VulcanPunishmentLogCreateEvent(final Player player) {
        super(true);
        this.player = player;
    }
    
    public HandlerList getHandlers() {
        return VulcanPunishmentLogCreateEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return VulcanPunishmentLogCreateEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
