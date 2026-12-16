// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.bytesocks;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import java.time.Duration;
import java.net.http.WebSocket;
import java.net.http.HttpResponse;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpClient;

public class BytesocksClientImpl implements BytesocksClient
{
    private final HttpClient client;
    private final String httpUrl;
    private final String wsUrl;
    private final String userAgent;
    
    static boolean isSupported() {
        return true;
    }
    
    BytesocksClientImpl(final String host, final String userAgent) {
        this.client = HttpClient.newHttpClient();
        this.httpUrl = "https://" + host;
        this.wsUrl = "wss://" + host;
        this.userAgent = userAgent;
    }
    
    @Override
    public Socket createAndConnect(final Listener listener) throws Exception {
        final HttpRequest createRequest = HttpRequest.newBuilder().uri(URI.create(this.httpUrl + "create")).header("User-Agent", this.userAgent).build();
        final HttpResponse<Void> resp = this.client.send(createRequest, HttpResponse.BodyHandlers.discarding());
        if (resp.statusCode() != 201) {
            throw new RuntimeException("Request failed: " + resp);
        }
        final String channelId = resp.headers().firstValue("Location").orElse(null);
        if (channelId == null) {
            throw new RuntimeException("Location header not returned: " + resp);
        }
        return this.connect(channelId, listener);
    }
    
    @Override
    public Socket connect(final String channelId, final Listener listener) throws Exception {
        final WebSocket socket = this.client.newWebSocketBuilder().header("User-Agent", this.userAgent).connectTimeout(Duration.ofSeconds(5L)).buildAsync(URI.create(this.wsUrl + channelId), new ListenerImpl(listener)).join();
        return new SocketImpl(channelId, socket);
    }
    
    private static final class SocketImpl implements Socket
    {
        private final String id;
        private final WebSocket ws;
        
        private SocketImpl(final String id, final WebSocket ws) {
            this.id = id;
            this.ws = ws;
        }
        
        @Override
        public String getChannelId() {
            return this.id;
        }
        
        @Override
        public boolean isOpen() {
            return !this.ws.isOutputClosed() && !this.ws.isInputClosed();
        }
        
        @Override
        public CompletableFuture<?> send(final CharSequence msg) {
            return this.ws.sendText(msg, true);
        }
        
        @Override
        public void close(final int statusCode, final String reason) {
            this.ws.sendClose(statusCode, reason);
        }
    }
    
    private static final class ListenerImpl implements WebSocket.Listener
    {
        private final BytesocksClient.Listener listener;
        
        private ListenerImpl(final BytesocksClient.Listener listener) {
            this.listener = listener;
        }
        
        @Override
        public void onOpen(final WebSocket webSocket) {
            this.listener.onOpen();
            webSocket.request(1L);
        }
        
        @Override
        public CompletionStage<?> onClose(final WebSocket webSocket, final int statusCode, final String reason) {
            return CompletableFuture.runAsync(() -> this.listener.onClose(statusCode, reason));
        }
        
        @Override
        public void onError(final WebSocket webSocket, final Throwable error) {
            this.listener.onError(error);
        }
        
        @Override
        public CompletionStage<?> onText(final WebSocket webSocket, final CharSequence data, final boolean last) {
            webSocket.request(1L);
            return CompletableFuture.runAsync(() -> this.listener.onText(data));
        }
    }
}
