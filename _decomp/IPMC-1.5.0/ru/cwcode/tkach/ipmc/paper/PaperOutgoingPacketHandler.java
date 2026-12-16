// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.paper;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.ipmc.Packet;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.ipmc.OutgoingPacketHandler;

public class PaperOutgoingPacketHandler extends OutgoingPacketHandler<Player, Packet, JavaPlugin>
{
    public PaperOutgoingPacketHandler(final JavaPlugin source) {
        super(source);
    }
    
    @Override
    public void register(final String channel, final Class<? extends Packet> packetClass) {
        if (this.isRegistered(channel)) {
            return;
        }
        super.register(channel, packetClass);
        Bukkit.getMessenger().registerOutgoingPluginChannel((Plugin)this.source, channel);
    }
    
    @Override
    public void unregister(final String channel) {
        super.unregister(channel);
        Bukkit.getMessenger().unregisterOutgoingPluginChannel((Plugin)this.source, channel);
    }
    
    @Override
    public void send(final Packet packet, final Player connection) {
        connection.sendPluginMessage((Plugin)this.source, packet.channel(), packet.asByteArray());
    }
}
