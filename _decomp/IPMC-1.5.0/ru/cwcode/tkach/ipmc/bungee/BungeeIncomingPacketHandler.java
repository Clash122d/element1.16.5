// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.bungee;

import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PluginMessageEvent;
import java.util.function.BiConsumer;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.plugin.Listener;
import ru.cwcode.tkach.ipmc.Packet;
import ru.cwcode.tkach.ipmc.bungee.wrapper.ServerConnection;
import ru.cwcode.tkach.ipmc.IncomingPacketHandler;

public class BungeeIncomingPacketHandler extends IncomingPacketHandler<ServerConnection, Packet, IPMC> implements Listener
{
    public BungeeIncomingPacketHandler(final IPMC plugin) {
        super(plugin);
        plugin.getProxy().getPluginManager().registerListener((Plugin)plugin, (Listener)this);
    }
    
    @Override
    public void register(final String channel, final Class<Packet> packetClass, final BiConsumer<ServerConnection, Packet> onReceive) {
        if (this.isRegistered(channel)) {
            return;
        }
        super.register(channel, packetClass, onReceive);
        ((IPMC)this.plugin).getProxy().registerChannel(channel);
    }
    
    @EventHandler
    public void onPluginMessage(final PluginMessageEvent event) {
        if (!(event.getSender() instanceof Server)) {
            return;
        }
        if (!(event.getReceiver() instanceof ProxiedPlayer)) {
            return;
        }
        final Server server = (Server)event.getSender();
        final ProxiedPlayer player = (ProxiedPlayer)event.getReceiver();
        final String channel = event.getTag();
        final ServerConnection serverConnection = new ServerConnection(server, player);
        ((IncomingPacketHandler<ServerConnection, T, S>)this).receive(serverConnection, channel, event.getData());
    }
}
