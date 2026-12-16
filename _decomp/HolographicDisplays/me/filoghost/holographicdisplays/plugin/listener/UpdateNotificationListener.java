// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.plugin.format.ColorScheme;
import me.filoghost.holographicdisplays.plugin.config.Settings;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;

public class UpdateNotificationListener implements Listener
{
    private final String newVersion;
    
    public UpdateNotificationListener(final String newVersion) {
        this.newVersion = newVersion;
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        if (Settings.updateNotification) {
            final Player player = event.getPlayer();
            if (player.hasPermission("holographicdisplays.update")) {
                player.sendMessage(ColorScheme.PRIMARY_DARK + "[HolographicDisplays] " + ColorScheme.PRIMARY + "Found an update: " + this.newVersion + ". Download:");
                player.sendMessage(ColorScheme.PRIMARY_DARK + ">> " + ColorScheme.PRIMARY + "https://dev.bukkit.org/projects/holographic-displays");
            }
        }
    }
}
