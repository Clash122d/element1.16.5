// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws;

public interface WebSocketListener
{
    void onOpen(final WebSocket p0);
    
    void onClose(final WebSocket p0, final int p1, final String p2);
    
    void onError(final Throwable p0);
    
    default void onBinaryFrame(final byte[] payload, final boolean finalFragment, final int rsv) {
    }
    
    default void onTextFrame(final String payload, final boolean finalFragment, final int rsv) {
    }
    
    default void onPingFrame(final byte[] payload) {
    }
    
    default void onPongFrame(final byte[] payload) {
    }
}
