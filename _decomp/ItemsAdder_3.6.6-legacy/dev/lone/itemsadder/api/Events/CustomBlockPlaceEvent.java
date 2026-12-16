// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.NotNull;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.BlockState;
import ia.m.eJ;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class CustomBlockPlaceEvent extends PlayerEvent implements Cancellable
{
    final Block block;
    final eJ internal;
    protected final boolean canBuild;
    protected final Block placedAgainst;
    protected final BlockState replacedBlockState;
    protected final ItemStack itemInHand;
    private static final HandlerList HANDLERS_LIST;
    private boolean isCancelled;
    
    public CustomBlockPlaceEvent(final Player player, final Block block, final eJ internal, final boolean canBuild, final Block placedAgainst, final BlockState replacedBlockState, final ItemStack itemInHand) {
        super(player);
        this.block = block;
        this.internal = internal;
        this.canBuild = canBuild;
        this.placedAgainst = placedAgainst;
        this.replacedBlockState = replacedBlockState;
        this.itemInHand = itemInHand;
    }
    
    public CustomBlockPlaceEvent(final BlockPlaceEvent blockPlaceEvent, final eJ internal) {
        super(blockPlaceEvent.getPlayer());
        this.internal = internal;
        this.canBuild = blockPlaceEvent.canBuild();
        this.placedAgainst = blockPlaceEvent.getBlockAgainst();
        this.replacedBlockState = blockPlaceEvent.getBlockReplacedState();
        this.itemInHand = blockPlaceEvent.getItemInHand();
        this.block = blockPlaceEvent.getBlock();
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
        return CustomBlockPlaceEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return CustomBlockPlaceEvent.HANDLERS_LIST;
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
    
    public boolean isCanBuild() {
        return this.canBuild;
    }
    
    public Block getPlacedAgainst() {
        return this.placedAgainst;
    }
    
    public BlockState getReplacedBlockState() {
        return this.replacedBlockState;
    }
    
    public ItemStack getItemInHand() {
        return this.itemInHand;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
