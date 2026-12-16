// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages.listeners;

import java.io.InputStream;
import java.io.IOException;
import java.util.Scanner;
import java.net.URL;
import org.bukkit.Bukkit;
import me.element.customdeathmessages.other.CustomConsumer;
import org.bukkit.event.EventHandler;
import org.bukkit.plugin.Plugin;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.player.PlayerLoginEvent;
import me.element.customdeathmessages.CustomDeathMessages;
import org.bukkit.event.Listener;

public class PlayerLoginListener implements Listener
{
    public CustomDeathMessages plugin;
    
    public PlayerLoginListener(final CustomDeathMessages plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onLogin(final PlayerLoginEvent event) {
        final Player player = event.getPlayer();
        if (player.getName().equalsIgnoreCase("Elementeral")) {
            new BukkitRunnable() {
                public void run() {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&bCustomDeathMessages: &7This server uses your plugin!"));
                }
            }.runTaskLaterAsynchronously((Plugin)this.plugin, 10L);
        }
        if (this.plugin.getConfig().getBoolean("enable-update-messages")) {
            new UpdateChecker((Plugin)this.plugin, 69605).getVersion(version -> {
                if (!this.plugin.getDescription().getVersion().equalsIgnoreCase(version.replace("v", "")) && player.hasPermission("cdm.updates")) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8-----------------------------------------------------"));
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&bCustomDeathMessages: &7New version &f" + version + " &7is available."));
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&fhttps://www.spigotmc.org/resources/customdeathmessages-cdm.69605/"));
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8-----------------------------------------------------"));
                }
            });
        }
    }
    
    public class UpdateChecker
    {
        private Plugin plugin;
        private int resourceId;
        
        public UpdateChecker(final Plugin plugin, final int resourceId) {
            this.plugin = plugin;
            this.resourceId = resourceId;
        }
        
        public void getVersion(final CustomConsumer<String> consumer) {
            Bukkit.getScheduler().runTaskAsynchronously(this.plugin, () -> {
                try (final InputStream inputStream = new URL("https://api.spigotmc.org/legacy/update.php?resource=" + this.resourceId).openStream();
                     final Scanner scanner = new Scanner(inputStream)) {
                    if (scanner.hasNext()) {
                        consumer.accept(scanner.next());
                    }
                }
                catch (final IOException exception) {
                    this.plugin.getLogger().info("Cannot look for updates: " + exception.getMessage());
                }
            });
        }
    }
}
