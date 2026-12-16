// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.velocity;

import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.google.inject.Inject;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import java.util.HashMap;
import ru.cwcode.tkach.ipmc.Packet;
import com.velocitypowered.api.proxy.ServerConnection;
import ru.cwcode.tkach.ipmc.PacketManager;
import com.velocitypowered.api.plugin.Plugin;

@Plugin(id = "ipmc", name = "IPMC", version = "1.5.0")
public class IPMC
{
    protected static PacketManager<ServerConnection, Packet, IPMC, IPMC, VelocityIncomingPacketHandler, VelocityOutgoingPacketHandler> packetManager;
    HashMap<String, ChannelIdentifier> identifiers;
    HashMap<ChannelIdentifier, String> identifiersRev;
    @Inject
    ProxyServer server;
    
    public IPMC() {
        this.identifiers = new HashMap<String, ChannelIdentifier>();
        this.identifiersRev = new HashMap<ChannelIdentifier, String>();
    }
    
    public static PacketManager<ServerConnection, Packet, IPMC, IPMC, VelocityIncomingPacketHandler, VelocityOutgoingPacketHandler> packetManager() {
        return IPMC.packetManager;
    }
    
    @Subscribe
    public void onProxyInitialize(final ProxyInitializeEvent event) {
        IPMC.packetManager = new PacketManager<ServerConnection, Packet, IPMC, IPMC, VelocityIncomingPacketHandler, VelocityOutgoingPacketHandler>(new VelocityIncomingPacketHandler(this), new VelocityOutgoingPacketHandler(this));
    }
    
    public void registerIdentifier(final String channel, final MinecraftChannelIdentifier channelInst) {
        this.identifiersRev.put((ChannelIdentifier)channelInst, channel);
        this.identifiers.put(channel, (ChannelIdentifier)channelInst);
    }
}
