// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.Inventory;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.Listener;

public class SpectatorInventoryEditListener implements Listener
{
    private static final String INVENTORY_EDIT_PERMISSION = "invseeplusplus.invsee.edit";
    private static final String ENDERCHEST_EDIT_PERMISSION = "invseeplusplus.endersee.edit";
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onClick(final InventoryClickEvent event) {
        final Inventory inventory = event.getInventory();
        final HumanEntity player = event.getWhoClicked();
        if ((inventory instanceof MainSpectatorInventory && !player.hasPermission("invseeplusplus.invsee.edit")) || (inventory instanceof EnderSpectatorInventory && !player.hasPermission("invseeplusplus.endersee.edit"))) {
            event.setCancelled(true);
        }
    }
}
