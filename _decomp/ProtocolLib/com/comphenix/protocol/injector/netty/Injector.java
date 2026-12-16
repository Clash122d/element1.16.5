// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty;

import org.bukkit.entity.Player;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.NetworkMarker;
import java.net.SocketAddress;

public interface Injector
{
    SocketAddress getAddress();
    
    int getProtocolVersion();
    
    void inject();
    
    void close();
    
    void sendClientboundPacket(final Object p0, final NetworkMarker p1, final boolean p2);
    
    void readServerboundPacket(final Object p0);
    
    void sendWirePacket(final WirePacket p0);
    
    void disconnect(final String p0);
    
    PacketType.Protocol getCurrentProtocol(final PacketType.Sender p0);
    
    Player getPlayer();
    
    void setPlayer(final Player p0);
    
    boolean isConnected();
    
    boolean isInjected();
    
    boolean isClosed();
}
