// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import ia.m.eJ;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class CustomBlockBreakEvent extends PlayerEvent implements Cancellable
{
    final Block block;
    final eJ internal;
    private static final HandlerList HANDLERS_LIST;
    private boolean isCancelled;
    
    public CustomBlockBreakEvent(final Player player, final Block block, final eJ internal) {
        super(player);
        this.player = player;
        this.block = block;
        this.internal = internal;
        this.isCancelled = false;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean isCancelled) {
        this.isCancelled = isCancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return CustomBlockBreakEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return CustomBlockBreakEvent.HANDLERS_LIST;
    }
    
    public ItemStack getCustomBlockItem() {
        return this.internal.gD();
    }
    
    public String getNamespacedID() {
        return this.internal.getNamespacedID();
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
