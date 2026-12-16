// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.api.events;

import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class PlayerUsesGlobalChatEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private String message;
    private final Player player;
    private boolean canceled;
    
    public PlayerUsesGlobalChatEvent(final Player player, final String message) {
        super(true);
        this.canceled = false;
        this.player = player;
        this.message = message;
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
    
    public HandlerList getHandlers() {
        return PlayerUsesGlobalChatEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerUsesGlobalChatEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.canceled;
    }
    
    public void setCancelled(final boolean b) {
        this.canceled = b;
    }
    
    static {
        handlers = new HandlerList();
    }
}
