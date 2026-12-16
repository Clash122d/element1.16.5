// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class PrePlayerCrawlEvent extends PlayerEvent implements Cancellable
{
    private boolean cancel;
    private static final HandlerList handlers;
    
    public PrePlayerCrawlEvent(@NotNull final Player player) {
        super(player);
        this.cancel = false;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancel = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PrePlayerCrawlEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PrePlayerCrawlEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
