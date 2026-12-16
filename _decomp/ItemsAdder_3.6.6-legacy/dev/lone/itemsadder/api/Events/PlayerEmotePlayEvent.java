// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class PlayerEmotePlayEvent extends PlayerEvent implements Cancellable
{
    private static final HandlerList HANDLERS_LIST;
    boolean cancelled;
    private final String emoteName;
    
    public PlayerEmotePlayEvent(@NotNull final Player player, @NotNull final String emoteName) {
        super(player);
        this.emoteName = emoteName;
    }
    
    public String getEmoteName() {
        return this.emoteName;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PlayerEmotePlayEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PlayerEmotePlayEvent.HANDLERS_LIST;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
