// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.stream;

import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.websocket.WSPingListener;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocketListener;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.websocket.WSMessageListener;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocketUpgradeHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.ws.WebSocket;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.actors.StreamingActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.VkStreamingApiClient;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClient;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.StreamingEventHandler;

public class StreamingStreamQuery
{
    private static final String WEB_SOCKET_SCHEMA = "wss://";
    private StreamingEventHandler handler;
    private Gson gson;
    private String url;
    private AsyncHttpClient client;
    
    public StreamingStreamQuery(final VkStreamingApiClient client, final StreamingActor actor, final StreamingEventHandler handler) {
        this.client = client.getAsyncHttpClient();
        this.gson = client.getGson();
        this.url = this.buildUrl(actor);
        this.handler = handler;
    }
    
    public WebSocket execute() throws ExecutionException, InterruptedException {
        return this.client.prepareGet(this.url).execute((AsyncHandler<Object>)new WebSocketUpgradeHandler.Builder().addWebSocketListener(new WSMessageListener(this.gson, this.handler)).addWebSocketListener(new WSPingListener()).build()).get();
    }
    
    private String buildUrl(final StreamingActor actor) {
        return "wss://" + actor.getEndpoint() + "/stream?key=" + actor.getKey();
    }
}
