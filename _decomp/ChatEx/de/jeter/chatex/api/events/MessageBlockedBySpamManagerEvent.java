// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.api.events;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MessageBlockedBySpamManagerEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private final long remainingTime;
    private String message;
    private String pluginMessage;
    private boolean canceled;
    
    public MessageBlockedBySpamManagerEvent(final Player player, final String message, final String pluginMessage, final long remaining) {
        super(true);
        this.canceled = false;
        this.player = player;
        this.message = message;
        this.pluginMessage = pluginMessage;
        this.remainingTime = remaining;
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
    
    public String getPluginMessage() {
        return this.pluginMessage;
    }
    
    public void setPluginMessage(final String pluginMessage) {
        this.pluginMessage = pluginMessage;
    }
    
    public long getRemainingTime() {
        return this.remainingTime;
    }
    
    public boolean isCancelled() {
        return this.canceled;
    }
    
    public void setCancelled(final boolean b) {
        this.canceled = b;
    }
    
    public HandlerList getHandlers() {
        return MessageBlockedBySpamManagerEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MessageBlockedBySpamManagerEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
