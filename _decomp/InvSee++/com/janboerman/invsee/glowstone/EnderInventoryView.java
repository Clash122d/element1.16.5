// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import org.bukkit.inventory.Inventory;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import org.bukkit.event.inventory.InventoryType;
import java.util.List;
import javax.annotation.Nullable;
import com.janboerman.invsee.spigot.api.logging.Difference;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.logging.LogOutput;
import com.janboerman.invsee.spigot.api.logging.LogOptions;
import com.janboerman.invsee.spigot.api.target.Target;
import com.janboerman.invsee.spigot.api.CreationOptions;
import org.bukkit.event.inventory.InventoryOpenEvent;
import com.janboerman.invsee.spigot.api.logging.DifferenceTracker;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.entity.HumanEntity;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventoryView;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;

class EnderInventoryView extends BukkitInventoryView<EnderChestSlot> implements EnderSpectatorInventoryView
{
    private final HumanEntity spectator;
    private final EnderInventory top;
    private final PlayerInventory bottom;
    private final ItemStack inaccessibleSlotPlaceholder;
    private DifferenceTracker diffTracker;
    InventoryOpenEvent openEvent;
    
    EnderInventoryView(final HumanEntity spectator, final EnderInventory top, final CreationOptions<EnderChestSlot> creationOptions) {
        super(creationOptions);
        this.spectator = spectator;
        this.bottom = spectator.getInventory();
        this.top = top;
        final Target target = Target.byGameProfile(top.getSpectatedPlayerId(), top.getSpectatedPlayerName());
        final LogOptions logOptions = creationOptions.getLogOptions();
        final Plugin plugin = creationOptions.getPlugin();
        if (!LogOptions.isEmpty(logOptions)) {
            (this.diffTracker = new DifferenceTracker(LogOutput.make(plugin, spectator.getUniqueId(), spectator.getName(), target, logOptions), logOptions.getGranularity())).onOpen();
        }
        this.inaccessibleSlotPlaceholder = creationOptions.getPlaceholderPalette().inaccessible();
    }
    
    @Override
    public EnderInventory getTopInventory() {
        return this.top;
    }
    
    public PlayerInventory getBottomInventory() {
        return this.bottom;
    }
    
    public HumanEntity getPlayer() {
        return this.spectator;
    }
    
    public ItemStack getItem(final int slot) {
        final EnderInventory top;
        if (0 <= slot && slot < (top = this.getTopInventory()).getSize()) {
            final EnderChestSlot ecSlot = this.getMirror().getSlot(slot);
            return (ecSlot == null) ? this.inaccessibleSlotPlaceholder : top.getItem(ecSlot.defaultIndex());
        }
        return super.getItem(slot);
    }
    
    public void setItem(final int slot, final ItemStack item) {
        final EnderInventory top;
        if (0 <= slot && slot < (top = this.getTopInventory()).getSize()) {
            final EnderChestSlot ecSlot = this.getMirror().getSlot(slot);
            if (ecSlot != null) {
                top.setItem(ecSlot.defaultIndex(), item);
            }
        }
        else {
            super.setItem(slot, item);
        }
    }
    
    @Nullable
    public Difference getTrackedDifference() {
        return (this.diffTracker == null) ? null : this.diffTracker.getDifference();
    }
    
    void onClick(final List<ItemStack> oldItems, final List<ItemStack> newItems) {
        if (this.diffTracker != null) {
            this.diffTracker.onClick(oldItems, newItems);
        }
    }
    
    void onClose() {
        if (this.diffTracker != null) {
            this.diffTracker.onClose();
        }
    }
    
    @Override
    public InventoryType getType() {
        return InventoryType.CHEST;
    }
}
