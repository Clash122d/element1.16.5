// 
// Decompiled by Procyon v0.6.0
// 

package io.github.galaipa.sr.anvilListeners;

import org.bukkit.event.EventHandler;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.Inventory;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryClickEvent;
import io.github.galaipa.sr.SimpleRename;
import org.bukkit.event.Listener;

public class AnvilListenerAlternative implements Listener
{
    SimpleRename plugin;
    
    public AnvilListenerAlternative(final SimpleRename plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void anvilListenerAlternative(final InventoryClickEvent event) {
        try {
            final Inventory inv = event.getInventory();
            final HumanEntity p = event.getWhoClicked();
            if (inv.getType().equals((Object)InventoryType.ANVIL) && event.getSlotType() == InventoryType.SlotType.RESULT) {
                final ItemStack item = event.getCurrentItem();
                final ItemMeta meta = item.getItemMeta();
                String name = meta.getDisplayName();
                if (this.plugin.checkEverything((Player)p, name, null, 1, item)) {
                    name = ChatColor.translateAlternateColorCodes('&', name);
                    meta.setDisplayName(name);
                    item.setItemMeta(meta);
                    event.setCurrentItem(item);
                }
                else {
                    event.setCancelled(true);
                }
            }
        }
        catch (final NullPointerException ex) {}
    }
}
