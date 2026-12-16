// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards;

import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;

public class Listeners implements Listener
{
    private final LeaderboardPlugin plugin;
    
    public Listeners(final LeaderboardPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent e) {
        if (this.plugin.getCache().getMethod().getName().equals("sqlite") && e.getPlayer().hasPermission("ajleaderboards.use")) {
            Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)this.plugin, () -> this.plugin.getAdventure().player(e.getPlayer()).sendMessage(LeaderboardPlugin.message("\n&6[ajLeaderboards] &cSQLite is not recommended and will be removed! &7Please switch to h2 for a faster (and more stable) cache storage.\n&cSQLite support will be removed in the future!\n&7See how to switch without losing data <hover:show_text:'<yellow>Click to go to https://wiki.ajg0702.us/ajleaderboards/moving-storage-methods'><click:open_url:'https://wiki.ajg0702.us/ajleaderboards/moving-storage-methods'><white><underlined>here (click me)</click></hover>\n")), 40L);
        }
        if (!this.plugin.getAConfig().getBoolean("update-stats")) {
            return;
        }
        if (!this.plugin.getAConfig().getBoolean("update-on-join")) {
            return;
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> this.plugin.getCache().updatePlayerStats((OfflinePlayer)e.getPlayer()));
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent e) {
        this.plugin.getCache().cleanPlayer(e.getPlayer());
        if (!this.plugin.getAConfig().getBoolean("update-stats")) {
            return;
        }
        if (!this.plugin.getAConfig().getBoolean("update-on-leave")) {
            return;
        }
        this.plugin.getCache().updatePlayerStats((OfflinePlayer)e.getPlayer());
    }
}
