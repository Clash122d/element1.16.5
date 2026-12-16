// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMCExpDropEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Location location;
    private final int value;
    private final Player killer;
    private boolean cancelled;
    
    public KMCExpDropEvent(final Location location, final int value, final Player killer) {
        this.location = location;
        this.value = value;
        this.killer = killer;
    }
    
    public HandlerList getHandlers() {
        return KMCExpDropEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMCExpDropEvent.handlers;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public int getValue() {
        return this.value;
    }
    
    public Player getKiller() {
        return this.killer;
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
