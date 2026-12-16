// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu;

import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.InventoryHolder;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.Listener;

public class MenuListener implements Listener
{
    @EventHandler
    void onInventoryClick(final InventoryClickEvent event) {
        final InventoryHolder holder = event.getInventory().getHolder();
        if (holder instanceof final View view) {
            if (event.getClickedInventory() == null) {
                view.onOutsideClick(event);
            }
            else if (event.getClickedInventory().equals((Object)event.getWhoClicked().getInventory())) {
                view.onOwnInventoryClick(event);
            }
            else {
                view.onInventoryClick(event);
            }
        }
    }
    
    @EventHandler
    void onInventoryClose(final InventoryCloseEvent event) {
        final InventoryHolder holder = event.getInventory().getHolder();
        if (holder instanceof final View view) {
            final boolean isClosed = view.onInventoryClose(event);
            if (isClosed) {
                view.getMenu().getManager().onInventoryClose(event, view);
            }
        }
    }
    
    @EventHandler
    void onInventoryDrag(final InventoryDragEvent event) {
        final InventoryHolder holder = event.getInventory().getHolder();
        if (holder instanceof final View view) {
            view.onDrag(event);
        }
    }
}
