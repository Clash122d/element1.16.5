// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerItemMendEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerItemDamageEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class J implements U
{
    public J(final Plugin plugin) {
        sf.a((Listener)this, plugin);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void a(final PlayerItemDamageEvent playerItemDamageEvent) {
        final ItemStack item = playerItemDamageEvent.getItem();
        if (item == null || item.getType() == Material.AIR) {
            return;
        }
        if (!eT.I(item)) {
            return;
        }
        playerItemDamageEvent.setCancelled(true);
        eT.a(item, playerItemDamageEvent.getDamage(), playerItemDamageEvent.getPlayer(), false);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void a(final PlayerItemMendEvent playerItemMendEvent2) {
        if (!eT.I(playerItemMendEvent2.getItem())) {
            return;
        }
        rA.b(() -> {
            playerItemMendEvent2.getItem();
            eT.h(itemStack, playerItemMendEvent3.getRepairAmount());
        }, 2L);
    }
    
    @EventHandler(ignoreCancelled = true)
    void a(final InventoryClickEvent inventoryClickEvent) {
        if (inventoryClickEvent.getInventory().getType() != InventoryType.GRINDSTONE) {
            return;
        }
        if (inventoryClickEvent.getSlot() == 9) {
            final ItemStack currentItem = inventoryClickEvent.getCurrentItem();
            if (rm.aL(currentItem)) {
                return;
            }
            if (inventoryClickEvent.getInventory().getItem(0) != null && inventoryClickEvent.getInventory().getItem(1) != null && eT.I(currentItem)) {
                eT.N(currentItem);
                eT.R(currentItem);
            }
        }
    }
}
