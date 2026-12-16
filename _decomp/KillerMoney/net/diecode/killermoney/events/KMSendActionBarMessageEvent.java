// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMSendActionBarMessageEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private String message;
    private int duration;
    private boolean cancelled;
    
    public KMSendActionBarMessageEvent(final Player player, final String message, final int duration) {
        this.player = player;
        this.message = message;
        this.duration = duration;
    }
    
    public HandlerList getHandlers() {
        return KMSendActionBarMessageEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMSendActionBarMessageEvent.handlers;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public void setMessage(final String message) {
        this.message = message;
    }
    
    public int getDuration() {
        return this.duration;
    }
    
    public void setDuration(final int duration) {
        this.duration = duration;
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
