// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import me.realized.duels.util.compat.CompatUtil;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.DuelsPlugin;
import org.bukkit.event.Listener;

public class PotionListener implements Listener
{
    private final DuelsPlugin plugin;
    private final ArenaManagerImpl arenaManager;
    
    public PotionListener(final DuelsPlugin plugin) {
        this.plugin = plugin;
        this.arenaManager = plugin.getArenaManager();
        if (plugin.getConfiguration().isRemoveEmptyBottle()) {
            Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        }
    }
    
    @EventHandler
    public void on(final PlayerItemConsumeEvent event) {
        final Player player = event.getPlayer();
        if (!this.arenaManager.isInMatch(player)) {
            return;
        }
        final ItemStack item = event.getItem();
        if (!item.getType().name().endsWith("POTION")) {
            return;
        }
        this.plugin.doSync(() -> {
            if (item.getAmount() <= 1) {
                if (CompatUtil.isPre1_10()) {
                    player.getInventory().setItem(player.getInventory().getHeldItemSlot(), (ItemStack)null);
                }
                else {
                    final ItemStack held = player.getInventory().getItemInMainHand();
                    if (held.getType() == Material.GLASS_BOTTLE) {
                        player.getInventory().setItemInMainHand((ItemStack)null);
                    }
                    else {
                        player.getInventory().setItemInOffHand((ItemStack)null);
                    }
                }
            }
            else {
                player.getInventory().removeItem(new ItemStack[] { new ItemStack(Material.GLASS_BOTTLE, 1) });
            }
        });
    }
}
