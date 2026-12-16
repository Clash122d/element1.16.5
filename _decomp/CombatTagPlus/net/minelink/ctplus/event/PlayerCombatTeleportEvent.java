// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.event;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public final class PlayerCombatTeleportEvent extends PlayerEvent implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    
    public PlayerCombatTeleportEvent(final Player who) {
        super(who);
        this.cancelled = false;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerCombatTeleportEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return PlayerCombatTeleportEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
