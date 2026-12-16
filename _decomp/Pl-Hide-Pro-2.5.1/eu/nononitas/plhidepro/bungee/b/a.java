// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.b;

import net.md_5.bungee.event.EventHandler;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.api.event.Event;
import eu.nononitas.plhidepro.api.PlHideAPI;
import eu.nononitas.plhidepro.api.event.PlayerExecuteCommandEvent;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.bungee.PlHideProBungee;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ChatEvent;
import net.md_5.bungee.api.plugin.Listener;

public class a implements Listener
{
    @EventHandler(priority = 64)
    public void a(final ChatEvent chatEvent) {
        if (chatEvent.isCancelled()) {
            return;
        }
        if (chatEvent.getSender() instanceof ProxiedPlayer) {
            if (!chatEvent.getMessage().startsWith("/")) {
                return;
            }
            final ProxiedPlayer proxiedPlayer = (ProxiedPlayer)chatEvent.getSender();
            final String[] split = chatEvent.getMessage().split(" ");
            if (split[0].equalsIgnoreCase("/pl") || split[0].equalsIgnoreCase("/bukkit:pl") || split[0].equalsIgnoreCase("/plugins") || split[0].equalsIgnoreCase("/bukkit:plugins")) {
                if (!proxiedPlayer.hasPermission("plhide.bypass.pl-message")) {
                    final String a = PlHideProBungee.a("/pl-message");
                    if (!a.equals("none")) {
                        proxiedPlayer.sendMessage(a);
                    }
                    chatEvent.setCancelled(true);
                }
            }
            else {
                if (!PlHidePro.a().isRegistered(proxiedPlayer)) {
                    chatEvent.setCancelled(true);
                    PlHideProBungee.f().getLogger().warning(String.format("Received a command execution request from %s even though he is not registered. Aborting execution", proxiedPlayer.getName()));
                    return;
                }
                final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(proxiedPlayer);
                final eu.nononitas.plhidepro.bungee.a.a a2 = (eu.nononitas.plhidepro.bungee.a.a)plHidePlayer.getGroup();
                if (a2.getGroupNames() != null) {
                    String a3 = PlHideProBungee.a("groups." + a2.getGroupNames().get(0) + ".blocked-command-message");
                    if (a3 == null) {
                        PlHideProBungee.f().getLogger().severe("The option blocked-command-message is missing for the group " + a2.getGroupNames().get(0) + ". Using default message");
                        a3 = "Unknown command. Type \"/help\" for help.";
                    }
                    final String replaceFirst = chatEvent.getMessage().replaceFirst("/", "");
                    final PlayerExecuteCommandEvent playerExecuteCommandEvent = new PlayerExecuteCommandEvent(plHidePlayer, replaceFirst, new eu.nononitas.plhidepro.b.a(plHidePlayer, replaceFirst).a(), a3.replace("%player%", proxiedPlayer.getName()).replace("%player_displayname%", proxiedPlayer.getDisplayName()));
                    PlHideAPI.getEventManager().executeEvent(playerExecuteCommandEvent);
                    final String blockedMessage = playerExecuteCommandEvent.getBlockedMessage();
                    if (playerExecuteCommandEvent.isBlocked()) {
                        if (!blockedMessage.equals("none")) {
                            proxiedPlayer.sendMessage(blockedMessage);
                        }
                        chatEvent.setCancelled(true);
                        PlHidePro.b().a("Command: " + playerExecuteCommandEvent.getCommand() + " was blocked for " + ((ProxiedPlayer)chatEvent.getSender()).getName() + " | Groupmode: " + plHidePlayer.getGroupModeCommands());
                    }
                }
            }
        }
    }
}
