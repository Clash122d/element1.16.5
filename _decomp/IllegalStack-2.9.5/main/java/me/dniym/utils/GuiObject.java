// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.utils;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import java.util.Arrays;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.Listener;
import org.bukkit.inventory.InventoryHolder;

public class GuiObject implements InventoryHolder, Listener
{
    private final Inventory inv;
    
    public GuiObject() {
        this.inv = Bukkit.createInventory((InventoryHolder)this, 9, "Example");
        this.initializeItems();
    }
    
    public Inventory getInventory() {
        return this.inv;
    }
    
    public void initializeItems() {
        this.inv.addItem(new ItemStack[] { this.createGuiItem(Material.DIAMOND_SWORD, "Example Sword", "\ufffdaFirst line of the lore", "\ufffdbSecond line of the lore") });
        this.inv.addItem(new ItemStack[] { this.createGuiItem(Material.IRON_HELMET, "\ufffdbExample Helmet", "\ufffdaFirst line of the lore", "\ufffdbSecond line of the lore") });
    }
    
    protected ItemStack createGuiItem(final Material material, final String name, final String... lore) {
        final ItemStack item = new ItemStack(material, 1);
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore((List)Arrays.asList(lore));
        item.setItemMeta(meta);
        return item;
    }
    
    public void openInventory(final HumanEntity ent) {
        ent.openInventory(this.inv);
    }
    
    @EventHandler
    public void onInventoryClick(final InventoryClickEvent e) {
        if (e.getInventory().getHolder() != this) {
            return;
        }
        e.setCancelled(true);
        final ItemStack clickedItem = e.getCurrentItem();
        if (clickedItem == null || clickedItem.getType() == Material.AIR) {
            return;
        }
        final Player p = (Player)e.getWhoClicked();
        p.sendMessage("You clicked at slot " + e.getRawSlot());
    }
}
