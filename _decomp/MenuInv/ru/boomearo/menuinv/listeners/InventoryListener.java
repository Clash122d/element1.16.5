// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.listeners;

import com.google.common.base.Preconditions;
import ru.boomearo.menuinv.api.Menu;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import java.util.Iterator;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import ru.boomearo.menuinv.api.InventoryPageImpl;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import ru.boomearo.menuinv.api.InventoryPage;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.MenuInventoryHolder;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.Listener;

public class InventoryListener implements Listener
{
    private static final int OUTSIDE = -999;
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInventoryClickEvent(final InventoryClickEvent e) {
        final InventoryView view = e.getView();
        if (view == null) {
            return;
        }
        final Inventory topInventory = view.getTopInventory();
        if (topInventory == null) {
            return;
        }
        final Inventory clickedInventory = e.getClickedInventory();
        if (clickedInventory == null) {
            return;
        }
        final InventoryHolder holder = topInventory.getHolder();
        if (!(holder instanceof MenuInventoryHolder)) {
            return;
        }
        if (!(e.getWhoClicked() instanceof Player)) {
            return;
        }
        final Player pl = (Player)e.getWhoClicked();
        final MenuInventoryHolder menuHolder = (MenuInventoryHolder)holder;
        final InventoryPageImpl page = menuHolder.getPage();
        if (view.getBottomInventory() == clickedInventory) {
            final InventoryAction action = e.getAction();
            if (action == InventoryAction.MOVE_TO_OTHER_INVENTORY || action == InventoryAction.COLLECT_TO_CURSOR) {
                e.setCancelled(true);
            }
            if (!page.getBottomInventoryClickHandler().canClick(page, pl, e.getSlot(), e.getClick())) {
                e.setCancelled(true);
            }
            return;
        }
        e.setCancelled(true);
        page.handleInventoryClick(e.getSlot(), e.getClick());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInventoryDragEvent(final InventoryDragEvent e) {
        final InventoryView view = e.getView();
        if (view == null) {
            return;
        }
        final Inventory topInventory = view.getTopInventory();
        if (topInventory == null) {
            return;
        }
        if (!(topInventory.getHolder() instanceof MenuInventoryHolder)) {
            return;
        }
        if (!(e.getWhoClicked() instanceof Player)) {
            return;
        }
        for (final Integer slot : e.getRawSlots()) {
            final Inventory i = getInventory(view, slot);
            if (i == null) {
                continue;
            }
            if (i == topInventory) {
                e.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryCloseEvent(final InventoryCloseEvent e) {
        final InventoryView view = e.getView();
        if (view == null) {
            return;
        }
        final Inventory topInventory = view.getTopInventory();
        if (topInventory == null) {
            return;
        }
        if (!(e.getPlayer() instanceof Player)) {
            return;
        }
        if (!(topInventory.getHolder() instanceof MenuInventoryHolder)) {
            return;
        }
        final Player pl = (Player)e.getPlayer();
        final MenuInventoryHolder menuInventoryHolder = (MenuInventoryHolder)topInventory.getHolder();
        final InventoryPageImpl inventoryPage = menuInventoryHolder.getPage();
        inventoryPage.getInventoryCloseHandler().onClose(inventoryPage, pl);
        inventoryPage.setClosed(true);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPluginDisableEvent(final PluginDisableEvent e) {
        Menu.unregisterPages(e.getPlugin());
    }
    
    private static Inventory getInventory(final InventoryView view, final int rawSlot) {
        if (rawSlot == -999 || rawSlot == -1) {
            return null;
        }
        Preconditions.checkArgument(rawSlot >= 0, "Negative, non outside slot %s", new Object[] { rawSlot });
        Preconditions.checkArgument(rawSlot < view.countSlots(), "Slot %s greater than inventory slot count", new Object[] { rawSlot });
        if (rawSlot < view.getTopInventory().getSize()) {
            return view.getTopInventory();
        }
        return view.getBottomInventory();
    }
}
