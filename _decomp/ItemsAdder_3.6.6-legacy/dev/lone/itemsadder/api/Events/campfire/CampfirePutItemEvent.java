// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events.campfire;

import org.jetbrains.annotations.NotNull;
import org.bukkit.block.Campfire;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class CampfirePutItemEvent extends Event implements Cancellable
{
    private static final HandlerList HANDLERS;
    boolean isCancelled;
    final Player player;
    ItemStack item;
    Campfire campfire;
    
    public CampfirePutItemEvent(@NotNull final Campfire campfire, @NotNull final ItemStack item, @NotNull final Player player) {
        this.campfire = campfire;
        this.item = item;
        this.player = player;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return CampfirePutItemEvent.HANDLERS;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    public static HandlerList getHandlerList() {
        return CampfirePutItemEvent.HANDLERS;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public void setItem(final ItemStack item) {
        this.item = item;
    }
    
    public Campfire getCampfire() {
        return this.campfire;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
