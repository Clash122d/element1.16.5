// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items.activeItem;

import org.jetbrains.annotations.Nullable;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.Cancellable;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public class ItemActionEvent
{
    Player player;
    ItemStack itemStack;
    Cancellable cancellable;
    ItemAction action;
    EquipmentSlot hand;
    
    public ItemActionEvent(final Player player, final ItemStack itemStack, final ItemAction action, final Cancellable cancellable, final EquipmentSlot hand) {
        this.hand = null;
        this.player = player;
        this.itemStack = itemStack;
        this.cancellable = cancellable;
        this.action = action;
        this.hand = hand;
    }
    
    public ItemActionEvent(final Player player, final ItemStack itemStack, final ItemAction action, final Cancellable cancellable) {
        this.hand = null;
        this.player = player;
        this.itemStack = itemStack;
        this.cancellable = cancellable;
        this.action = action;
    }
    
    @Nullable
    public EquipmentSlot getHand() {
        return this.hand;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public Cancellable getCancellable() {
        return this.cancellable;
    }
    
    public ItemAction getAction() {
        return this.action;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancellable.setCancelled(cancelled);
    }
}
