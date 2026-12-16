// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.listeners;

import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import me.jet315.antiafkpro.gui.GUIItem;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import me.jet315.antiafkpro.manager.PlayerController;
import me.jet315.antiafkpro.properties.GUIProperties;
import me.jet315.antiafkpro.gui.GUIController;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import org.bukkit.event.Listener;

public class InventoryListeners implements Listener
{
    private JetsAntiAFKPro instance;
    private GUIController guiController;
    private GUIProperties guiProperties;
    private PlayerController playerController;
    
    public InventoryListeners(final JetsAntiAFKPro instance, final GUIController guiController, final GUIProperties guiProperties, final PlayerController playerController) {
        this.instance = instance;
        this.guiController = guiController;
        this.guiProperties = guiProperties;
        this.playerController = playerController;
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onClickEvent(final InventoryClickEvent inventoryClickEvent) {
        if (this.guiController.getActiveInventories().get(this.playerController.getAFKPlayer((Player)inventoryClickEvent.getWhoClicked())) != null) {
            if (inventoryClickEvent.getClick() == ClickType.SHIFT_LEFT || inventoryClickEvent.getClick() == ClickType.SHIFT_RIGHT || inventoryClickEvent.getClick() == ClickType.DOUBLE_CLICK) {
                inventoryClickEvent.setCancelled(true);
            }
            if (inventoryClickEvent.getCurrentItem() != null) {
                for (final GUIItem guiItem : this.guiController.getGUIItems()) {
                    if (guiItem.isItemEqual(inventoryClickEvent.getCurrentItem(), inventoryClickEvent.getRawSlot())) {
                        inventoryClickEvent.setCancelled(true);
                        if (guiItem.getCommand() == null || guiItem.getCommand().length() <= 0) {
                            break;
                        }
                        if (guiItem.getCommand().equalsIgnoreCase("%CLOSE%")) {
                            inventoryClickEvent.getWhoClicked().closeInventory();
                            break;
                        }
                        ((Player)inventoryClickEvent.getWhoClicked()).performCommand(guiItem.getCommand());
                        break;
                    }
                }
            }
            else if (inventoryClickEvent.getSlot() < inventoryClickEvent.getView().getTopInventory().getSize()) {
                inventoryClickEvent.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onCloseEvent(final InventoryCloseEvent inventoryCloseEvent) {
        this.guiController.removeActiveInventory((Player)inventoryCloseEvent.getPlayer());
    }
}
