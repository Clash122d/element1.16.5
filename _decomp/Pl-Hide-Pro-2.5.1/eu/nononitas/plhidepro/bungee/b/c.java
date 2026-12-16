// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.b;

import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.event.EventHandler;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.a.a;
import com.mojang.brigadier.tree.RootCommandNode;
import eu.nononitas.plhidepro.bungee.a.b;
import eu.nononitas.plhidepro.PlHidePro;
import net.md_5.bungee.api.event.ServerSwitchEvent;
import net.md_5.bungee.api.plugin.Listener;

public class c implements Listener
{
    @EventHandler
    public void a(final ServerSwitchEvent serverSwitchEvent) {
        final a a = PlHidePro.a();
        PlHidePlayer plHidePlayer;
        if (!a.isRegistered(serverSwitchEvent.getPlayer())) {
            plHidePlayer = new b(serverSwitchEvent.getPlayer());
            a.a(plHidePlayer);
        }
        else {
            plHidePlayer = a.getPlHidePlayer(serverSwitchEvent.getPlayer());
            ((b)plHidePlayer).a(null);
            plHidePlayer.updateGroup();
        }
        PlHidePro.b().a("Registered player: " + serverSwitchEvent.getPlayer().getName() + " \nServer " + serverSwitchEvent.getPlayer().getServer().getInfo().getName() + " \nGroup " + plHidePlayer.getGroup().getGroupNames() + " \nGroup mode commands " + plHidePlayer.getGroupModeCommands() + " \nGroup mode tabcomplete " + plHidePlayer.getGroupModeTabcomplete() + " \nInherited groups " + plHidePlayer.getGroup().getInheritedGroups() + " \nUnblock pl-named-commands execution " + plHidePlayer.unblockPluginNamedCommandsExecution() + " \nUnblock pl-named-commands tabcomplete " + plHidePlayer.unblockPluginNamedCommandsTabcomplete());
    }
    
    @EventHandler
    public void a(final PlayerDisconnectEvent playerDisconnectEvent) {
        PlHidePro.a().a(playerDisconnectEvent.getPlayer());
        PlHidePro.b().a("Unregistered player: " + playerDisconnectEvent.getPlayer().getName());
    }
}
