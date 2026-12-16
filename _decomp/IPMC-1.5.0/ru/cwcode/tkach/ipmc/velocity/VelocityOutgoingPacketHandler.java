// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.velocity;

import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import ru.cwcode.tkach.ipmc.Packet;
import com.velocitypowered.api.proxy.ServerConnection;
import ru.cwcode.tkach.ipmc.OutgoingPacketHandler;

public class VelocityOutgoingPacketHandler extends OutgoingPacketHandler<ServerConnection, Packet, IPMC>
{
    public VelocityOutgoingPacketHandler(final IPMC source) {
        super(source);
    }
    
    @Override
    public void send(final Packet packet, final ServerConnection connection) {
        connection.sendPluginMessage((ChannelIdentifier)MinecraftChannelIdentifier.from(packet.channel()), packet.asByteArray());
    }
}
