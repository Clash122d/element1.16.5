// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.api.events;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MessageBlockedByAdManagerEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean canceled;
    private final Player player;
    private String message;
    private String pluginMessage;
    
    public MessageBlockedByAdManagerEvent(final Player player, final String message, final String pluginMessage) {
        super(true);
        this.canceled = false;
        this.player = player;
        this.message = message;
        this.pluginMessage = pluginMessage;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public String getPluginMessage() {
        return this.pluginMessage;
    }
    
    public void setPluginMessage(final String pluginMessage) {
        this.pluginMessage = pluginMessage;
    }
    
    public void setMessage(final String message) {
        this.message = message;
    }
    
    public boolean isCancelled() {
        return this.canceled;
    }
    
    public void setCancelled(final boolean b) {
        this.canceled = b;
    }
    
    public HandlerList getHandlers() {
        return MessageBlockedByAdManagerEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MessageBlockedByAdManagerEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
