// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryClickEvent;

public class gn implements U
{
    @EventHandler(ignoreCancelled = true)
    private void b(final InventoryClickEvent inventoryClickEvent) {
        if (inventoryClickEvent.getInventory().getType() != InventoryType.BEACON) {
            return;
        }
        if (inventoryClickEvent.getSlot() == 0) {
            if (eL.isCustomItem(inventoryClickEvent.getCursor())) {
                inventoryClickEvent.setCancelled(true);
            }
        }
        else if (inventoryClickEvent.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY && eL.isCustomItem(inventoryClickEvent.getCurrentItem())) {
            inventoryClickEvent.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final InventoryDragEvent inventoryDragEvent) {
        if (inventoryDragEvent.getInventory().getType() != InventoryType.BEACON) {
            return;
        }
        if (inventoryDragEvent.getRawSlots().contains(0) && (eL.isCustomItem(inventoryDragEvent.getCursor()) || eL.isCustomItem(inventoryDragEvent.getOldCursor()))) {
            inventoryDragEvent.setCancelled(true);
        }
    }
}
