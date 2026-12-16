// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.events;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class KMSendMessageEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private String message;
    private boolean cancelled;
    
    public KMSendMessageEvent(final Player player, final String message) {
        this.player = player;
        this.message = message;
    }
    
    public HandlerList getHandlers() {
        return KMSendMessageEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return KMSendMessageEvent.handlers;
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
