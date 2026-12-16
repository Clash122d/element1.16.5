// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import net.sacredlabyrinth.phaed.simpleclans.events.AddKillEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class SimpleClansHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "SimpleClans";
    private final Config config;
    private final ArenaManagerImpl arenaManager;
    
    public SimpleClansHook(final DuelsPlugin plugin) {
        super(plugin, "SimpleClans");
        this.config = plugin.getConfiguration();
        this.arenaManager = plugin.getArenaManager();
        try {
            Class.forName("net.sacredlabyrinth.phaed.simpleclans.events.AddKillEvent");
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException("This version of " + this.getName() + " is not supported. Please try upgrading to the latest version.");
        }
        Bukkit.getPluginManager().registerEvents((Listener)new SimpleClansListener(), (Plugin)plugin);
    }
    
    public class SimpleClansListener implements Listener
    {
        @EventHandler(ignoreCancelled = true)
        public void on(final AddKillEvent event) {
            if (!SimpleClansHook.this.config.isPreventKDRChange()) {
                return;
            }
            final Player player = event.getVictim().toPlayer();
            if (player == null || !SimpleClansHook.this.arenaManager.isInMatch(player)) {
                return;
            }
            event.setCancelled(true);
        }
    }
}
