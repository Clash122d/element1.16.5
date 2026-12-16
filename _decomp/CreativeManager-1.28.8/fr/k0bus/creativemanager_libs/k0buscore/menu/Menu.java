// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.menu;

import org.bukkit.event.inventory.InventoryInteractEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import fr.k0bus.creativemanager_libs.k0buscore.utils.Utils;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;
import org.bukkit.inventory.Inventory;

public abstract class Menu
{
    private final Inventory inventory;
    private final HashMap<Integer, MenuItems> menuItemsHashMap;
    private final JavaPlugin plugin;
    
    public Menu(final int size, final String name, final JavaPlugin plugin) {
        this.menuItemsHashMap = new HashMap<Integer, MenuItems>();
        this.inventory = Bukkit.createInventory((InventoryHolder)null, 9 * size, Utils.PAPIParse(name));
        this.plugin = plugin;
        K0busCore.getMenuListener().add(this);
    }
    
    public Menu(final String name, final JavaPlugin pl) {
        this(6, name, pl);
    }
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    public abstract void init();
    
    public void setItem(final int slot, final MenuItems menuItems) {
        this.inventory.setItem(slot, (ItemStack)menuItems);
        this.menuItemsHashMap.put(slot, menuItems);
    }
    
    public void open(final Player p) {
        p.openInventory(this.inventory);
    }
    
    public void close(final Player p) {
        if (p.getOpenInventory().getTopInventory().equals(this.inventory)) {
            p.closeInventory();
        }
        K0busCore.getMenuListener().remove(this);
    }
    
    public Inventory getInventory() {
        return this.inventory;
    }
    
    public void onClick(final InventoryClickEvent e) {
        if (this.menuItemsHashMap.containsKey(e.getSlot())) {
            final MenuItems menuItems = this.menuItemsHashMap.get(e.getSlot());
            if (menuItems != null) {
                menuItems.onClick(e);
            }
        }
    }
    
    public void onDrag(final InventoryDragEvent e) {
        e.setCancelled(true);
    }
    
    public void onOpen(final InventoryOpenEvent e) {
    }
    
    public void onClose(final InventoryCloseEvent e) {
    }
    
    public void onInteract(final InventoryInteractEvent e) {
    }
}
