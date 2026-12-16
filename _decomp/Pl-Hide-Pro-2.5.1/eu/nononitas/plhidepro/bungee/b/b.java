// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.b;

import java.util.concurrent.ConcurrentHashMap;
import dev.simplix.protocolize.api.listener.PacketReceiveEvent;
import java.util.Iterator;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.bungee.c.e;
import com.mojang.brigadier.tree.RootCommandNode;
import eu.nononitas.plhidepro.PlHidePro;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.protocol.DefinedPacket;
import eu.nononitas.plhidepro.bungee.PlHideProBungee;
import net.md_5.bungee.api.ProxyServer;
import dev.simplix.protocolize.api.listener.PacketSendEvent;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.api.event.PostLoginEvent;
import dev.simplix.protocolize.api.Direction;
import java.util.UUID;
import java.util.Set;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.protocol.packet.Commands;
import dev.simplix.protocolize.api.listener.AbstractPacketListener;

public class b extends AbstractPacketListener<Commands> implements Listener
{
    private static final Set<UUID> a;
    
    public b() {
        super((Class)Commands.class, Direction.UPSTREAM, 2147483646);
    }
    
    @EventHandler
    public void a(final PostLoginEvent postLoginEvent) {
        if (!postLoginEvent.getPlayer().getPendingConnection().isLegacy()) {
            b.a.add(postLoginEvent.getPlayer().getUniqueId());
        }
    }
    
    public void packetSend(final PacketSendEvent<Commands> packetSendEvent) {
        final RootCommandNode root = ((Commands)packetSendEvent.packet()).getRoot();
        if (packetSendEvent.player() == null) {
            ProxyServer.getInstance().getScheduler().runAsync((Plugin)PlHideProBungee.f(), () -> {
                b.a.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    ProxyServer.getInstance().getPlayer((UUID)iterator.next());
                    final ProxiedPlayer proxiedPlayer2;
                    if (proxiedPlayer2 != null && proxiedPlayer2.getPendingConnection().isConnected()) {
                        proxiedPlayer2.getPendingConnection().unsafe().sendPacket((DefinedPacket)new Commands(rootCommandNode));
                    }
                    iterator.remove();
                }
                return;
            });
            packetSendEvent.cancelled(true);
            return;
        }
        final ProxiedPlayer proxiedPlayer = (ProxiedPlayer)packetSendEvent.player().handle();
        b.a.remove(proxiedPlayer.getUniqueId());
        if (!PlHidePro.a().isRegistered(proxiedPlayer)) {
            packetSendEvent.cancelled(true);
            PlHideProBungee.f().getLogger().warning(String.format("Received a commands suggestion request from %s even though he is not registered. Aborting request", proxiedPlayer.getName()));
            return;
        }
        final eu.nononitas.plhidepro.bungee.a.b b = (eu.nononitas.plhidepro.bungee.a.b)PlHidePro.a().getPlHidePlayer(proxiedPlayer);
        if (b.a() == null || b.a().hashCode() != root.hashCode()) {
            b.a(PlHidePro.a((RootCommandNode<?>)root));
        }
        if (e.b) {
            return;
        }
        eu.nononitas.plhidepro.b.b.a(root, b);
        ((Commands)packetSendEvent.packet()).setRoot(root);
    }
    
    public void packetReceive(final PacketReceiveEvent<Commands> packetReceiveEvent) {
    }
    
    static {
        a = ConcurrentHashMap.newKeySet();
    }
}
