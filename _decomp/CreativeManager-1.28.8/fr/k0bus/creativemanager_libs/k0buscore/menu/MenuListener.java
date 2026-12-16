// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.menu;

import org.bukkit.event.inventory.InventoryInteractEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import java.util.HashMap;
import org.bukkit.event.Listener;

public class MenuListener implements Listener
{
    private final HashMap<Inventory, Menu> menuMap;
    
    public MenuListener() {
        this.menuMap = new HashMap<Inventory, Menu>();
    }
    
    public void add(final Menu menu) {
        if (this.menuMap.containsKey(menu.getInventory())) {
            return;
        }
        this.menuMap.put(menu.getInventory(), menu);
    }
    
    public void remove(final Menu menu) {
        if (!this.menuMap.containsKey(menu.getInventory())) {
            return;
        }
        if (menu.getInventory().getViewers().size() > 0) {
            return;
        }
        this.menuMap.remove(menu.getInventory());
    }
    
    @EventHandler
    public void onClick(final InventoryClickEvent e) {
        if (this.menuMap.containsKey(e.getInventory())) {
            e.setCancelled(true);
            this.menuMap.get(e.getInventory()).onClick(e);
        }
    }
    
    @EventHandler
    public void onDrag(final InventoryDragEvent e) {
        if (this.menuMap.containsKey(e.getInventory())) {
            e.setCancelled(true);
            this.menuMap.get(e.getInventory()).onDrag(e);
        }
    }
    
    @EventHandler
    public void onOpen(final InventoryOpenEvent e) {
        if (this.menuMap.containsKey(e.getInventory())) {
            this.menuMap.get(e.getInventory()).onOpen(e);
        }
    }
    
    @EventHandler
    public void onClose(final InventoryCloseEvent e) {
        if (this.menuMap.containsKey(e.getInventory())) {
            this.menuMap.get(e.getInventory()).onClose(e);
        }
    }
    
    @EventHandler
    public void onInteract(final InventoryInteractEvent e) {
        if (this.menuMap.containsKey(e.getInventory())) {
            this.menuMap.get(e.getInventory()).onInteract(e);
        }
    }
}
