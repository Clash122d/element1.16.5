// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.dupe;

import org.bukkit.inventory.ItemStack;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.EventHandler;
import java.util.logging.Level;
import com.extendedclip.deluxemenus.utils.DebugLevel;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.event.Listener;

public class DupeFixer implements Listener
{
    private final DeluxeMenus plugin;
    private final MenuItemMarker marker;
    
    public DupeFixer(@NotNull final DeluxeMenus plugin, @NotNull final MenuItemMarker marker) {
        this.plugin = plugin;
        this.marker = marker;
        plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @EventHandler
    private void onPickup(@NotNull final EntityPickupItemEvent event) {
        if (!this.marker.isMarked(event.getItem().getItemStack())) {
            return;
        }
        DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "Someone picked up a DeluxeMenus item. Removing it.");
        event.getItem().remove();
    }
    
    @EventHandler
    private void onDrop(@NotNull final PlayerDropItemEvent event) {
        if (!this.marker.isMarked(event.getItemDrop().getItemStack())) {
            return;
        }
        DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "A DeluxeMenus item was dropped in the world. Removing it.");
        event.getItemDrop().remove();
    }
    
    @EventHandler
    private void onLogin(@NotNull final PlayerLoginEvent event) {
        this.plugin.getServer().getScheduler().runTaskLater((Plugin)this.plugin, () -> {
            event.getPlayer().getInventory().getContents();
            final ItemStack[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final ItemStack itemStack = array[i];
                if (itemStack != null) {
                    if (!(!this.marker.isMarked(itemStack))) {
                        DeluxeMenus.debug(DebugLevel.LOWEST, Level.INFO, "Player logged in with a DeluxeMenus item in their inventory. Removing it.");
                        event.getPlayer().getInventory().remove(itemStack);
                    }
                }
            }
        }, 10L);
    }
}
