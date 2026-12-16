// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.event;

import lombok.Generated;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class CombatCancelFlightEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private boolean cancelled;
    
    public HandlerList getHandlers() {
        return CombatCancelFlightEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return CombatCancelFlightEvent.handlers;
    }
    
    @Generated
    public CombatCancelFlightEvent(final Player player) {
        this.cancelled = false;
        this.player = player;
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
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
