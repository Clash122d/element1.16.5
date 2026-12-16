// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryClickEvent;

public class gp implements U
{
    @EventHandler(ignoreCancelled = true)
    private void b(final InventoryClickEvent inventoryClickEvent) {
        if (inventoryClickEvent.getInventory().getType() != InventoryType.STONECUTTER) {
            return;
        }
        if (inventoryClickEvent.getSlot() != 1) {
            return;
        }
        if (eL.isCustomItem(inventoryClickEvent.getInventory().getStorageContents()[0])) {
            inventoryClickEvent.getInventory().setItem(1, new ItemStack(Material.AIR));
            inventoryClickEvent.getWhoClicked().closeInventory();
        }
    }
}
