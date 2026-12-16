// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.paper;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.function.BiConsumer;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.ipmc.Packet;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.ipmc.IncomingPacketHandler;

public class PaperIncomingPacketHandler extends IncomingPacketHandler<Player, Packet, JavaPlugin>
{
    public PaperIncomingPacketHandler(final JavaPlugin plugin) {
        super(plugin);
    }
    
    @Override
    public void register(final String channel, final Class<Packet> packetClass, final BiConsumer<Player, Packet> onReceive) {
        if (this.isRegistered(channel)) {
            return;
        }
        super.register(channel, packetClass, onReceive);
        Bukkit.getMessenger().registerIncomingPluginChannel((Plugin)this.plugin, channel, this::receive);
    }
    
    protected void receive(final String channel, final Player player, final byte[] packet) {
        ((IncomingPacketHandler<Player, T, S>)this).receive(player, channel, packet);
    }
}
