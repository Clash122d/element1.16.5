// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.listeners.v1_20_5to1_21;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import io.papermc.paper.event.player.PlayerInventorySlotChangeEvent;
import com.viaversion.viaversion.ViaVersionPlugin;

public final class PaperPlayerChangeItemListener extends PlayerChangeItemListener
{
    public PaperPlayerChangeItemListener(final ViaVersionPlugin plugin) {
        super(plugin);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerInventorySlotChangedEvent(final PlayerInventorySlotChangeEvent event) {
        final Player player = event.getPlayer();
        final ItemStack item = event.getNewItemStack();
        final PlayerInventory inventory = player.getInventory();
        final int slot = event.getSlot();
        if (slot == inventory.getHeldItemSlot()) {
            this.sendAttributeUpdate(player, item, Slot.HAND);
        }
        else if (slot == 36) {
            this.sendAttributeUpdate(player, item, Slot.BOOTS);
        }
        else if (slot == 37) {
            this.sendAttributeUpdate(player, item, Slot.LEGGINGS);
        }
        else if (slot == 39) {
            this.sendAttributeUpdate(player, item, Slot.HELMET);
        }
    }
}
