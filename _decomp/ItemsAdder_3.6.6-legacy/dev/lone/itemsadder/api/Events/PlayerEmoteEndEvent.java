// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;

public class PlayerEmoteEndEvent extends PlayerEvent
{
    private static final HandlerList HANDLERS_LIST;
    private final String emoteName;
    private final PlayerEmoteEndEvent$Cause cause;
    
    public PlayerEmoteEndEvent(@NotNull final Player player, final String emoteName, final PlayerEmoteEndEvent$Cause cause) {
        super(player);
        this.emoteName = emoteName;
        this.cause = cause;
    }
    
    public String getEmoteName() {
        return this.emoteName;
    }
    
    public PlayerEmoteEndEvent$Cause getCause() {
        return this.cause;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerEmoteEndEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PlayerEmoteEndEvent.HANDLERS_LIST;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
