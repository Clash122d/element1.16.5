// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import me.realized.duels.util.StringUtil;
import org.bukkit.entity.Item;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.Inventory;
import me.realized.duels.util.Log;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import me.realized.duels.util.compat.Identifiers;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.arena.ArenaManagerImpl;
import org.bukkit.event.Listener;

public class KitItemListener implements Listener
{
    private static final String WARNING;
    private static final String WARNING_CONSOLE = "%s has attempted to use a kit item while not in duel, but was prevented by KitItemListener.";
    private final ArenaManagerImpl arenaManager;
    
    public KitItemListener(final DuelsPlugin plugin) {
        this.arenaManager = plugin.getArenaManager();
        if (plugin.getConfiguration().isProtectKitItems()) {
            Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        }
    }
    
    private boolean isExcluded(final Player player) {
        return player.isOp() || player.hasPermission("duels.admin") || this.arenaManager.isInMatch(player);
    }
    
    private boolean isKitItem(final ItemStack item) {
        return item != null && item.getType() != Material.AIR && Identifiers.hasIdentifier(item);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void on(final InventoryClickEvent event) {
        final Player player = (Player)event.getWhoClicked();
        if (this.isExcluded(player)) {
            return;
        }
        final Inventory clicked = event.getClickedInventory();
        if (!(clicked instanceof PlayerInventory)) {
            return;
        }
        final ItemStack item = event.getCurrentItem();
        if (!this.isKitItem(item)) {
            return;
        }
        event.setCurrentItem((ItemStack)null);
        player.sendMessage(KitItemListener.WARNING);
        Log.warn(String.format("%s has attempted to use a kit item while not in duel, but was prevented by KitItemListener.", player.getName()));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void on(final PlayerInteractEvent event) {
        final Player player = event.getPlayer();
        if (this.isExcluded(player)) {
            return;
        }
        final ItemStack item = event.getItem();
        if (!this.isKitItem(item)) {
            return;
        }
        event.setCancelled(true);
        player.getInventory().remove(item);
        player.sendMessage(KitItemListener.WARNING);
        Log.warn(String.format("%s has attempted to use a kit item while not in duel, but was prevented by KitItemListener.", player.getName()));
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void on(final PlayerPickupItemEvent event) {
        final Player player = event.getPlayer();
        if (this.isExcluded(player)) {
            return;
        }
        final Item item = event.getItem();
        if (!this.isKitItem(item.getItemStack())) {
            return;
        }
        event.setCancelled(true);
        item.remove();
        player.sendMessage(KitItemListener.WARNING);
        Log.warn(String.format("%s has attempted to use a kit item while not in duel, but was prevented by KitItemListener.", player.getName()));
    }
    
    static {
        WARNING = StringUtil.color("&4[Duels] Kit contents cannot be used when not in a duel.");
    }
}
