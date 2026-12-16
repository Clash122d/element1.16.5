// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.commands;

import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import me.jet315.antiafkpro.properties.Messages;
import me.jet315.antiafkpro.manager.PlayerController;

public class PlayTimeAddCommand extends CommandExecutor
{
    private PlayerController playerController;
    private Messages messages;
    private boolean isPlaceHoldersEnabled;
    
    public PlayTimeAddCommand(final PlayerController playerController, final Messages messages) {
        this.isPlaceHoldersEnabled = false;
        this.playerController = playerController;
        this.messages = messages;
        this.setCommand("add");
        this.setPermission("jetsantiafkpro.admin.add");
        this.setLength(3);
        this.setBoth();
        this.setUsage("/playtime add 1d 5h 2m 3s <player>");
    }
    
    @Override
    public void execute(final CommandSender commandSender, final String[] array) {
        final String s = array[array.length - 1];
        final Player player = Bukkit.getPlayer(s);
        if (player == null || !player.isOnline()) {
            commandSender.sendMessage(this.messages.getTargetPlayerMustBeOnline().replaceAll("%PREFIX%", JetsAntiAFKPro.getInstance().getProperties().getPluginPrefix()));
            return;
        }
        final AFKPlayer afkPlayer = this.playerController.getAFKPlayer(player);
        if (afkPlayer != null) {
            final int secondsToAdd = this.secondsToAdd(array, s);
            afkPlayer.setSecondsPlayed(afkPlayer.getSecondsPlayed() + secondsToAdd);
            commandSender.sendMessage(ChatColor.GREEN + "Added " + secondsToAdd + " seconds to " + player.getName() + " playtime");
            return;
        }
        commandSender.sendMessage(this.messages.getFailedToLoadStats());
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
