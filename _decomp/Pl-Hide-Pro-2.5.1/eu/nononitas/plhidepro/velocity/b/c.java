// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.b;

import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.event.PostOrder;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.proxy.Player;
import dev.simplix.protocolize.api.Protocolize;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import com.mojang.brigadier.tree.RootCommandNode;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.velocity.a.a;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import com.velocitypowered.api.event.player.ServerConnectedEvent;

public class c
{
    @Subscribe(order = PostOrder.LAST)
    public void a(final ServerConnectedEvent serverConnectedEvent) {
        final Player player = serverConnectedEvent.getPlayer();
        PlHideProVelocity.h().m().put(player.getUniqueId(), serverConnectedEvent.getServer().getServerInfo().getName());
        final eu.nononitas.plhidepro.a.a a = PlHidePro.a();
        a a2;
        if (!a.isRegistered(player)) {
            a2 = new a(player);
            a.a((PlHidePlayer)a2);
        }
        else {
            a2 = (a)a.getPlHidePlayer(player);
            a2.a((RootCommandNode<?>)null);
            a2.updateGroup();
        }
        PlHidePro.b().a("Registered player:" + player.getUsername() + " \nServer " + serverConnectedEvent.getServer().getServerInfo().getName() + " \nGroup " + a2.getGroup().getGroupNames() + " \nGroup mode commands " + a2.getGroupModeCommands() + " \nGroup mode tabcomplete " + a2.getGroupModeTabcomplete() + " \nInherited groups " + a2.getGroup().getInheritedGroups() + " \nUnblock pl-named-commands execution " + a2.unblockPluginNamedCommandsExecution() + " \nUnblock pl-named-commands tabcomplete " + a2.unblockPluginNamedCommandsTabcomplete());
        if (PlHideProVelocity.e().getNode(new Object[] { "update-notify" }).getBoolean() && player.hasPermission("plhide.reload")) {
            PlHideProVelocity.b().getScheduler().buildTask((Object)PlHideProVelocity.h(), () -> eu.nononitas.plhidepro.c.c.a(false).forEach(s -> player2.sendMessage((Component)LegacyComponentSerializer.legacyAmpersand().deserialize(s)))).schedule();
        }
        if (PlHideProVelocity.e().getNode(new Object[] { "replace-f3-server-brand" }).getBoolean()) {
            Protocolize.playerProvider().player(serverConnectedEvent.getPlayer().getUniqueId()).sendPacket((Object)eu.nononitas.plhidepro.velocity.b.a.a(player, serverConnectedEvent.getServer().getServerInfo().getName()));
        }
    }
    
    @Subscribe
    public void a(final DisconnectEvent disconnectEvent) {
        final Player player = disconnectEvent.getPlayer();
        PlHidePro.a().a(player);
        PlHideProVelocity.h().m().remove(player.getUniqueId());
        d.a.remove(player.getUniqueId());
        PlHidePro.b().a("Unregistered player: " + player.getUsername());
    }
}
