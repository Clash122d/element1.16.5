// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.websocket;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocket;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocketListener;

public class WSPingListener implements WebSocketListener
{
    private WebSocket webSocket;
    private static final Logger LOG;
    
    @Override
    public void onOpen(final WebSocket websocket) {
        this.webSocket = websocket;
    }
    
    public void onClose(final WebSocket websocket) {
        WSPingListener.LOG.info("Close websocket" + websocket);
    }
    
    @Override
    public void onClose(final WebSocket websocket, final int code, final String reason) {
        WSPingListener.LOG.info("Close websocket" + websocket);
    }
    
    @Override
    public void onError(final Throwable t) {
        WSPingListener.LOG.info("Websocket error " + t);
    }
    
    @Override
    public void onPingFrame(final byte[] payload) {
        this.webSocket.sendPongFrame(payload);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)WSMessageListener.class);
    }
}
