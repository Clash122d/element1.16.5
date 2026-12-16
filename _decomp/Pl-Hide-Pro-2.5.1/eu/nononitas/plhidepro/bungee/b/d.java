// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.b;

import eu.nononitas.plhidepro.c.a;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.plugin.Plugin;
import java.util.concurrent.TimeUnit;
import dev.simplix.protocolize.api.Protocolize;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.scheduler.ScheduledTask;
import java.util.concurrent.atomic.AtomicReference;
import eu.nononitas.plhidepro.bungee.PlHideProBungee;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import dev.simplix.protocolize.api.listener.PacketSendEvent;
import dev.simplix.protocolize.api.listener.PacketReceiveEvent;
import dev.simplix.protocolize.api.Direction;
import net.md_5.bungee.protocol.packet.PluginMessage;
import dev.simplix.protocolize.api.listener.AbstractPacketListener;

public class d extends AbstractPacketListener<PluginMessage>
{
    public d() {
        super((Class)PluginMessage.class, Direction.UPSTREAM, 1);
    }
    
    public void packetReceive(final PacketReceiveEvent<PluginMessage> packetReceiveEvent) {
    }
    
    public void packetSend(final PacketSendEvent<PluginMessage> packetSendEvent) {
        final PluginMessage pluginMessage = (PluginMessage)packetSendEvent.packet();
        final ProxiedPlayer proxiedPlayer = (ProxiedPlayer)packetSendEvent.player().handle();
        final String a = PlHideProBungee.f().a(proxiedPlayer);
        if (pluginMessage.getTag().equals(a)) {
            if (!PlHideProBungee.c().getBoolean("replace-f3-server-brand")) {
                return;
            }
            if (proxiedPlayer.getServer() == null) {
                packetSendEvent.cancelled(true);
                this.a(proxiedPlayer, a);
                return;
            }
            packetSendEvent.packet((Object)this.b(proxiedPlayer, a));
        }
    }
    
    private void a(final ProxiedPlayer proxiedPlayer, final String s) {
        new AtomicReference<ScheduledTask>().set(ProxyServer.getInstance().getScheduler().schedule((Plugin)PlHideProBungee.f(), () -> {
            if (!proxiedPlayer2.isConnected()) {
                if (atomicReference.get() != null) {
                    atomicReference.get().cancel();
                }
            }
            else if (proxiedPlayer2.getServer() != null) {
                Protocolize.playerProvider().player(proxiedPlayer2.getUniqueId()).sendPacket((Object)this.b(proxiedPlayer2, s2));
                atomicReference.get().cancel();
            }
        }, 100L, 100L, TimeUnit.MILLISECONDS));
    }
    
    private PluginMessage b(final ProxiedPlayer proxiedPlayer, final String s) {
        return new PluginMessage(s, a.a(PlHideProBungee.a("f3-server-brand").replace("%server%", proxiedPlayer.getServer().getInfo().getName()) + ChatColor.RESET), true);
    }
}
