// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.channel;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.injector.netty.WirePacket;
import com.comphenix.protocol.events.NetworkMarker;
import java.net.SocketAddress;
import org.bukkit.entity.Player;
import com.comphenix.protocol.injector.netty.Injector;

final class EmptyInjector implements Injector
{
    public static final Injector WITHOUT_PLAYER;
    private Player player;
    
    public EmptyInjector(final Player player) {
        this.player = player;
    }
    
    @Override
    public SocketAddress getAddress() {
        if (this.player != null) {
            return this.player.getAddress();
        }
        return null;
    }
    
    @Override
    public int getProtocolVersion() {
        return Integer.MIN_VALUE;
    }
    
    @Override
    public void inject() {
    }
    
    @Override
    public void close() {
    }
    
    @Override
    public void sendClientboundPacket(final Object packet, final NetworkMarker marker, final boolean filtered) {
    }
    
    @Override
    public void readServerboundPacket(final Object packet) {
    }
    
    @Override
    public void sendWirePacket(final WirePacket packet) {
    }
    
    @Override
    public void disconnect(final String message) {
    }
    
    @Override
    public PacketType.Protocol getCurrentProtocol(final PacketType.Sender sender) {
        return PacketType.Protocol.HANDSHAKING;
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public void setPlayer(final Player player) {
        this.player = player;
    }
    
    @Override
    public boolean isConnected() {
        return false;
    }
    
    @Override
    public boolean isInjected() {
        return false;
    }
    
    @Override
    public boolean isClosed() {
        return true;
    }
    
    static {
        WITHOUT_PLAYER = new EmptyInjector(null);
    }
}
