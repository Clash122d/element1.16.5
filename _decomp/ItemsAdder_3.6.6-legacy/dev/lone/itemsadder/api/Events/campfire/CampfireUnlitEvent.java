// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events.campfire;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.block.Campfire;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class CampfireUnlitEvent extends Event implements Cancellable
{
    private static final HandlerList HANDLERS;
    boolean isCancelled;
    final Campfire campfire;
    final Player player;
    
    public CampfireUnlitEvent(@NotNull final Campfire campfire, @NotNull final Player player) {
        this.campfire = campfire;
        this.player = player;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return CampfireUnlitEvent.HANDLERS;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    public Campfire getCampfire() {
        return this.campfire;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
