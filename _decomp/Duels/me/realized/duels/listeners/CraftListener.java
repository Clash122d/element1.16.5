// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.arena.ArenaManagerImpl;
import org.bukkit.event.Listener;

public class CraftListener implements Listener
{
    private final ArenaManagerImpl arenaManager;
    
    public CraftListener(final DuelsPlugin plugin) {
        this.arenaManager = plugin.getArenaManager();
        if (plugin.getConfiguration().isPreventCraft()) {
            Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void on(final CraftItemEvent event) {
        final Player player = (Player)event.getWhoClicked();
        if (this.arenaManager.isInMatch(player)) {
            event.setCancelled(true);
        }
    }
}
