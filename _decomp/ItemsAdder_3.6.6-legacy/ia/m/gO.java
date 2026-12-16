// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventHandler;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.SmithingInventory;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryType$SlotType;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryClickEvent;

public class go implements U
{
    @EventHandler(ignoreCancelled = true)
    private void b(final InventoryClickEvent inventoryClickEvent) {
        final Inventory inventory = inventoryClickEvent.getInventory();
        if (inventory.getType() != InventoryType.SMITHING && !inventory.getType().toString().equals("SMITHING_NEW")) {
            return;
        }
        if (!eL.isCustomItem(inventory.getStorageContents()[0])) {
            return;
        }
        if ((inventoryClickEvent.getCurrentItem() != null && inventoryClickEvent.getSlotType() == InventoryType$SlotType.RESULT) || (inventoryClickEvent.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY && inventoryClickEvent.getCurrentItem() != null && inventoryClickEvent.getCurrentItem().getType() == Material.NETHERITE_INGOT) || (inventoryClickEvent.getSlotType() == InventoryType$SlotType.CRAFTING && inventoryClickEvent.getCursor() != null && inventoryClickEvent.getCursor().getType() == Material.NETHERITE_INGOT)) {
            ((SmithingInventory)inventory).setResult(new ItemStack(Material.AIR));
            inventoryClickEvent.setCancelled(true);
        }
    }
}
