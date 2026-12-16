// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import ia.m.bA;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class FurniturePlaceEvent extends PlayerEvent implements Cancellable
{
    private static final HandlerList HANDLERS_LIST;
    final bA internal;
    private boolean isCancelled;
    
    public FurniturePlaceEvent(final Player player, final bA internal) {
        super(player);
        this.internal = internal;
        this.isCancelled = false;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    @Nullable
    public String getNamespacedID() {
        return this.internal.nY.uz;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return FurniturePlaceEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return FurniturePlaceEvent.HANDLERS_LIST;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
