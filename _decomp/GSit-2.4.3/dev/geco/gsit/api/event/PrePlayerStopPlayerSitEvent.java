// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.GStopReason;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class PrePlayerStopPlayerSitEvent extends PlayerEvent implements Cancellable
{
    private final GStopReason reason;
    private boolean cancel;
    private static final HandlerList handlers;
    
    public PrePlayerStopPlayerSitEvent(@NotNull final Player player, @NotNull final GStopReason reason) {
        super(player);
        this.cancel = false;
        this.reason = reason;
    }
    
    @NotNull
    public GStopReason getReason() {
        return this.reason;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancel = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PrePlayerStopPlayerSitEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PrePlayerStopPlayerSitEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
