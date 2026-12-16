// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.websocket;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocket;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects.StreamingCallbackMessage;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.StreamingEventHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocketListener;

public class WSMessageListener implements WebSocketListener
{
    private StreamingEventHandler handler;
    private Gson gson;
    private static final Logger LOG;
    
    public WSMessageListener(final Gson gson, final StreamingEventHandler handler) {
        this.handler = handler;
        this.gson = gson;
    }
    
    @Override
    public void onTextFrame(final String message, final boolean finalFragment, final int rsv) {
        this.handler.handle(this.gson.fromJson(message, StreamingCallbackMessage.class));
    }
    
    @Override
    public void onOpen(final WebSocket websocket) {
        WSMessageListener.LOG.info("Open websocket" + websocket);
    }
    
    public void onClose(final WebSocket websocket) {
        WSMessageListener.LOG.info("Close websocket" + websocket);
    }
    
    @Override
    public void onClose(final WebSocket websocket, final int code, final String reason) {
        WSMessageListener.LOG.info("Close websocket" + websocket);
    }
    
    @Override
    public void onError(final Throwable t) {
        WSMessageListener.LOG.info("Websocket error " + t);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)WSMessageListener.class);
    }
}
