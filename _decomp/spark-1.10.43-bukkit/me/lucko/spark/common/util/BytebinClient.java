// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.util;

import java.util.zip.GZIPOutputStream;
import me.lucko.spark.lib.protobuf.AbstractMessageLite;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.OutputStream;
import java.util.function.Consumer;

public class BytebinClient
{
    private final String url;
    private final String userAgent;
    
    public BytebinClient(final String url, final String userAgent) {
        this.url = url + (url.endsWith("/") ? "" : "/");
        this.userAgent = userAgent;
    }
    
    private Content postContent(final String contentType, final Consumer<OutputStream> consumer, final String userAgentExtra) throws IOException {
        final String userAgent = (userAgentExtra != null) ? (this.userAgent + "/" + userAgentExtra) : this.userAgent;
        final URL url = new URL(this.url + "post");
        final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
        try {
            connection.setConnectTimeout((int)TimeUnit.SECONDS.toMillis(10L));
            connection.setReadTimeout((int)TimeUnit.SECONDS.toMillis(10L));
            connection.setDoOutput(true);
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", contentType);
            connection.setRequestProperty("User-Agent", userAgent);
            connection.setRequestProperty("Content-Encoding", "gzip");
            connection.connect();
            try (final OutputStream output = connection.getOutputStream()) {
                consumer.accept(output);
            }
            final String key = connection.getHeaderField("Location");
            if (key == null) {
                throw new IllegalStateException("Key not returned");
            }
            return new Content(key);
        }
        finally {
            connection.getInputStream().close();
            connection.disconnect();
        }
    }
    
    public Content postContent(final AbstractMessageLite<?, ?> proto, final String contentType, final String userAgentExtra) throws IOException {
        return this.postContent(contentType, outputStream -> {
            try (final OutputStream out = new GZIPOutputStream(outputStream)) {
                proto.writeTo(out);
            }
            catch (final IOException e) {
                throw new RuntimeException(e);
            }
        }, userAgentExtra);
    }
    
    public Content postContent(final AbstractMessageLite<?, ?> proto, final String contentType) throws IOException {
        return this.postContent(proto, contentType, null);
    }
    
    public static final class Content
    {
        private final String key;
        
        Content(final String key) {
            this.key = key;
        }
        
        public String key() {
            return this.key;
        }
    }
}
