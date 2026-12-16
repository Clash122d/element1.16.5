// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.b;

import java.util.Iterator;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import org.bukkit.entity.Player;
import com.mojang.brigadier.tree.RootCommandNode;
import eu.nononitas.plhidepro.PlHidePro;
import java.util.UUID;
import org.bukkit.Bukkit;
import com.comphenix.protocol.injector.temporary.TemporaryPlayer;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.PacketType;
import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import com.comphenix.protocol.events.PacketAdapter;

public class b extends PacketAdapter
{
    public b(final PlHideProSpigot plHideProSpigot, final PacketType packetType) {
        super((Plugin)plHideProSpigot, new PacketType[] { packetType });
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (PlHideProSpigot.a()) {
            return;
        }
        final Player player = packetEvent.getPlayer();
        if (player == null || player instanceof TemporaryPlayer) {
            Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)PlHideProSpigot.e(), () -> {
                d.a.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    Bukkit.getServer().getPlayer((UUID)iterator.next());
                    final Player player2;
                    if (player2 != null) {
                        player2.updateCommands();
                    }
                    iterator.remove();
                }
                return;
            }, 4L);
            packetEvent.setCancelled(true);
            return;
        }
        d.a.remove(player.getUniqueId());
        if (!PlHidePro.a().isRegistered(player)) {
            packetEvent.setCancelled(true);
            PlHideProSpigot.e().getLogger().warning(String.format("Received a commands suggestion request from %s even though he is not registered. Aborting request", player.getName()));
            return;
        }
        final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(player);
        final String name = Bukkit.getServer().getClass().getPackage().getName();
        if (name.substring(name.lastIndexOf("v")).startsWith("v1_19_R")) {
            new c().a(packetEvent, plHidePlayer);
        }
        else {
            final RootCommandNode rootCommandNode = (RootCommandNode)packetEvent.getPacket().getModifier().read(0);
            eu.nononitas.plhidepro.b.b.a(rootCommandNode, plHidePlayer);
            packetEvent.getPacket().getModifier().write(0, (Object)rootCommandNode);
        }
    }
}
