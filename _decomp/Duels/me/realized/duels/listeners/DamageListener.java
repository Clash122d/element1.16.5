// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.util.EventUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.arena.ArenaManagerImpl;
import org.bukkit.event.Listener;

public class DamageListener implements Listener
{
    private final ArenaManagerImpl arenaManager;
    
    public DamageListener(final DuelsPlugin plugin) {
        this.arenaManager = plugin.getArenaManager();
        if (plugin.getConfiguration().isForceAllowCombat()) {
            plugin.doSyncAfter(() -> Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin), 1L);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void on(final EntityDamageByEntityEvent event) {
        if (!event.isCancelled() || !(event.getEntity() instanceof Player)) {
            return;
        }
        final Player player = (Player)event.getEntity();
        final Player damager = EventUtil.getDamager(event);
        if (damager == null) {
            return;
        }
        final ArenaImpl arena = this.arenaManager.get(player);
        if (arena == null || !this.arenaManager.isInMatch(damager) || arena.isEndGame()) {
            return;
        }
        event.setCancelled(false);
    }
}
