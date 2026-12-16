// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.listener;

import com.extendedclip.deluxemenus.menu.MenuItem;
import com.extendedclip.deluxemenus.menu.MenuHolder;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import com.extendedclip.deluxemenus.menu.Menu;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.UUID;
import com.google.common.cache.Cache;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final DeluxeMenus plugin;
    private final Cache<UUID, Long> cache;
    private final Cache<UUID, Long> shiftCache;
    
    public PlayerListener(final DeluxeMenus plugin) {
        this.cache = (Cache<UUID, Long>)CacheBuilder.newBuilder().expireAfterWrite(75L, TimeUnit.MILLISECONDS).build();
        this.shiftCache = (Cache<UUID, Long>)CacheBuilder.newBuilder().expireAfterWrite(200L, TimeUnit.MILLISECONDS).build();
        this.plugin = plugin;
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onCommandExecute(final PlayerCommandPreprocessEvent event) {
        final String cmd = event.getMessage().substring(1);
        final Menu menu = Menu.getMenuByCommand(cmd.toLowerCase());
        if (menu == null) {
            return;
        }
        if (menu.registersCommand()) {
            return;
        }
        final Player player = event.getPlayer();
        menu.openMenu(player);
        event.setCancelled(true);
    }
    
    @EventHandler
    public void onLeave(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        if (Menu.inMenu(player)) {
            Menu.closeMenu(player, false);
        }
    }
    
    @EventHandler
    public void onOpen(final InventoryOpenEvent event) {
        if (!(event.getPlayer() instanceof Player)) {
            return;
        }
        final Player player = (Player)event.getPlayer();
        if (player.isSleeping()) {
            event.setCancelled(true);
        }
        if (Menu.inMenu(player)) {
            Menu.closeMenu(player, true);
        }
    }
    
    @EventHandler
    public void onClose(final InventoryCloseEvent event) {
        if (!(event.getPlayer() instanceof Player)) {
            return;
        }
        final Player player = (Player)event.getPlayer();
        if (Menu.inMenu(player)) {
            Menu.closeMenu(player, false);
            Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, () -> {
                Menu.cleanInventory(player, this.plugin.getMenuItemMarker());
                player.updateInventory();
            }, 3L);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void onClick(final InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) {
            return;
        }
        final Player player = (Player)event.getWhoClicked();
        final MenuHolder holder = Menu.getMenuHolder(player);
        if (holder == null) {
            return;
        }
        if (holder.getMenu() == null) {
            Menu.closeMenu(player, true);
        }
        if (holder.isUpdating()) {
            event.setCancelled(true);
            return;
        }
        event.setCancelled(true);
        final int slot = event.getRawSlot();
        final MenuItem item = holder.getItem(slot);
        if (item == null) {
            return;
        }
        if (this.cache.getIfPresent((Object)player.getUniqueId()) != null) {
            return;
        }
        if (this.shiftCache.getIfPresent((Object)player.getUniqueId()) != null) {
            return;
        }
        if (event.getClick() == ClickType.DOUBLE_CLICK) {
            return;
        }
        if (event.getClick() == ClickType.SHIFT_LEFT) {
            this.shiftCache.put((Object)player.getUniqueId(), (Object)System.currentTimeMillis());
        }
        if (item.getClickHandler() == null) {
            if (event.isShiftClick() && event.isLeftClick() && item.getShiftLeftClickHandler() != null) {
                if (item.getShiftLeftClickRequirements() != null && !item.getShiftLeftClickRequirements().evaluate(holder)) {
                    if (item.getShiftLeftClickRequirements().getDenyHandler() != null) {
                        item.getShiftLeftClickRequirements().getDenyHandler().onClick(holder);
                    }
                    return;
                }
                this.cache.put((Object)player.getUniqueId(), (Object)System.currentTimeMillis());
                item.getShiftLeftClickHandler().onClick(holder);
            }
            else if (event.isShiftClick() && event.isRightClick() && item.getShiftRightClickHandler() != null) {
                if (item.getShiftRightClickRequirements() != null && !item.getShiftRightClickRequirements().evaluate(holder)) {
                    if (item.getShiftRightClickRequirements().getDenyHandler() != null) {
                        item.getShiftRightClickRequirements().getDenyHandler().onClick(holder);
                    }
                    return;
                }
                this.cache.put((Object)player.getUniqueId(), (Object)System.currentTimeMillis());
                item.getShiftRightClickHandler().onClick(holder);
            }
            else if (event.getClick() == ClickType.LEFT && item.getLeftClickHandler() != null) {
                if (item.getLeftClickRequirements() != null && !item.getLeftClickRequirements().evaluate(holder)) {
                    if (item.getLeftClickRequirements().getDenyHandler() != null) {
                        item.getLeftClickRequirements().getDenyHandler().onClick(holder);
                    }
                    return;
                }
                this.cache.put((Object)player.getUniqueId(), (Object)System.currentTimeMillis());
                item.getLeftClickHandler().onClick(holder);
            }
            else if (event.getClick() == ClickType.RIGHT && item.getRightClickHandler() != null) {
                if (item.getRightClickRequirements() != null && !item.getRightClickRequirements().evaluate(holder)) {
                    if (item.getRightClickRequirements().getDenyHandler() != null) {
                        item.getRightClickRequirements().getDenyHandler().onClick(holder);
                    }
                    return;
                }
                this.cache.put((Object)player.getUniqueId(), (Object)System.currentTimeMillis());
                item.getRightClickHandler().onClick(holder);
            }
            else if (event.getClick() == ClickType.MIDDLE && item.getMiddleClickHandler() != null) {
                if (item.getMiddleClickRequirements() != null && !item.getMiddleClickRequirements().evaluate(holder)) {
                    if (item.getMiddleClickRequirements().getDenyHandler() != null) {
                        item.getMiddleClickRequirements().getDenyHandler().onClick(holder);
                    }
                    return;
                }
                this.cache.put((Object)player.getUniqueId(), (Object)System.currentTimeMillis());
                item.getMiddleClickHandler().onClick(holder);
            }
            return;
        }
        if (item.getClickRequirements() != null && !item.getClickRequirements().evaluate(holder)) {
            if (item.getClickRequirements().getDenyHandler() != null) {
                item.getClickRequirements().getDenyHandler().onClick(holder);
            }
            return;
        }
        this.cache.put((Object)player.getUniqueId(), (Object)System.currentTimeMillis());
        item.getClickHandler().onClick(holder);
    }
}
