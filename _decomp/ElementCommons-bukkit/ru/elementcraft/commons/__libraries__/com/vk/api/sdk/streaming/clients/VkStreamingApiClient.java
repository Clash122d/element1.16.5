// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.DefaultAsyncHttpClientConfig;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.DefaultAsyncHttpClient;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.actions.StreamingStream;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.actions.StreamingRules;
import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.TransportClient;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.io.Closeable;

public class VkStreamingApiClient implements Closeable
{
    private static final int DEFAULT_MAX_BUFFER_SIZE = 1024000;
    private static final int DEFAULT_MAX_FRAME_SIZE = 1024000;
    private static final int DEFAULT_MAX_REQUEST_RETRY = 0;
    private Gson gson;
    private TransportClient transportClient;
    private AsyncHttpClient asyncHttpClient;
    
    public VkStreamingApiClient(final TransportClient transportClient) {
        this(transportClient, new GsonBuilder().disableHtmlEscaping().create(), getDefaultAsyncClient());
    }
    
    public VkStreamingApiClient(final TransportClient transportClient, final Gson gson, final AsyncHttpClient asyncHttpClient) {
        this.transportClient = transportClient;
        this.asyncHttpClient = asyncHttpClient;
        this.gson = gson;
    }
    
    public Gson getGson() {
        return this.gson;
    }
    
    public TransportClient getTransportClient() {
        return this.transportClient;
    }
    
    public AsyncHttpClient getAsyncHttpClient() {
        return this.asyncHttpClient;
    }
    
    public StreamingRules rules() {
        return new StreamingRules(this);
    }
    
    public StreamingStream stream() {
        return new StreamingStream(this);
    }
    
    @Override
    public void close() throws IOException {
        this.asyncHttpClient.close();
    }
    
    private static DefaultAsyncHttpClient getDefaultAsyncClient() {
        return new DefaultAsyncHttpClient(new DefaultAsyncHttpClientConfig.Builder().setMaxRequestRetry(0).setWebSocketMaxBufferSize(1024000).setWebSocketMaxFrameSize(1024000).build());
    }
}
