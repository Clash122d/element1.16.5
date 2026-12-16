// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_20_4_R3;

import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;
import org.bukkit.inventory.Inventory;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import javax.annotation.Nullable;
import com.janboerman.invsee.spigot.api.logging.DifferenceTracker;
import com.janboerman.invsee.spigot.api.logging.Difference;
import org.bukkit.craftbukkit.v1_20_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryView;
import org.bukkit.craftbukkit.v1_20_R3.inventory.CraftInventoryView;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.PlayerInventory;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import com.janboerman.invsee.spigot.api.MainSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;

class MainBukkitInventoryView extends BukkitInventoryView<PlayerInventorySlot> implements MainSpectatorInventoryView
{
    final MainNmsContainer nms;
    
    MainBukkitInventoryView(final MainNmsContainer nms) {
        super(nms.creationOptions);
        this.nms = nms;
    }
    
    @Override
    public MainSpectatorInventory getTopInventory() {
        return ((AbstractNmsInventory<Slot, MainSpectatorInventory, NMS>)this.nms.top).bukkit();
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
    public Difference getTrackedDifference() {
        final DifferenceTracker tracker = this.nms.tracker;
        return (tracker == null) ? null : tracker.getDifference();
    }
}
