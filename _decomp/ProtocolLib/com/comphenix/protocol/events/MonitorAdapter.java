// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.events;

import java.util.logging.Logger;
import com.comphenix.protocol.PacketType;
import java.util.Collection;
import com.comphenix.protocol.injector.packet.PacketRegistry;
import org.bukkit.plugin.Plugin;

public abstract class MonitorAdapter implements PacketListener
{
    private final Plugin plugin;
    private final ListeningWhitelist sending;
    private final ListeningWhitelist receiving;
    
    public MonitorAdapter(final Plugin plugin, final ConnectionSide side) {
        this.plugin = plugin;
        this.sending = (side.isForServer() ? buildWhitelist(PacketRegistry.getServerPacketTypes()) : ListeningWhitelist.EMPTY_WHITELIST);
        this.receiving = (side.isForClient() ? buildWhitelist(PacketRegistry.getClientPacketTypes()) : ListeningWhitelist.EMPTY_WHITELIST);
    }
    
    @Deprecated
    public MonitorAdapter(final Plugin plugin, final ConnectionSide side, final Logger logger) {
        this(plugin, side);
    }
    
    private static ListeningWhitelist buildWhitelist(final Collection<PacketType> packetTypes) {
        return ListeningWhitelist.newBuilder().monitor().gamePhaseBoth().types(packetTypes).build();
    }
    
    @Override
    public ListeningWhitelist getSendingWhitelist() {
        return this.sending;
    }
    
    @Override
    public ListeningWhitelist getReceivingWhitelist() {
        return this.receiving;
    }
    
    @Override
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @Override
    public void onPacketSending(final PacketEvent event) {
    }
    
    @Override
    public void onPacketReceiving(final PacketEvent event) {
    }
}
