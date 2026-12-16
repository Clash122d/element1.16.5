// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.b;

import net.kyori.adventure.text.TextComponent;
import eu.nononitas.plhidepro.api.event.Event;
import eu.nononitas.plhidepro.api.PlHideAPI;
import eu.nononitas.plhidepro.api.event.PlayerExecuteCommandEvent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.Component;
import com.velocitypowered.api.event.command.CommandExecuteEvent;
import com.velocitypowered.api.event.PostOrder;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.proxy.Player;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.api.group.Group;
import com.mojang.brigadier.tree.RootCommandNode;
import eu.nononitas.plhidepro.velocity.a.a;
import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import eu.nononitas.plhidepro.PlHidePro;
import com.velocitypowered.api.event.command.PlayerAvailableCommandsEvent;

public class b
{
    @Subscribe(order = PostOrder.LATE)
    public void a(final PlayerAvailableCommandsEvent playerAvailableCommandsEvent) {
        final Player player = playerAvailableCommandsEvent.getPlayer();
        final RootCommandNode rootNode = playerAvailableCommandsEvent.getRootNode();
        if (!PlHidePro.a().isRegistered(player)) {
            rootNode.getChildren().clear();
            PlHideProVelocity.c().warn(String.format("Received a commands suggestion request from %s even though he is not registered. Aborting request", player.getUsername()));
            return;
        }
        final a a = (a)PlHidePro.a().getPlHidePlayer(player);
        if (a.a() == null || a.a().hashCode() != rootNode.hashCode()) {
            a.a(PlHidePro.a((RootCommandNode<?>)rootNode));
        }
        if (a.getGroup().getGroupNames() != null) {
            eu.nononitas.plhidepro.b.b.a(rootNode, a);
        }
    }
    
    @Subscribe(order = PostOrder.LATE)
    public void a(final CommandExecuteEvent commandExecuteEvent) {
        if (commandExecuteEvent.getCommandSource() instanceof Player) {
            final Player player = (Player)commandExecuteEvent.getCommandSource();
            if (!PlHidePro.a().isRegistered(player)) {
                commandExecuteEvent.setResult(CommandExecuteEvent.CommandResult.denied());
                PlHideProVelocity.c().warn(String.format("Received a command execution request from %s even though he is not registered. Aborting execution", player.getUsername()));
                return;
            }
            final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(player);
            final Group group = plHidePlayer.getGroup();
            final String[] split = commandExecuteEvent.getCommand().split(" ");
            if (split[0].equalsIgnoreCase("pl") || split[0].equalsIgnoreCase("bukkit:pl") || split[0].equalsIgnoreCase("plugins") || split[0].equalsIgnoreCase("bukkit:plugins")) {
                if (!player.hasPermission("plhide.bypass.pl-message")) {
                    final TextComponent a = PlHideProVelocity.f().a(new String[] { "/pl-message" });
                    if (a != null && !a.content().equals("none")) {
                        player.sendMessage((Component)a);
                    }
                    commandExecuteEvent.setResult(CommandExecuteEvent.CommandResult.denied());
                }
            }
            else if (!group.getGroupNames().isEmpty()) {
                TextComponent textComponent = PlHideProVelocity.f().a("groups", group.getGroupNames().get(0), "blocked-command-message");
                if (textComponent == null) {
                    PlHideProVelocity.c().error("The option blocked-command-message is missing for the group " + group.getGroupNames().get(0) + ". Using default message");
                    textComponent = LegacyComponentSerializer.legacyAmpersand().deserialize("Unknown command. Type \"/help\" for help.");
                }
                final boolean a2 = new eu.nononitas.plhidepro.b.a(plHidePlayer, commandExecuteEvent.getCommand()).a();
                final TextComponent content = textComponent.content(textComponent.content().replace("%player%", player.getUsername()).replace("%player_displayname%", player.getUsername()));
                final PlayerExecuteCommandEvent playerExecuteCommandEvent = new PlayerExecuteCommandEvent(plHidePlayer, commandExecuteEvent.getCommand(), a2, content.content());
                PlHideAPI.getEventManager().executeEvent(playerExecuteCommandEvent);
                final TextComponent content2 = content.content(playerExecuteCommandEvent.getBlockedMessage());
                if (playerExecuteCommandEvent.isBlocked()) {
                    if (!content2.content().equals("none")) {
                        player.sendMessage((Component)content2);
                    }
                    commandExecuteEvent.setResult(CommandExecuteEvent.CommandResult.denied());
                    PlHidePro.b().a("Command: " + playerExecuteCommandEvent.getCommand() + " was blocked for " + ((Player)commandExecuteEvent.getCommandSource()).getUsername() + " | Groupmode: " + plHidePlayer.getGroupModeCommands());
                }
            }
        }
    }
}
