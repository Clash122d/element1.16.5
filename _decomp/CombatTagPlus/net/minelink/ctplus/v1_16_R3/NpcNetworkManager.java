// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.v1_16_R3;

import javax.crypto.Cipher;
import java.net.SocketAddress;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketListener;
import net.minecraft.server.v1_16_R3.EnumProtocol;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.server.v1_16_R3.EnumProtocolDirection;
import net.minecraft.server.v1_16_R3.NetworkManager;

public final class NpcNetworkManager extends NetworkManager
{
    public NpcNetworkManager() {
        super(EnumProtocolDirection.SERVERBOUND);
    }
    
    public void channelActive(final ChannelHandlerContext channelhandlercontext) throws Exception {
    }
    
    public void setProtocol(final EnumProtocol enumprotocol) {
    }
    
    public void channelInactive(final ChannelHandlerContext channelhandlercontext) {
    }
    
    public void exceptionCaught(final ChannelHandlerContext channelhandlercontext, final Throwable throwable) {
    }
    
    public void setPacketListener(final PacketListener packetlistener) {
    }
    
    public void sendPacket(final Packet packet) {
    }
    
    public void sendPacket(final Packet<?> packet, @Nullable final GenericFutureListener<? extends Future<? super Void>> genericfuturelistener) {
    }
    
    public SocketAddress getSocketAddress() {
        return new SocketAddress() {};
    }
    
    public boolean isLocal() {
        return false;
    }
    
    public void a(final Cipher cipher, final Cipher cipher1) {
    }
    
    public boolean isConnected() {
        return true;
    }
    
    public void stopReading() {
    }
    
    public void setCompressionLevel(final int i) {
    }
    
    public void handleDisconnection() {
    }
    
    protected void channelRead0(final ChannelHandlerContext channelhandlercontext, final Packet object) throws Exception {
    }
}
