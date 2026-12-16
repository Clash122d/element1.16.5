// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class SecondHotbarSwapEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private final ItemStack[] secondHotbar;
    private boolean cancelled;
    
    public static HandlerList getHandlerList() {
        return SecondHotbarSwapEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return SecondHotbarSwapEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public ItemStack[] getSecondHotbar() {
        return this.secondHotbar;
    }
    
    @Generated
    public SecondHotbarSwapEvent(final Player player, final ItemStack[] secondHotbar) {
        this.cancelled = false;
        this.player = player;
        this.secondHotbar = secondHotbar;
    }
    
    static {
        handlers = new HandlerList();
    }
}
