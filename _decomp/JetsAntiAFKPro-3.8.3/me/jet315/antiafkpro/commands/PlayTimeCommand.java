// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.commands;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.plugin.Plugin;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import org.bukkit.entity.Player;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.properties.Messages;
import me.jet315.antiafkpro.manager.PlayerController;
import me.jet315.antiafkpro.database.DataController;
import me.jet315.antiafkpro.JetsAntiAFKPro;

public class PlayTimeCommand extends CommandExecutor
{
    private JetsAntiAFKPro instance;
    private DataController database;
    private PlayerController playerController;
    private Messages messages;
    private Properties properties;
    private boolean isPlaceHoldersEnabled;
    
    public PlayTimeCommand(final JetsAntiAFKPro instance, final DataController database, final PlayerController playerController, final Messages messages, final Properties properties) {
        this.isPlaceHoldersEnabled = false;
        this.database = database;
        this.playerController = playerController;
        this.messages = messages;
        this.instance = instance;
        this.properties = properties;
        this.setCommand("playtime");
        this.setPermission("jetsantiafkpro.admin.playtimeother");
        this.setLength(2);
        this.setBoth();
        this.setUsage("/playtime playtime <player>");
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            this.isPlaceHoldersEnabled = true;
        }
    }
    
    @Override
    public void execute(final CommandSender commandSender, final String[] array) {
        final String s = array[1];
        final Player player = Bukkit.getPlayer(s);
        if (player != null && player.isOnline()) {
            final AFKPlayer afkPlayer = this.playerController.getAFKPlayer(player);
            if (afkPlayer != null) {
                this.sendMessage(commandSender, afkPlayer.getPlaytime(true), afkPlayer, null, player.getName());
            }
            else {
                commandSender.sendMessage(this.messages.getFailedToLoadStats());
            }
            return;
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(s);
                if (offlinePlayer != null && offlinePlayer.hasPlayedBefore()) {
                    final AFKPlayer afkPlayer = new AFKPlayer(null, null, PlayTimeCommand.this.database.getDatabase().queryPlayTime("SELECT * FROM player_afk_data WHERE uuid='" + offlinePlayer.getUniqueId().toString() + "';"));
                    Bukkit.getScheduler().runTask((Plugin)PlayTimeCommand.this.instance, (Runnable)new Runnable() {
                        final /* synthetic */ int[] val$playtime = afkPlayer.getPlaytime(true);
                        
                        @Override
                        public void run() {
                            PlayTimeCommand.this.sendMessage(commandSender, this.val$playtime, afkPlayer, null, offlinePlayer.getName());
                        }
                    });
                }
                else {
                    Bukkit.getScheduler().runTask((Plugin)PlayTimeCommand.this.instance, (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            PlayTimeCommand.this.sendMessage(commandSender, null, null, PlayTimeCommand.this.messages.getFailedToLoadStats().replaceAll("%PREFIX%", PlayTimeCommand.this.properties.getPluginPrefix()), null);
                        }
                    });
                }
            }
        });
    }
    
    public void sendMessage(final CommandSender commandSender, final int[] array, final AFKPlayer afkPlayer, String s, final String s2) {
        if (this.isPlaceHoldersEnabled && commandSender instanceof Player && s != null) {
            s = PlaceholderAPI.setPlaceholders((Player)commandSender, s);
        }
        if (s != null) {
            commandSender.sendMessage(s);
            return;
        }
        final String value = String.valueOf(array[0]);
        final String value2 = String.valueOf(array[1]);
        final String value3 = String.valueOf(array[2]);
        final String value4 = String.valueOf(array[3]);
        final String value5 = String.valueOf(afkPlayer.getSecondsPlayed());
        if (this.isPlaceHoldersEnabled && commandSender instanceof Player) {
            s = PlaceholderAPI.setPlaceholders((Player)commandSender, this.messages.getPlaytimeOther().replace("%TARGET%", s2).replaceAll("%TIME_PLAYED_DAYS%", value).replaceAll("%TIME_PLAYED_HOURS%", value2).replaceAll("%TIME_PLAYED_MINUTES%", value3).replaceAll("%TIME_PLAYED_SECONDS%", value4).replaceAll("%TIME_PLAYED_SECONDS_UNFORMATTED%", value5).replaceAll("%TIME_AFK_SECONDS%", String.valueOf(afkPlayer.getSecondsAFK())));
        }
        else {
            s = this.messages.getPlaytimeOther().replace("%TARGET%", s2).replaceAll("%TIME_PLAYED_DAYS%", value).replaceAll("%TIME_PLAYED_HOURS%", value2).replaceAll("%TIME_PLAYED_MINUTES%", value3).replaceAll("%TIME_PLAYED_SECONDS%", value4).replaceAll("%TIME_PLAYED_SECONDS_UNFORMATTED%", value5).replaceAll("%TIME_AFK_SECONDS%", String.valueOf(afkPlayer.getSecondsAFK()));
        }
        commandSender.sendMessage(s);
    }
}
