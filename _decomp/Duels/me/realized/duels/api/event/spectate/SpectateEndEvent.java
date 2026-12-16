// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.spectate;

import me.realized.duels.api.spectate.Spectator;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class SpectateEndEvent extends SpectateEvent
{
    private static final HandlerList handlers;
    
    public SpectateEndEvent(@NotNull final Player source, @NotNull final Spectator spectator) {
        super(source, spectator);
    }
    
    public static HandlerList getHandlerList() {
        return SpectateEndEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return SpectateEndEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
