// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.api.event;

import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class VulcanDiscordWebhookPunishEvent extends Event implements Cancellable
{
    private boolean cancelled;
    private final Player player;
    private final long timestamp;
    private static final HandlerList handlers;
    
    public VulcanDiscordWebhookPunishEvent(final Player player) {
        super(true);
        this.timestamp = System.currentTimeMillis();
        this.player = player;
    }
    
    public HandlerList getHandlers() {
        return VulcanDiscordWebhookPunishEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return VulcanDiscordWebhookPunishEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public long getTimestamp() {
        return this.timestamp;
    }
    
    static {
        handlers = new HandlerList();
    }
}
