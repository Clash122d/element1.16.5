// 
// Decompiled by Procyon v0.6.0
// 

package com.mac.lht;

import org.bukkit.event.EventHandler;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin
{
    public static final String ANSI_RESET = "\u001b[0m";
    public static final String ANSI_RED_BACKGROUND = "\u001b[41m";
    
    public void onEnable() {
        new Toggle(this);
        this.saveDefaultConfig();
        if (this.getServer().getPluginManager().getPlugin("ProjectKorra") == null) {
            this.getLogger().severe(String.format("\u001b[41mRequires ProjectKorra!\u001b[0m", this.getDescription().getName()));
            this.getServer().getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        new onLogin(this);
    }
    
    class onLogin implements Listener
    {
        private final Main plugin;
        
        public onLogin(final Main plugin) {
            this.plugin = plugin;
            this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        }
        
        @EventHandler
        public void onJoin(final PlayerJoinEvent event) {
            final Player player = event.getPlayer();
            final boolean enabled = this.plugin.getConfig().getBoolean("config.disable-bending-onjoin");
            new BukkitRunnable() {
                public void run() {
                    BendingPlayer.getBendingPlayer(player);
                    if (enabled && BendingPlayer.getBendingPlayer(player).isToggled()) {
                        BendingPlayer.getBendingPlayer(player).toggleBending();
                    }
                }
            }.runTaskLater((Plugin)this.plugin, 20L);
        }
    }
}
