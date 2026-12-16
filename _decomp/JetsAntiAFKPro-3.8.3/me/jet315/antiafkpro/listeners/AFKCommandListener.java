// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.listeners;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import java.util.ArrayList;
import me.jet315.antiafkpro.manager.PlayerController;
import me.jet315.antiafkpro.properties.Messages;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import org.bukkit.event.Listener;

public class AFKCommandListener implements Listener
{
    private JetsAntiAFKPro plugin;
    private Properties properties;
    private Messages messages;
    private PlayerController playerController;
    private ArrayList<String> playerNameWithAFKDelay;
    
    public AFKCommandListener(final JetsAntiAFKPro plugin, final Properties properties, final Messages messages, final PlayerController playerController) {
        this.playerNameWithAFKDelay = new ArrayList<String>();
        this.plugin = plugin;
        this.properties = properties;
        this.messages = messages;
        this.playerController = playerController;
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onCommand(final PlayerCommandPreprocessEvent playerCommandPreprocessEvent) {
        if (playerCommandPreprocessEvent.getMessage().equalsIgnoreCase("/afk")) {
            playerCommandPreprocessEvent.setCancelled(true);
            final Player player = playerCommandPreprocessEvent.getPlayer();
            if (!player.hasPermission("jetsantiafkpro.player.afk")) {
                player.sendMessage(this.messages.getNoPermission().replaceAll("%PREFIX%", this.properties.getPluginPrefix()));
                return;
            }
            if (this.properties.getAfkCommandDelay() != -1) {
                if (this.playerNameWithAFKDelay.contains(playerCommandPreprocessEvent.getPlayer().getName())) {
                    player.sendMessage(this.messages.getAfkDelayMessage().replaceAll("%PREFIX%", this.properties.getPluginPrefix()));
                    return;
                }
                this.playerNameWithAFKDelay.add(playerCommandPreprocessEvent.getPlayer().getName());
                this.removePlayerFromList(playerCommandPreprocessEvent.getPlayer().getName());
            }
            final AFKPlayer afkPlayer = this.playerController.getAFKPlayer(player);
            if (afkPlayer.isPlayerAFKByCommand()) {
                afkPlayer.setPlayerAFKByCommand(false);
                if (!this.messages.getPlayerReturnFromAFK().equalsIgnoreCase("none")) {
                    afkPlayer.getPlayer().sendMessage(this.messages.getPlayerReturnFromAFK().replaceAll("%PREFIX%", this.properties.getPluginPrefix()));
                }
                if (!this.messages.getPlayerReturnFromAFKBroadcast().equalsIgnoreCase("none")) {
                    final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
                    while (iterator.hasNext()) {
                        ((Player)iterator.next()).sendMessage(this.messages.getPlayerReturnFromAFKBroadcast().replaceAll("%PREFIX%", this.properties.getPluginPrefix()).replaceAll("%PLAYER%", player.getName()));
                    }
                }
                return;
            }
            afkPlayer.setPlayerAFKByCommand(true);
            if (!this.messages.getPlayerGoAFK().equalsIgnoreCase("none")) {
                afkPlayer.getPlayer().sendMessage(this.messages.getPlayerGoAFK().replaceAll("%PREFIX%", this.properties.getPluginPrefix()));
            }
            if (!this.messages.getPlayerGoAFKBroadcast().equalsIgnoreCase("none")) {
                final Iterator iterator2 = Bukkit.getOnlinePlayers().iterator();
                while (iterator2.hasNext()) {
                    ((Player)iterator2.next()).sendMessage(this.messages.getPlayerGoAFKBroadcast().replaceAll("%PREFIX%", this.properties.getPluginPrefix()).replaceAll("%PLAYER%", player.getName()));
                }
            }
        }
        else if (this.properties.getTargetPlayerAFKMessages().size() >= 1) {
            final String[] split = playerCommandPreprocessEvent.getMessage().split(" ");
            if (split.length >= 2) {
                final Iterator<String> iterator3 = this.properties.getTargetPlayerAFKMessages().iterator();
                while (iterator3.hasNext()) {
                    if (iterator3.next().equalsIgnoreCase(split[0])) {
                        final String anotherString = split[1];
                        Player player2 = null;
                        for (final Player player3 : Bukkit.getOnlinePlayers()) {
                            if (player3.getName().equalsIgnoreCase(anotherString)) {
                                player2 = player3;
                                break;
                            }
                        }
                        if (player2 == null || !player2.isOnline()) {
                            continue;
                        }
                        final AFKPlayer afkPlayer2 = this.playerController.getAFKPlayer(player2);
                        if (afkPlayer2 == null || (!afkPlayer2.isPlayerAFKByCommand() && (this.properties.getSecondsUntilAfk() == -1 || afkPlayer2.getSecondsAFK() <= this.properties.getSecondsUntilAfk()))) {
                            continue;
                        }
                        Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                if (playerCommandPreprocessEvent.getPlayer().isOnline()) {
                                    playerCommandPreprocessEvent.getPlayer().sendMessage(AFKCommandListener.this.messages.getTargetPlayerIsAFK().replaceAll("%PREFIX%", AFKCommandListener.this.properties.getPluginPrefix()).replaceAll("%TARGET_PLAYER%", player2.getName()));
                                }
                            }
                        }, 3L);
                    }
                }
            }
        }
    }
    
    private void removePlayerFromList(final String s) {
        Bukkit.getScheduler().runTaskLater((Plugin)JetsAntiAFKPro.getInstance(), (Runnable)new Runnable() {
            @Override
            public void run() {
                AFKCommandListener.this.playerNameWithAFKDelay.remove(s);
            }
        }, JetsAntiAFKPro.getInstance().getProperties().getAfkCommandDelay() * 20L);
    }
}
