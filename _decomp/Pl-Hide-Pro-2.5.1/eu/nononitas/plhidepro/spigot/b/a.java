// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.b;

import org.bukkit.event.EventHandler;
import java.util.List;
import eu.nononitas.plhidepro.api.group.Group;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import org.bukkit.entity.Player;
import eu.nononitas.plhidepro.api.event.Event;
import eu.nononitas.plhidepro.api.PlHideAPI;
import eu.nononitas.plhidepro.api.event.PlayerExecuteCommandEvent;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.Listener;

public class a implements Listener
{
    @EventHandler(ignoreCancelled = true)
    public void a(final PlayerCommandPreprocessEvent playerCommandPreprocessEvent) {
        if (PlHideProSpigot.a()) {
            return;
        }
        final Player player = playerCommandPreprocessEvent.getPlayer();
        final String[] split = playerCommandPreprocessEvent.getMessage().split(" ");
        if (split[0].equalsIgnoreCase("/pl") || split[0].equalsIgnoreCase("/bukkit:pl") || split[0].equalsIgnoreCase("/plugins") || split[0].equalsIgnoreCase("/bukkit:plugins")) {
            if (!player.hasPermission("plhide.bypass.pl-message")) {
                final String a = PlHideProSpigot.a("/pl-message");
                if (!a.equals("none")) {
                    player.sendMessage(a);
                }
                playerCommandPreprocessEvent.setCancelled(true);
            }
        }
        else {
            if (!PlHidePro.a().isRegistered(player)) {
                playerCommandPreprocessEvent.setCancelled(true);
                PlHideProSpigot.e().getLogger().warning(String.format("Received a command execution request from %s even though he is not registered. Aborting execution", player.getName()));
                return;
            }
            final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(player);
            final Group group = plHidePlayer.getGroup();
            final List<String> groupNames = group.getGroupNames();
            if (!groupNames.isEmpty()) {
                String a2 = PlHideProSpigot.a("groups." + groupNames.get(0) + ".blocked-command-message");
                if (a2 == null) {
                    PlHideProSpigot.e().getLogger().severe("The option blocked-command-message is missing for the group " + group.getGroupNames().get(0) + ". Using default message");
                    a2 = "Unknown command. Type \"/help\" for help.";
                }
                final String replaceFirst = playerCommandPreprocessEvent.getMessage().replaceFirst("/", "");
                final PlayerExecuteCommandEvent playerExecuteCommandEvent = new PlayerExecuteCommandEvent(plHidePlayer, replaceFirst, new eu.nononitas.plhidepro.b.a(plHidePlayer, replaceFirst).a(), a2.replace("%player%", player.getName()).replace("%player_displayname%", player.getDisplayName()));
                PlHideAPI.getEventManager().executeEvent(playerExecuteCommandEvent);
                if (playerExecuteCommandEvent.isBlocked()) {
                    final String blockedMessage = playerExecuteCommandEvent.getBlockedMessage();
                    if (!blockedMessage.equals("none")) {
                        player.sendMessage(blockedMessage);
                    }
                    playerCommandPreprocessEvent.setCancelled(true);
                    PlHidePro.b().a("Command: " + playerExecuteCommandEvent.getCommand() + " was blocked for " + playerCommandPreprocessEvent.getPlayer().getName() + " | Groupmode: " + plHidePlayer.getGroupModeCommands());
                }
            }
        }
    }
}
