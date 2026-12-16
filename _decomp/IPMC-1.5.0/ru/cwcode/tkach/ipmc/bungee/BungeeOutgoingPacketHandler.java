// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.bungee;

import ru.cwcode.tkach.ipmc.Packet;
import ru.cwcode.tkach.ipmc.bungee.wrapper.ServerConnection;
import ru.cwcode.tkach.ipmc.OutgoingPacketHandler;

public class BungeeOutgoingPacketHandler extends OutgoingPacketHandler<ServerConnection, Packet, IPMC>
{
    public BungeeOutgoingPacketHandler(final IPMC source) {
        super(source);
    }
    
    @Override
    public void send(final Packet packet, final ServerConnection serverConnection) {
        serverConnection.getServer().sendData(packet.channel(), packet.asByteArray());
    }
}
