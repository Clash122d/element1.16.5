// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerEvent;

public class PlayerPlayerSitEvent extends PlayerEvent
{
    private final Player target;
    private static final HandlerList handlers;
    
    public PlayerPlayerSitEvent(@NotNull final Player player, @NotNull final Player target) {
        super(player);
        this.target = target;
    }
    
    @NotNull
    public Player getTarget() {
        return this.target;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerPlayerSitEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PlayerPlayerSitEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
