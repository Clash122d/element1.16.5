// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_1_R1;

import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import javax.annotation.Nullable;
import com.janboerman.invsee.spigot.api.logging.DifferenceTracker;
import com.janboerman.invsee.spigot.api.logging.Difference;
import com.google.common.base.Preconditions;
import org.bukkit.inventory.Inventory;
import org.bukkit.craftbukkit.v1_21_R1.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryView;
import org.bukkit.craftbukkit.v1_21_R1.inventory.CraftInventoryView;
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
    
    @Override
    public void setCursor(final ItemStack itemStack) {
        this.getPlayer().setItemOnCursor(itemStack);
    }
    
    @Override
    public ItemStack getCursor() {
        return this.getPlayer().getItemOnCursor();
    }
    
    @Override
    public Inventory getInventory(final int rawSlot) {
        if (rawSlot == -999 || rawSlot == -1) {
            return null;
        }
        Preconditions.checkArgument(rawSlot >= 0, "Negative, non outside slot %s", rawSlot);
        Preconditions.checkArgument(rawSlot < this.countSlots(), "Slot %s greater than inventory slot count", rawSlot);
        return (Inventory)((rawSlot < this.getTopInventory().getSize()) ? this.getTopInventory() : this.getBottomInventory());
    }
    
    @Override
    public int convertSlot(final int rawSlot) {
        final int topSize = this.getTopInventory().getSize();
        if (rawSlot < topSize) {
            return rawSlot;
        }
        int slot = rawSlot - topSize;
        if (slot >= 27) {
            slot -= 27;
        }
        else {
            slot += 9;
        }
        return slot;
    }
    
    @Override
    public InventoryType.SlotType getSlotType(final int slot) {
        if (slot < 0) {
            return InventoryType.SlotType.OUTSIDE;
        }
        final int slotCount = this.countSlots();
        if (slotCount - 9 <= slot && slot < slotCount) {
            return InventoryType.SlotType.QUICKBAR;
        }
        return InventoryType.SlotType.CONTAINER;
    }
    
    @Override
    public void close() {
        this.getPlayer().closeInventory();
    }
    
    @Override
    public int countSlots() {
        return this.getTopInventory().getSize() + this.getBottomInventory().getStorageContents().length;
    }
    
    @Override
    public boolean setProperty(final InventoryView.Property property, final int value) {
        return this.getPlayer().setWindowProperty(property, value);
    }
    
    @Nullable
    @Override
    public Difference getTrackedDifference() {
        final DifferenceTracker tracker = this.nms.tracker;
        return (tracker == null) ? null : tracker.getDifference();
    }
}
