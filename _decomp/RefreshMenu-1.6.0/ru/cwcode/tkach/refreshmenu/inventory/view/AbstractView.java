// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view;

import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryCloseEvent;
import ru.cwcode.cwutils.event.DragType;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import org.bukkit.inventory.InventoryHolder;

public class AbstractView implements InventoryHolder
{
    protected boolean canCloseHimself;
    protected Menu menu;
    protected transient Inventory inventory;
    
    public AbstractView() {
        this.canCloseHimself = true;
    }
    
    public void onOutsideClick(final InventoryClickEvent event) {
        event.setCancelled(true);
    }
    
    public void onOwnInventoryClick(final InventoryClickEvent event) {
        event.setCancelled(true);
    }
    
    public void onDrag(final InventoryDragEvent event) {
        final DragType dragType = DragType.getDragType(event);
        this.onDrag(dragType, event);
    }
    
    public void onDrag(final DragType dragType, final InventoryDragEvent event) {
        event.setCancelled(true);
    }
    
    public void onInventoryClick(final InventoryClickEvent event) {
        event.setCancelled(true);
    }
    
    public boolean onInventoryClose(final InventoryCloseEvent event) {
        if (!this.canCloseHimself && event.getReason() == InventoryCloseEvent.Reason.PLAYER) {
            Bukkit.getScheduler().runTaskLater((Plugin)this.menu.getManager().getPlugin(), () -> this.open((Player)event.getPlayer()), 1L);
            return false;
        }
        return true;
    }
    
    public void open(final Player player) {
        final ItemStack cursor = player.getOpenInventory().getCursor();
        player.getOpenInventory().setCursor((ItemStack)null);
        player.openInventory(this.getInventory());
        player.getOpenInventory().setCursor(cursor);
    }
    
    public void setMenu(final Menu menu) {
        this.menu = menu;
    }
    
    public Menu getMenu() {
        return this.menu;
    }
    
    public void setInventory(final Inventory inventory) {
        this.inventory = inventory;
    }
    
    public Inventory getInventory() {
        return this.inventory;
    }
}
