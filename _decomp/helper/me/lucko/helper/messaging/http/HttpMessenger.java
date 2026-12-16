// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.http;

import java.io.InputStream;
import com.google.common.io.ByteStreams;
import com.sun.net.httpserver.HttpExchange;
import me.lucko.helper.messaging.Channel;
import com.google.common.reflect.TypeToken;
import javax.annotation.Nonnull;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import com.sun.net.httpserver.HttpHandler;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.io.IOException;
import java.util.concurrent.Executor;
import me.lucko.helper.Schedulers;
import java.net.InetSocketAddress;
import java.net.URL;
import java.util.function.Function;
import com.sun.net.httpserver.HttpServer;
import me.lucko.helper.messaging.AbstractMessenger;
import me.lucko.helper.messaging.Messenger;

public class HttpMessenger implements Messenger
{
    private final AbstractMessenger messenger;
    private final HttpServer httpServer;
    private final Function<String, URL> remoteUrl;
    
    public HttpMessenger(final String host, final int port, final String remoteHost, final int remotePort) {
        this.messenger = new AbstractMessenger(this::handleOutgoing, this::subscribe, this::unsubscribe);
        try {
            (this.httpServer = HttpServer.create(new InetSocketAddress(host, port), 0)).setExecutor(Schedulers.async());
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        this.remoteUrl = (Function<String, URL>)(channel -> {
            try {
                return new URL("http", remoteHost, remotePort, channel);
            }
            catch (final MalformedURLException e2) {
                throw new RuntimeException(e2);
            }
        });
    }
    
    private void handleOutgoing(final String channel, final byte[] message) {
        try {
            final HttpURLConnection connection = (HttpURLConnection)this.remoteUrl.apply(encodeChannel(channel)).openConnection();
            connection.setRequestMethod("POST");
            connection.setDoInput(false);
            connection.setDoOutput(true);
            connection.setUseCaches(false);
            connection.connect();
            try (final OutputStream out = connection.getOutputStream()) {
                out.write(message);
            }
            if (connection.getResponseCode() >= 400) {
                throw new IOException("Response code: " + connection.getResponseCode() + " - " + connection.getResponseMessage());
            }
            connection.disconnect();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private void subscribe(final String channel) {
        this.httpServer.createContext(encodeChannel(channel), new Handler(channel));
    }
    
    private void unsubscribe(final String channel) {
        this.httpServer.removeContext(encodeChannel(channel));
    }
    
    private static String encodeChannel(final String channel) {
        try {
            return '/' + URLEncoder.encode(channel, StandardCharsets.UTF_8.name());
        }
        catch (final UnsupportedEncodingException e) {
            throw new AssertionError((Object)e);
        }
    }
    
    @Nonnull
    @Override
    public <T> Channel<T> getChannel(@Nonnull final String name, @Nonnull final TypeToken<T> type) {
        return this.messenger.getChannel(name, type);
    }
    
    private final class Handler implements HttpHandler
    {
        private final String channelName;
        
        private Handler(final String channelName) {
            this.channelName = channelName;
        }
        
        @Override
        public void handle(final HttpExchange exchange) throws IOException {
            final String method = exchange.getRequestMethod();
            if (!method.equals("POST")) {
                throw new UnsupportedEncodingException("Unsupported request: " + exchange.getRequestMethod());
            }
            byte[] message;
            try (final InputStream in = exchange.getRequestBody()) {
                message = ByteStreams.toByteArray(in);
            }
            HttpMessenger.this.messenger.registerIncomingMessage(this.channelName, message);
            exchange.sendResponseHeaders(200, 0L);
            exchange.getResponseBody().close();
        }
    }
}
