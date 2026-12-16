// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.commands;

import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.entity.Player;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.Plugin;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import me.jet315.antiafkpro.manager.PlayerController;
import me.jet315.antiafkpro.properties.Messages;
import me.jet315.antiafkpro.database.DataController;
import me.jet315.antiafkpro.JetsAntiAFKPro;

public class SetPlayTimeCommand extends CommandExecutor
{
    private JetsAntiAFKPro instance;
    private DataController database;
    private Messages messages;
    private PlayerController playerController;
    
    public SetPlayTimeCommand(final JetsAntiAFKPro instance, final PlayerController playerController, final DataController database, final Messages messages) {
        this.playerController = playerController;
        this.instance = instance;
        this.database = database;
        this.messages = messages;
        this.setCommand("set");
        this.setPermission("jetsantiafkpro.admin.setplaytime");
        this.setLength(3);
        this.setBoth();
        this.setUsage("/playtime set <player> 5d 5h 3m 2s");
    }
    
    @Override
    public void execute(final CommandSender commandSender, final String[] array) {
        final String s = array[1];
        final Player player = Bukkit.getPlayer(s);
        final int secondsToAdd = this.secondsToAdd(array, s);
        if (secondsToAdd <= 0) {
            commandSender.sendMessage(ChatColor.RED + "Cannot have a value less than 0 - Value given: " + array[2]);
            return;
        }
        if (player != null && player.isOnline()) {
            final AFKPlayer afkPlayer = this.playerController.getAFKPlayer(player);
            if (afkPlayer != null) {
                afkPlayer.setSecondsPlayed(secondsToAdd);
                commandSender.sendMessage(ChatColor.GREEN + "The player " + afkPlayer.getPlayer().getName() + " playtime is now " + secondsToAdd + " seconds.");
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
                    SetPlayTimeCommand.this.database.getDatabase().queryVoid("REPLACE INTO player_afk_data (uuid,playtime) VALUES('" + offlinePlayer.getUniqueId().toString() + "','" + secondsToAdd + "');");
                    commandSender.sendMessage(ChatColor.GREEN + "The player " + array[1] + " playtime is now " + array[2] + " seconds.");
                }
                else {
                    Bukkit.getScheduler().runTask((Plugin)SetPlayTimeCommand.this.instance, (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            commandSender.sendMessage(SetPlayTimeCommand.this.messages.getFailedToLoadStats());
                        }
                    });
                }
            }
        });
    }
    
    private int secondsToAdd(final String[] array, final String anotherString) {
        int n = 0;
        for (final String s : array) {
            if (!s.equalsIgnoreCase("add")) {
                if (!s.equalsIgnoreCase("set")) {
                    if (!s.equalsIgnoreCase(anotherString)) {
                        if (s.contains("d")) {
                            n += Integer.parseInt(s.replaceAll("d", "")) * 86400;
                        }
                        else if (s.contains("h")) {
                            n += Integer.parseInt(s.replaceAll("h", "")) * 3600;
                        }
                        else if (s.contains("m")) {
                            n += Integer.parseInt(s.replaceAll("m", "")) * 60;
                        }
                        else if (s.contains("s")) {
                            n += Integer.parseInt(s.replaceAll("s", ""));
                        }
                    }
                }
            }
        }
        return n;
    }
}
