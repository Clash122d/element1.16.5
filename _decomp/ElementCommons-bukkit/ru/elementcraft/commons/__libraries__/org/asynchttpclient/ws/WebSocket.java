// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws;

import io.netty.buffer.ByteBuf;
import io.netty.util.concurrent.Future;
import java.net.SocketAddress;
import io.netty.handler.codec.http.HttpHeaders;

public interface WebSocket
{
    HttpHeaders getUpgradeHeaders();
    
    SocketAddress getRemoteAddress();
    
    SocketAddress getLocalAddress();
    
    Future<Void> sendTextFrame(final String p0);
    
    Future<Void> sendTextFrame(final String p0, final boolean p1, final int p2);
    
    Future<Void> sendTextFrame(final ByteBuf p0, final boolean p1, final int p2);
    
    Future<Void> sendBinaryFrame(final byte[] p0);
    
    Future<Void> sendBinaryFrame(final byte[] p0, final boolean p1, final int p2);
    
    Future<Void> sendBinaryFrame(final ByteBuf p0, final boolean p1, final int p2);
    
    Future<Void> sendContinuationFrame(final String p0, final boolean p1, final int p2);
    
    Future<Void> sendContinuationFrame(final byte[] p0, final boolean p1, final int p2);
    
    Future<Void> sendContinuationFrame(final ByteBuf p0, final boolean p1, final int p2);
    
    Future<Void> sendPingFrame();
    
    Future<Void> sendPingFrame(final byte[] p0);
    
    Future<Void> sendPingFrame(final ByteBuf p0);
    
    Future<Void> sendPongFrame();
    
    Future<Void> sendPongFrame(final byte[] p0);
    
    Future<Void> sendPongFrame(final ByteBuf p0);
    
    Future<Void> sendCloseFrame();
    
    Future<Void> sendCloseFrame(final int p0, final String p1);
    
    boolean isOpen();
    
    WebSocket addWebSocketListener(final WebSocketListener p0);
    
    WebSocket removeWebSocketListener(final WebSocketListener p0);
}
