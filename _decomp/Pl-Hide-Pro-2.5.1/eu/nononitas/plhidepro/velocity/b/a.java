// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.b;

import io.netty.buffer.Unpooled;
import eu.nononitas.plhidepro.PlHidePro;
import com.velocitypowered.api.proxy.ServerConnection;
import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import com.velocitypowered.api.proxy.Player;
import dev.simplix.protocolize.api.listener.PacketSendEvent;
import dev.simplix.protocolize.api.listener.PacketReceiveEvent;
import dev.simplix.protocolize.api.Direction;
import com.velocitypowered.proxy.protocol.packet.PluginMessage;
import dev.simplix.protocolize.api.listener.AbstractPacketListener;

public class a extends AbstractPacketListener<PluginMessage>
{
    public a() {
        super((Class)PluginMessage.class, Direction.UPSTREAM, 1);
    }
    
    public void packetReceive(final PacketReceiveEvent<PluginMessage> packetReceiveEvent) {
    }
    
    public void packetSend(final PacketSendEvent<PluginMessage> packetSendEvent) {
        final String channel = ((PluginMessage)packetSendEvent.packet()).getChannel();
        final Player player = (Player)packetSendEvent.player().handle();
        if (PlHideProVelocity.e().getNode(new Object[] { "replace-f3-server-brand" }).getBoolean() && channel.equals((player.getProtocolVersion().getProtocol() < 393) ? "MC|Brand" : "minecraft:brand")) {
            packetSendEvent.packet((Object)a(player, player.getCurrentServer().isPresent() ? ((ServerConnection)player.getCurrentServer().get()).getServerInfo().getName() : null));
        }
    }
    
    public static PluginMessage a(final Player player, final String replacement) {
        final String s = (player.getProtocolVersion().getProtocol() < 393) ? "MC|Brand" : "minecraft:brand";
        String s2 = PlHideProVelocity.e().getNode(new Object[] { "f3-server-brand" }).getString();
        if (s2 == null) {
            s2 = "";
        }
        if (replacement != null) {
            s2 = s2.replace("%server%", replacement);
        }
        return new PluginMessage(s, Unpooled.wrappedBuffer(eu.nononitas.plhidepro.c.a.a(PlHidePro.a(s2) + "§r")));
    }
}
