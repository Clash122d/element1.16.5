// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class PrePlayerPlayerSitEvent extends PlayerEvent implements Cancellable
{
    private final Player target;
    private boolean cancel;
    private static final HandlerList handlers;
    
    public PrePlayerPlayerSitEvent(@NotNull final Player player, @NotNull final Player target) {
        super(player);
        this.cancel = false;
        this.target = target;
    }
    
    @NotNull
    public Player getTarget() {
        return this.target;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancel = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PrePlayerPlayerSitEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PrePlayerPlayerSitEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
