// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.spectate;

import me.realized.duels.api.spectate.Spectator;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class SpectateStartEvent extends SpectateEvent implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancelled;
    
    public SpectateStartEvent(@NotNull final Player source, @NotNull final Spectator spectator) {
        super(source, spectator);
    }
    
    public static HandlerList getHandlerList() {
        return SpectateStartEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return SpectateStartEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    static {
        handlers = new HandlerList();
    }
}
