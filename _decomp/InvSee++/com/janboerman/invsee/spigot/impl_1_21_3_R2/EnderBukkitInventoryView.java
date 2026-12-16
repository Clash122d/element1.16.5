// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_3_R2;

import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;
import org.bukkit.inventory.Inventory;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import javax.annotation.Nullable;
import com.janboerman.invsee.spigot.api.logging.DifferenceTracker;
import com.janboerman.invsee.spigot.api.logging.Difference;
import org.bukkit.craftbukkit.v1_21_R2.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryView;
import org.bukkit.craftbukkit.v1_21_R2.inventory.CraftInventoryView;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.PlayerInventory;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;

class EnderBukkitInventoryView extends BukkitInventoryView<EnderChestSlot> implements EnderSpectatorInventoryView
{
    final EnderNmsContainer nms;
    
    EnderBukkitInventoryView(final EnderNmsContainer nms) {
        super(nms.creationOptions);
        this.nms = nms;
    }
    
    @Override
    public EnderSpectatorInventory getTopInventory() {
        return ((AbstractNmsInventory<Slot, EnderSpectatorInventory, NMS>)this.nms.top).bukkit();
    }
    
    public PlayerInventory getBottomInventory() {
        return this.nms.player.getBukkitEntity().getInventory();
    }
    
    public HumanEntity getPlayer() {
        return (HumanEntity)this.nms.player.getBukkitEntity();
    }
    
    @Override
    public InventoryType getType() {
        return InventoryType.CHEST;
    }
    
    @Override
    public String getTitle() {
        return this.nms.title();
    }
    
    public String getOriginalTitle() {
        return this.nms.originalTitle;
    }
    
    public void setTitle(final String title) {
        CraftInventoryView.sendInventoryTitleChange((InventoryView)this, title);
        this.nms.title = title;
    }
    
    public void setItem(final int slot, final ItemStack item) {
        final net.minecraft.world.item.ItemStack stack = CraftItemStack.asNMSCopy(item);
        if (slot >= 0) {
            this.nms.b(slot).f(stack);
        }
        else {
            this.nms.player.a(stack, false);
        }
    }
    
    public ItemStack getItem(final int slot) {
        if (slot < 0) {
            return null;
        }
        net.minecraft.world.item.ItemStack nmsStack;
        if (slot < this.nms.top.b()) {
            nmsStack = this.nms.top.getContents().get(slot);
        }
        else {
            nmsStack = this.nms.b(slot).g();
        }
        return (ItemStack)CraftItemStack.asCraftMirror(nmsStack);
    }
    
    @Nullable
    @Override
    public Difference getTrackedDifference() {
        final DifferenceTracker tracker = this.nms.tracker;
        return (tracker == null) ? null : tracker.getDifference();
    }
}
