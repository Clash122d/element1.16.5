// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.GStopReason;
import org.bukkit.event.player.PlayerEvent;

public class PlayerStopPlayerSitEvent extends PlayerEvent
{
    private final GStopReason reason;
    private static final HandlerList handlers;
    
    public PlayerStopPlayerSitEvent(@NotNull final Player player, @NotNull final GStopReason reason) {
        super(player);
        this.reason = reason;
    }
    
    @NotNull
    public GStopReason getReason() {
        return this.reason;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerStopPlayerSitEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PlayerStopPlayerSitEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
