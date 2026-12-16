// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.paper;

import ru.cwcode.tkach.ipmc.Packet;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.ipmc.PacketManager;
import org.bukkit.plugin.java.JavaPlugin;

public class IPMC extends JavaPlugin
{
    public static PacketManager<Player, Packet, JavaPlugin, JavaPlugin, PaperIncomingPacketHandler, PaperOutgoingPacketHandler> packetManager;
    
    public static PacketManager<Player, Packet, JavaPlugin, JavaPlugin, PaperIncomingPacketHandler, PaperOutgoingPacketHandler> packetManager() {
        return IPMC.packetManager;
    }
    
    public void onEnable() {
        super.onEnable();
        IPMC.packetManager = new PacketManager<Player, Packet, JavaPlugin, JavaPlugin, PaperIncomingPacketHandler, PaperOutgoingPacketHandler>(new PaperIncomingPacketHandler(this), new PaperOutgoingPacketHandler(this));
    }
}
