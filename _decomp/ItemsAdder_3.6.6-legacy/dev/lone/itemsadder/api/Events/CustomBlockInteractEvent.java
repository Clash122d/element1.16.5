// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;
import ia.m.eJ;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;

public class CustomBlockInteractEvent extends PlayerEvent implements Cancellable
{
    public final eJ internal;
    protected final ItemStack item;
    protected final Action action;
    protected final Block blockClicked;
    protected final BlockFace blockFace;
    private final EquipmentSlot hand;
    private static final HandlerList HANDLERS_LIST;
    private boolean isCancelled;
    
    public CustomBlockInteractEvent(final Player player, final Action action, final ItemStack item, final Block blockClicked, final BlockFace blockFace, final EquipmentSlot hand, final eJ internal) {
        super(player);
        this.internal = internal;
        this.player = player;
        this.action = action;
        this.item = item;
        this.blockClicked = blockClicked;
        this.blockFace = blockFace;
        this.hand = hand;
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
        return CustomBlockInteractEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return CustomBlockInteractEvent.HANDLERS_LIST;
    }
    
    public ItemStack getCustomBlockItem() {
        return this.internal.gD();
    }
    
    public String getNamespacedID() {
        return this.internal.getNamespacedID();
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public Action getAction() {
        return this.action;
    }
    
    public Block getBlockClicked() {
        return this.blockClicked;
    }
    
    public BlockFace getBlockFace() {
        return this.blockFace;
    }
    
    public EquipmentSlot getHand() {
        return this.hand;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
