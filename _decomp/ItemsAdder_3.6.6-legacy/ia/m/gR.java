// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryEvent;
import org.bukkit.event.inventory.InventoryType;
import dev.lone.itemsadder.Main;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.Listener;

@Deprecated
public class gr implements Listener
{
    @EventHandler(ignoreCancelled = true)
    private void b(final InventoryClickEvent inventoryClickEvent) {
        if (Main.Ak) {
            return;
        }
        if (inventoryClickEvent.getInventory().getType() == InventoryType.GRINDSTONE) {
            inventoryClickEvent.getInventory();
            final int slot = inventoryClickEvent.getSlot();
            if (rm.i(inventoryClickEvent)) {
                if (slot == 0 || slot == 1) {
                    rA.b(() -> gq.a((InventoryEvent)inventoryClickEvent2, itemStack -> inventory.setItem(2, itemStack)), 5L);
                }
                else {
                    gq.a((InventoryEvent)inventoryClickEvent, itemStack2 -> inventory2.setItem(2, itemStack2));
                }
            }
            else if (inventoryClickEvent.getClick() == ClickType.SHIFT_RIGHT || inventoryClickEvent.getClick() == ClickType.SHIFT_LEFT) {
                rA.b(() -> gq.a((InventoryEvent)inventoryClickEvent3, itemStack3 -> inventory3.setItem(2, itemStack3)), 5L);
            }
        }
    }
}
