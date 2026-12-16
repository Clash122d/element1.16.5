// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.bungee;

import ru.cwcode.tkach.ipmc.Packet;
import ru.cwcode.tkach.ipmc.bungee.wrapper.ServerConnection;
import ru.cwcode.tkach.ipmc.PacketManager;
import net.md_5.bungee.api.plugin.Plugin;

public class IPMC extends Plugin
{
    protected static PacketManager<ServerConnection, Packet, IPMC, IPMC, BungeeIncomingPacketHandler, BungeeOutgoingPacketHandler> packetManager;
    
    public static PacketManager<ServerConnection, Packet, IPMC, IPMC, BungeeIncomingPacketHandler, BungeeOutgoingPacketHandler> packetManager() {
        return IPMC.packetManager;
    }
    
    public void onEnable() {
        IPMC.packetManager = new PacketManager<ServerConnection, Packet, IPMC, IPMC, BungeeIncomingPacketHandler, BungeeOutgoingPacketHandler>(new BungeeIncomingPacketHandler(this), new BungeeOutgoingPacketHandler(this));
    }
}
