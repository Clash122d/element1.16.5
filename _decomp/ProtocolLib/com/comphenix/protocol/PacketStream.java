// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol;

import com.comphenix.protocol.injector.netty.WirePacket;
import com.comphenix.protocol.events.NetworkMarker;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.entity.Player;

public interface PacketStream
{
    void sendServerPacket(final Player p0, final PacketContainer p1);
    
    void sendServerPacket(final Player p0, final PacketContainer p1, final boolean p2);
    
    void sendServerPacket(final Player p0, final PacketContainer p1, final NetworkMarker p2, final boolean p3);
    
    void sendWirePacket(final Player p0, final int p1, final byte[] p2);
    
    void sendWirePacket(final Player p0, final WirePacket p1);
    
    void receiveClientPacket(final Player p0, final PacketContainer p1);
    
    void receiveClientPacket(final Player p0, final PacketContainer p1, final boolean p2);
    
    void receiveClientPacket(final Player p0, final PacketContainer p1, final NetworkMarker p2, final boolean p3);
}
