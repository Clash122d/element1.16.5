// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.commands;

import java.util.Iterator;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.entity.Player;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import me.jet315.antiafkpro.properties.Messages;
import me.jet315.antiafkpro.manager.PlayerController;

public class InfoPlayerCommand extends CommandExecutor
{
    private PlayerController playerController;
    private Messages messages;
    private boolean isPlaceHoldersEnabled;
    
    public InfoPlayerCommand(final PlayerController playerController, final Messages messages) {
        this.isPlaceHoldersEnabled = false;
        this.playerController = playerController;
        this.messages = messages;
        this.setCommand("info");
        this.setPermission("jetsantiafkpro.admin.info");
        this.setLength(2);
        this.setBoth();
        this.setUsage("/playtime info <player>");
    }
    
    @Override
    public void execute(final CommandSender commandSender, final String[] array) {
        final Player player = Bukkit.getPlayer(array[1]);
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
        commandSender.sendMessage(this.messages.getTargetPlayerMustBeOnline().replaceAll("%PREFIX%", JetsAntiAFKPro.getInstance().getProperties().getPluginPrefix()));
    }
    
    public void sendMessage(final CommandSender commandSender, final int[] array, final AFKPlayer afkPlayer, final String s, final String s2) {
        final String value = String.valueOf(array[0]);
        final String value2 = String.valueOf(array[1]);
        final String value3 = String.valueOf(array[2]);
        final String value4 = String.valueOf(array[3]);
        String.valueOf(afkPlayer.getSecondsPlayed());
        final int[] sessionPlaytime = afkPlayer.getSessionPlaytime(true);
        final Iterator<String> iterator = this.messages.getPlaytime_info().iterator();
        while (iterator.hasNext()) {
            commandSender.sendMessage(iterator.next().replaceAll("%TARGET%", afkPlayer.getPlayer().getName()).replaceAll("%TIME_PLAYED_DAYS%", value).replaceAll("%TIME_PLAYED_HOURS%", value2).replaceAll("%TIME_PLAYED_MINUTES%", value3).replaceAll("%TIME_PLAYED_SECONDS%", value4).replaceAll("%TIME_PLAYED_DAYS_CURRENT%", String.valueOf(sessionPlaytime[0])).replaceAll("%TIME_PLAYED_HOURS_CURRENT%", String.valueOf(sessionPlaytime[1])).replaceAll("%TIME_PLAYED_MINUTES_CURRENT%", String.valueOf(sessionPlaytime[2])).replaceAll("%TIME_PLAYED_SECONDS_CURRENT%", String.valueOf(sessionPlaytime[3])).replaceAll("%TARGET_AFK_TIME%", String.valueOf(afkPlayer.getSecondsAFK())));
        }
    }
}
