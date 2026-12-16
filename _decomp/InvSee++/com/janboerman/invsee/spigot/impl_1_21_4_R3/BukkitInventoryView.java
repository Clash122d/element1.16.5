// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_4_R3;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import com.janboerman.invsee.spigot.api.template.Mirror;
import org.bukkit.event.inventory.InventoryType;
import com.google.common.base.Preconditions;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import java.util.Objects;
import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.CreationOptions;
import org.bukkit.inventory.InventoryView;
import com.janboerman.invsee.spigot.api.SpectatorInventoryView;

abstract class BukkitInventoryView<Slot> implements SpectatorInventoryView<Slot>, InventoryView
{
    private final CreationOptions<Slot> creationOptions;
    protected Target target;
    
    BukkitInventoryView(final CreationOptions<Slot> creationOptions) {
        this.creationOptions = Objects.requireNonNull(creationOptions, "creation options cannot be null");
    }
    
    public void setCursor(final ItemStack itemStack) {
        this.getPlayer().setItemOnCursor(itemStack);
    }
    
    public ItemStack getCursor() {
        return this.getPlayer().getItemOnCursor();
    }
    
    public Inventory getInventory(final int rawSlot) {
        if (rawSlot == -999 || rawSlot == -1) {
            return null;
        }
        Preconditions.checkArgument(rawSlot >= 0, "Negative, non outside slot %s", rawSlot);
        Preconditions.checkArgument(rawSlot < this.countSlots(), "Slot %s greater than inventory slot count", rawSlot);
        return (Inventory)((rawSlot < this.getTopInventory().getSize()) ? this.getTopInventory() : this.getBottomInventory());
    }
    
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
    
    public void close() {
        this.getPlayer().closeInventory();
    }
    
    public int countSlots() {
        return this.getTopInventory().getSize() + this.getBottomInventory().getStorageContents().length;
    }
    
    public boolean setProperty(final InventoryView.Property property, final int value) {
        return this.getPlayer().setWindowProperty(property, value);
    }
    
    @Override
    public CreationOptions<Slot> getCreationOptions() {
        return this.creationOptions.clone();
    }
    
    @Override
    public Mirror<Slot> getMirror() {
        return this.creationOptions.getMirror();
    }
    
    @Override
    public Target getTarget() {
        final SpectatorInventory<Slot> top = this.getTopInventory();
        return (this.target == null) ? (this.target = Target.byGameProfile(top.getSpectatedPlayerId(), top.getSpectatedPlayerName())) : this.target;
    }
}
